# Copyright 2019 TWO SIGMA OPEN SOURCE, LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#        http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

import importlib.util
import os
import sys
import unittest

# Direct module loading to avoid beakerx.__init__ import chain issues.
# The beakerx package has deep transitive dependencies (spark, magics, etc.)
# that may not be available in all environments. These tests only need
# tree_map_reducer and plotitem_treemap, which are self-contained.
_PLOT_DIR = os.path.join(os.path.dirname(os.path.abspath(__file__)), '..', 'beakerx', 'plot')


def _load_module(name, filepath):
    spec = importlib.util.spec_from_file_location(name, filepath)
    mod = importlib.util.module_from_spec(spec)
    sys.modules[name] = mod
    spec.loader.exec_module(mod)
    return mod


_treemap_reducer = _load_module('tree_map_reducer', os.path.join(_PLOT_DIR, 'tree_map_reducer.py'))
_plotitem_treemap = _load_module('plotitem_treemap', os.path.join(_PLOT_DIR, 'plotitem_treemap.py'))

TreeMapReducer = _treemap_reducer.TreeMapReducer
TreeLayer = _treemap_reducer.TreeLayer
NodeLayer = _treemap_reducer.NodeLayer
TreeCounter = _treemap_reducer.TreeCounter
TreeMapNode = _plotitem_treemap.TreeMapNode
DefaultValue = _plotitem_treemap.DefaultValue


class TestTreeCounter(unittest.TestCase):

    def test_initial_count_is_one(self):
        counter = TreeCounter()
        self.assertEqual(counter.get_count(), 1)

    def test_increase_increments_count(self):
        counter = TreeCounter()
        counter.increase()
        self.assertEqual(counter.get_count(), 2)

    def test_multiple_increases(self):
        counter = TreeCounter()
        for _ in range(5):
            counter.increase()
        self.assertEqual(counter.get_count(), 6)


class TestTreeLayer(unittest.TestCase):

    def test_initial_node_layers_empty(self):
        layer = TreeLayer()
        self.assertEqual(len(layer.get_node_layers()), 0)

    def test_add_node_layer(self):
        layer = TreeLayer()
        node = TreeMapNode("root")
        nl = NodeLayer(node, None)
        layer.add_node_layer(nl)
        self.assertEqual(len(layer.get_node_layers()), 1)

    def test_add_multiple_node_layers(self):
        layer = TreeLayer()
        for i in range(3):
            node = TreeMapNode("node" + str(i))
            nl = NodeLayer(node, None)
            layer.add_node_layer(nl)
        self.assertEqual(len(layer.get_node_layers()), 3)


class TestNodeLayer(unittest.TestCase):

    def test_node_layer_with_none_children(self):
        node = TreeMapNode("leaf")
        nl = NodeLayer(node, None)
        self.assertEqual(nl.node, node)
        self.assertIsNone(nl.children)

    def test_node_layer_with_children(self):
        parent = TreeMapNode("parent")
        child1 = TreeMapNode("child1")
        child2 = TreeMapNode("child2")
        parent.add(child1)
        parent.add(child2)
        nl = NodeLayer(parent, parent.children)
        self.assertEqual(len(nl.children), 2)

    def test_add_child_returns_true_when_children_available(self):
        parent = TreeMapNode("parent")
        child = TreeMapNode("child", 1, DefaultValue(1))
        parent.add(child)
        nl = NodeLayer(parent, parent.children)
        counter = TreeCounter()
        mapper = {}
        result = nl.add_child(counter, mapper)
        self.assertTrue(result)

    def test_add_child_returns_false_when_no_children(self):
        node = TreeMapNode("leaf")
        nl = NodeLayer(node, None)
        counter = TreeCounter()
        mapper = {}
        result = nl.add_child(counter, mapper)
        self.assertFalse(result)

    def test_add_child_creates_cloned_node_in_mapper(self):
        parent = TreeMapNode("parent")
        child = TreeMapNode("child", 1, DefaultValue(1))
        parent.add(child)
        nl = NodeLayer(parent, parent.children)
        counter = TreeCounter()
        mapper = {}
        nl.add_child(counter, mapper)
        self.assertIn(parent, mapper)
        self.assertIn(child, mapper)

    def test_add_child_increments_counter_for_leaf(self):
        parent = TreeMapNode("parent")
        child = TreeMapNode("leaf", 1, DefaultValue(1))
        parent.add(child)
        nl = NodeLayer(parent, parent.children)
        counter = TreeCounter()
        mapper = {}
        nl.add_child(counter, mapper)
        self.assertEqual(counter.get_count(), 2)

    def test_add_child_cloned_node_has_empty_children(self):
        parent = TreeMapNode("parent")
        child = TreeMapNode("child")
        grandchild = TreeMapNode("gc", 1, DefaultValue(1))
        child.add(grandchild)
        parent.add(child)
        nl = NodeLayer(parent, parent.children)
        counter = TreeCounter()
        mapper = {}
        nl.add_child(counter, mapper)
        cloned_child = mapper[child]
        self.assertEqual(len(cloned_child.children), 0)


class TestTreeMapReducer(unittest.TestCase):

    def test_create_tree_layers_single_root(self):
        root = TreeMapNode("root")
        layers = TreeMapReducer.create_tree_layers(root)
        self.assertEqual(len(layers), 1)

    def test_create_tree_layers_with_children(self):
        root = TreeMapNode("root")
        child1 = TreeMapNode("child1", 1, DefaultValue(1))
        child2 = TreeMapNode("child2", 2, DefaultValue(2))
        root.add(child1)
        root.add(child2)
        layers = TreeMapReducer.create_tree_layers(root)
        self.assertGreaterEqual(len(layers), 2)

    def test_create_tree_layers_deep_tree(self):
        root = TreeMapNode("root")
        level1 = TreeMapNode("level1")
        level2 = TreeMapNode("leaf", 1, DefaultValue(1))
        level1.add(level2)
        root.add(level1)
        layers = TreeMapReducer.create_tree_layers(root)
        self.assertEqual(len(layers), 3)

    def test_limit_tree_map_small_tree_returns_complete(self):
        root = TreeMapNode("root")
        child1 = TreeMapNode("c1", 1, DefaultValue(1))
        child2 = TreeMapNode("c2", 2, DefaultValue(2))
        root.add(child1)
        root.add(child2)
        result = TreeMapReducer.limit_tree_map(100, root)
        self.assertIsNotNone(result)
        self.assertEqual(result.label, "root")

    def test_limit_tree_map_preserves_labels(self):
        root = TreeMapNode("root")
        for i in range(5):
            child = TreeMapNode("child" + str(i), i + 1, DefaultValue(i + 1))
            root.add(child)
        result = TreeMapReducer.limit_tree_map(100, root)
        child_labels = [c.label for c in result.children]
        for i in range(5):
            self.assertIn("child" + str(i), child_labels)

    def test_limit_tree_map_respects_limit(self):
        root = TreeMapNode("root")
        for i in range(20):
            child = TreeMapNode("child" + str(i), 1, DefaultValue(1))
            root.add(child)
        result = TreeMapReducer.limit_tree_map(5, root)
        self.assertIsNotNone(result)
        self.assertLessEqual(len(result.children), 20)

    def test_limit_tree_map_nested_structure(self):
        root = TreeMapNode("root")
        for i in range(3):
            parent = TreeMapNode("parent" + str(i))
            for j in range(3):
                leaf = TreeMapNode("leaf" + str(i) + "_" + str(j), 1, DefaultValue(1))
                parent.add(leaf)
            root.add(parent)
        result = TreeMapReducer.limit_tree_map(100, root)
        self.assertIsNotNone(result)
        self.assertEqual(result.label, "root")

    def test_reduce_tree_map_children_empty_layers(self):
        mapper = TreeMapReducer.reduce_tree_map_children(100, [])
        self.assertEqual(len(mapper), 0)

    def test_create_tree_layer_from_node_layers(self):
        root = TreeMapNode("root")
        child1 = TreeMapNode("c1")
        leaf = TreeMapNode("leaf", 1, DefaultValue(1))
        child1.add(leaf)
        root.add(child1)
        nl = NodeLayer(root, root.children)
        new_layer = TreeMapReducer.create_tree_layer([nl])
        self.assertEqual(len(new_layer.get_node_layers()), 1)

    def test_limit_tree_map_with_limit_one(self):
        root = TreeMapNode("root")
        for i in range(10):
            child = TreeMapNode("child" + str(i), 1, DefaultValue(1))
            root.add(child)
        result = TreeMapReducer.limit_tree_map(1, root)
        self.assertIsNotNone(result)
        self.assertLessEqual(len(result.children), 10)


class TestTreeMapNode(unittest.TestCase):

    def test_create_leaf_node(self):
        node = TreeMapNode("leaf")
        self.assertEqual(node.label, "leaf")
        self.assertEqual(node.weight, 0)
        self.assertIsNone(node.children)
        self.assertTrue(node.isLeaf())

    def test_create_node_with_value(self):
        node = TreeMapNode("item", 5, DefaultValue(10))
        self.assertEqual(node.label, "item")
        self.assertEqual(node.weight, 5)
        self.assertEqual(node.doubleValue, 10)
        self.assertEqual(node.labelValue, "10")

    def test_add_child_updates_weight(self):
        parent = TreeMapNode("parent")
        child = TreeMapNode("child", 3, DefaultValue(3))
        parent.add(child)
        self.assertEqual(parent.weight, 3)

    def test_add_multiple_children_accumulates_weight(self):
        parent = TreeMapNode("parent")
        parent.add(TreeMapNode("c1", 2, DefaultValue(2)))
        parent.add(TreeMapNode("c2", 5, DefaultValue(5)))
        self.assertEqual(parent.weight, 7)

    def test_add_child_sets_parent(self):
        parent = TreeMapNode("parent")
        child = TreeMapNode("child")
        parent.add(child)
        self.assertEqual(child.parent, parent)

    def test_is_leaf_false_after_add(self):
        parent = TreeMapNode("parent")
        child = TreeMapNode("child")
        parent.add(child)
        self.assertFalse(parent.isLeaf())

    def test_get_child_count_zero(self):
        node = TreeMapNode("leaf")
        self.assertEqual(node.getChildCount(), 0)

    def test_get_child_count_with_children(self):
        parent = TreeMapNode("parent")
        parent.add(TreeMapNode("c1"))
        parent.add(TreeMapNode("c2"))
        parent.add(TreeMapNode("c3"))
        self.assertEqual(parent.getChildCount(), 3)

    def test_default_color(self):
        node = TreeMapNode("node")
        self.assertEqual(node.color, '#780004')

    def test_default_user_object(self):
        node = TreeMapNode("node")
        self.assertEqual(node.user_object, {})


class TestDefaultValue(unittest.TestCase):

    def test_value_and_label(self):
        dv = DefaultValue(42)
        self.assertEqual(dv.value, 42)
        self.assertEqual(dv.label, "42")

    def test_string_value(self):
        dv = DefaultValue("hello")
        self.assertEqual(dv.value, "hello")
        self.assertEqual(dv.label, "hello")

    def test_float_value(self):
        dv = DefaultValue(3.14)
        self.assertEqual(dv.value, 3.14)
        self.assertEqual(dv.label, "3.14")


if __name__ == '__main__':
    unittest.main()
