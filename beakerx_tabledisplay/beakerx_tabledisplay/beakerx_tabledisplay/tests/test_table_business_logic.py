# Copyright 2020 TWO SIGMA OPEN SOURCE, LLC
#
# Licensed under the Apache License, Version 2.0 (the "License")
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

import unittest

import numpy as np
import pandas as pd

from beakerx_tabledisplay.tabledisplay import Table, TableActionDetails, TableSettings
from beakerx_tabledisplay.tableitems import (
    DateType, ColumnType, TableDisplayAlignmentProvider,
    TableDisplayStringFormat, TableDisplayCellHighlighter,
    TableDisplayCellRenderer, DecimalStringFormat, TimeStringFormat,
    ImageFormat, HTMLFormat, HeatmapHighlighter, UniqueEntriesHighlighter,
    ThreeColorHeatmapHighlighter, HighlightStyle, DataBarsRenderer,
    RowsToShow, TimeUnit
)


class TestTableConvertType(unittest.TestCase):

    def test_convert_float_type(self):
        self.assertEqual(Table.convert_type("float64"), "double")
        self.assertEqual(Table.convert_type("float32"), "double")
        self.assertEqual(Table.convert_type(float), "double")

    def test_convert_int_type(self):
        self.assertEqual(Table.convert_type("int64"), "integer")
        self.assertEqual(Table.convert_type("int32"), "integer")
        self.assertEqual(Table.convert_type(int), "integer")

    def test_convert_datetime_type(self):
        self.assertEqual(Table.convert_type("datetime64[ns]"), "time")

    def test_convert_bool_type(self):
        self.assertEqual(Table.convert_type("bool"), "boolean")
        self.assertEqual(Table.convert_type(bool), "boolean")

    def test_convert_string_type(self):
        self.assertEqual(Table.convert_type("object"), "string")
        self.assertEqual(Table.convert_type(str), "string")

    def test_convert_unknown_type_defaults_to_string(self):
        self.assertEqual(Table.convert_type("unknown_type"), "string")


class TestTableConvertValue(unittest.TestCase):

    def test_convert_value_non_time(self):
        result = Table.convert_value("hello", "string")
        self.assertEqual(result, "hello")

    def test_convert_value_integer(self):
        result = Table.convert_value(42, "integer")
        self.assertEqual(result, 42)

    def test_convert_value_double(self):
        result = Table.convert_value(3.14, "double")
        self.assertAlmostEqual(result, 3.14)

    def test_convert_value_time_returns_datetype(self):
        result = Table.convert_value("2020-01-01", "time")
        self.assertIsInstance(result, DateType)

    def test_convert_value_nat_returns_nat_string(self):
        result = Table.convert_value(np.datetime64('NaT'), "time")
        self.assertEqual(result, Table.NAT_VALUE)

    def test_convert_value_time_with_tz(self):
        result = Table.convert_value("2020-06-15 12:00:00", "time", "America/New_York")
        self.assertIsInstance(result, DateType)
        self.assertEqual(result.tz, "America/New_York")


class TestTableConvertFromDict(unittest.TestCase):

    def test_convert_from_dict_basic(self):
        data = {"name": "Alice", "age": 30}
        table = Table(data)
        self.assertEqual(table.columnNames, ["Key", "Value"])
        self.assertEqual(len(table.values), 2)

    def test_convert_from_dict_values_are_key_value_pairs(self):
        data = {"x": 1, "y": 2}
        table = Table(data)
        keys = [row[0] for row in table.values]
        vals = [row[1] for row in table.values]
        self.assertIn("x", keys)
        self.assertIn("y", keys)
        self.assertIn(1, vals)
        self.assertIn(2, vals)

    def test_convert_from_dict_empty(self):
        data = {}
        table = Table(data)
        self.assertEqual(table.columnNames, ["Key", "Value"])
        self.assertEqual(len(table.values), 0)


class TestTableConvertFromList(unittest.TestCase):

    def test_convert_from_list_basic(self):
        data = [{"a": 1, "b": "hello"}, {"a": 2, "b": "world"}]
        table = Table(data)
        self.assertEqual(table.columnNames, ["a", "b"])
        self.assertEqual(len(table.values), 2)
        self.assertEqual(table.values[0][0], 1)
        self.assertEqual(table.values[1][1], "world")

    def test_convert_from_list_discovers_types(self):
        data = [{"num": 1, "text": "hello"}, {"num": 2, "text": "world"}]
        table = Table(data)
        self.assertEqual(table.types[0], "integer")
        self.assertEqual(table.types[1], "string")

    def test_convert_from_list_mixed_types_become_string(self):
        data = [{"val": 1}, {"val": "text"}]
        table = Table(data)
        self.assertEqual(table.types[0], "string")

    def test_convert_from_list_missing_keys_become_empty(self):
        data = [{"a": 1, "b": 2}, {"a": 3}]
        table = Table(data)
        self.assertEqual(table.values[1][1], "")

    def test_convert_from_list_discovers_columns_from_all_rows(self):
        data = [{"a": 1}, {"b": 2}]
        table = Table(data)
        self.assertIn("a", table.columnNames)
        self.assertIn("b", table.columnNames)


class TestTableConvertFromPandas(unittest.TestCase):

    def test_convert_from_pandas_basic(self):
        df = pd.DataFrame({"x": [1, 2], "y": [3.0, 4.0]})
        table = Table(df)
        self.assertEqual(table.columnNames, ["x", "y"])
        self.assertEqual(len(table.values), 2)

    def test_convert_from_pandas_type_detection(self):
        df = pd.DataFrame({"i": [1, 2], "f": [1.5, 2.5], "s": ["a", "b"]})
        table = Table(df)
        self.assertEqual(table.types[0], "integer")
        self.assertEqual(table.types[1], "double")
        self.assertEqual(table.types[2], "string")

    def test_convert_from_pandas_with_named_index(self):
        df = pd.DataFrame({"val": [10, 20]}, index=pd.Index([100, 200], name="id"))
        table = Table(df)
        self.assertEqual(table.hasIndex, "true")
        self.assertIn("id", table.columnNames)

    def test_convert_from_pandas_with_range_index(self):
        df = pd.DataFrame({"a": [1]})
        table = Table(df)
        self.assertIsNone(table.hasIndex)

    def test_convert_from_pandas_with_datetime_column(self):
        df = pd.DataFrame({"time": pd.to_datetime(["2020-01-01", "2020-06-15"])})
        table = Table(df)
        self.assertIn("time", table.types)

    def test_convert_from_pandas_preserves_values(self):
        df = pd.DataFrame({"a": [10, 20, 30]})
        table = Table(df)
        self.assertEqual(table.values[0][0], 10)
        self.assertEqual(table.values[1][0], 20)
        self.assertEqual(table.values[2][0], 30)


class TestTableProperties(unittest.TestCase):

    def test_default_properties(self):
        table = Table({"a": 1})
        self.assertFalse(table.headersVertical)
        self.assertIsNone(table.headerFontSize)
        self.assertEqual(table.type, "TableDisplay")
        self.assertEqual(table.subtype, "ListOfMaps")
        self.assertFalse(table.hasDoubleClickAction)
        self.assertEqual(table.loadingMode, "ALL")
        self.assertEqual(table.rowsToShow, RowsToShow.SHOW_25)
        self.assertEqual(table.startIndex, 0)
        self.assertEqual(table.endIndex, Table.PAGE_SIZE)

    def test_page_size_constant(self):
        self.assertEqual(Table.PAGE_SIZE, 1000)

    def test_nat_value_constant(self):
        self.assertEqual(Table.NAT_VALUE, "NaT")

    def test_has_types_with_two_args(self):
        self.assertFalse(Table.has_types(("arg1", "arg2")))

    def test_has_types_with_three_args(self):
        self.assertTrue(Table.has_types(("arg1", "arg2", "arg3")))


class TestTableValidation(unittest.TestCase):

    def test_validate_args_mismatched_types_raises(self):
        with self.assertRaises(Exception) as ctx:
            Table(pd.DataFrame({"a": [1], "b": [2]}), ["a", "b"], ["integer"])
        self.assertIn("length of types", str(ctx.exception))


class TestTableSetters(unittest.TestCase):

    def test_set_data_font_size(self):
        table = Table({"a": 1})
        table.setDataFontSize(14)
        self.assertEqual(table.dataFontSize, 14)

    def test_set_header_font_size(self):
        table = Table({"a": 1})
        table.setHeaderFontSize(18)
        self.assertEqual(table.headerFontSize, 18)

    def test_set_headers_vertical(self):
        table = Table({"a": 1})
        table.setHeadersVertical(True)
        self.assertTrue(table.headersVertical)

    def test_set_rows_to_show(self):
        table = Table({"a": 1})
        table.setRowsToShow(RowsToShow.SHOW_50)
        self.assertEqual(table.rowsToShow, RowsToShow.SHOW_50)

    def test_set_tooltip(self):
        data = [{"a": 1, "b": 2}, {"a": 3, "b": 4}]
        table = Table(data)
        table.setToolTip(lambda row, col, td: "tip_{}_{}".format(row, col))
        self.assertEqual(len(table.tooltips), 2)
        self.assertEqual(table.tooltips[0][0], "tip_0_0")

    def test_set_row_filter(self):
        data = [{"a": 1}, {"a": 2}, {"a": 3}]
        table = Table(data)
        table.setRowFilter(lambda row_ind, values: values[row_ind][0] > 1)
        self.assertEqual(len(table.filteredValues), 2)

    def test_set_font_color_provider(self):
        data = [{"a": 1, "b": 2}]
        table = Table(data)
        table.setFontColorProvider(lambda row, col, td: "#000000")
        self.assertEqual(len(table.fontColor), 1)


class TestTableActionDetails(unittest.TestCase):

    def test_with_params_key(self):
        params = {
            "params": {
                "row": 5,
                "col": 2,
                "contextMenuItem": "Delete",
                "actionType": "CONTEXT_MENU_CLICK",
                "tag": "myTag"
            }
        }
        details = TableActionDetails(params)
        self.assertEqual(details.row, 5)
        self.assertEqual(details.col, 2)
        self.assertEqual(details.contextMenuItem, "Delete")
        self.assertEqual(details.actionType, "CONTEXT_MENU_CLICK")
        self.assertEqual(details.tag, "myTag")

    def test_without_params_key(self):
        params = {
            "row": 3,
            "column": 1,
            "event": "DOUBLE_CLICK",
            "itemKey": "Edit",
            "tag": "editTag"
        }
        details = TableActionDetails(params)
        self.assertEqual(details.row, 3)
        self.assertEqual(details.col, 1)
        self.assertEqual(details.actionType, "DOUBLE_CLICK")
        self.assertEqual(details.contextMenuItem, "Edit")
        self.assertEqual(details.tag, "editTag")

    def test_str_representation(self):
        params = {
            "row": 1,
            "column": 2,
            "event": "CLICK",
            "tag": "t1"
        }
        details = TableActionDetails(params)
        result = str(details)
        self.assertIn("CLICK", result)
        self.assertIn("1", result)
        self.assertIn("2", result)
        self.assertIn("t1", result)

    def test_with_missing_params(self):
        params = {"params": {}}
        details = TableActionDetails(params)
        self.assertIsNone(details.row)
        self.assertIsNone(details.col)
        self.assertIsNone(details.actionType)


class TestTableSettingsDictMerge(unittest.TestCase):

    def test_dict_merge_basic(self):
        ts = TableSettings()
        target = {"a": 1, "b": 2}
        result = ts._TableSettings__dict_merge(target, {"c": 3})
        self.assertEqual(result, {"a": 1, "b": 2, "c": 3})

    def test_dict_merge_nested(self):
        ts = TableSettings()
        target = {"nested": {"x": 1}}
        result = ts._TableSettings__dict_merge(target, {"nested": {"y": 2}})
        self.assertEqual(result["nested"]["x"], 1)
        self.assertEqual(result["nested"]["y"], 2)

    def test_dict_merge_overwrite(self):
        ts = TableSettings()
        target = {"a": 1}
        result = ts._TableSettings__dict_merge(target, {"a": 99})
        self.assertEqual(result["a"], 99)

    def test_dict_merge_with_non_dict(self):
        ts = TableSettings()
        target = {"a": 1}
        result = ts._TableSettings__dict_merge(target, "not_a_dict")
        self.assertEqual(result, "not_a_dict")

    def test_dict_merge_multiple_objects(self):
        ts = TableSettings()
        target = {"a": 1}
        result = ts._TableSettings__dict_merge(target, {"b": 2}, {"c": 3})
        self.assertEqual(result["a"], 1)
        self.assertEqual(result["b"], 2)
        self.assertEqual(result["c"], 3)

    def test_dict_merge_deep_copy(self):
        ts = TableSettings()
        source = {"nested": {"val": [1, 2, 3]}}
        target = {}
        result = ts._TableSettings__dict_merge(target, source)
        source["nested"]["val"].append(4)
        self.assertEqual(len(result["nested"]["val"]), 3)


class TestTableItemsDateType(unittest.TestCase):

    def test_date_type_from_string(self):
        dt = DateType("2020-01-15")
        self.assertIsNotNone(dt.timestamp)
        self.assertIsNone(dt.tz)

    def test_date_type_with_timezone(self):
        dt = DateType("2020-06-15", tz="America/New_York")
        self.assertEqual(dt.tz, "America/New_York")

    def test_date_type_timestamp_is_millis(self):
        dt = DateType("1970-01-01T00:00:00")
        self.assertAlmostEqual(dt.timestamp, 0.0, places=0)


class TestTableItemsEnums(unittest.TestCase):

    def test_column_type_values(self):
        self.assertEqual(ColumnType.String.value, "string")
        self.assertEqual(ColumnType.Double.value, "double")
        self.assertEqual(ColumnType.Time.value, "time")
        self.assertEqual(ColumnType.Integer.value, "integer")
        self.assertEqual(ColumnType.Boolean.value, "boolean")

    def test_alignment_provider_values(self):
        self.assertEqual(TableDisplayAlignmentProvider.CENTER_ALIGNMENT.value, "C")
        self.assertEqual(TableDisplayAlignmentProvider.LEFT_ALIGNMENT.value, "L")
        self.assertEqual(TableDisplayAlignmentProvider.RIGHT_ALIGNMENT.value, "R")

    def test_time_unit_values(self):
        self.assertEqual(TimeUnit.NANOSECONDS.value, "NANOSECONDS")
        self.assertEqual(TimeUnit.MILLISECONDS.value, "MILLISECONDS")
        self.assertEqual(TimeUnit.SECONDS.value, "SECONDS")

    def test_highlight_style_values(self):
        self.assertEqual(HighlightStyle.FULL_ROW.value, "FULL_ROW")
        self.assertEqual(HighlightStyle.SINGLE_COLUMN.value, "SINGLE_COLUMN")

    def test_rows_to_show_values(self):
        self.assertEqual(RowsToShow.SHOW_10.value, 10)
        self.assertEqual(RowsToShow.SHOW_25.value, 25)
        self.assertEqual(RowsToShow.SHOW_50.value, 50)
        self.assertEqual(RowsToShow.SHOW_100.value, 100)
        self.assertEqual(RowsToShow.SHOW_ALL.value, -1)


class TestTableItemsFormats(unittest.TestCase):

    def test_decimal_string_format(self):
        fmt = DecimalStringFormat(min=2, max=6)
        self.assertEqual(fmt.type, "decimal")
        self.assertEqual(fmt.minDecimals, 2)
        self.assertEqual(fmt.maxDecimals, 6)

    def test_decimal_string_format_defaults(self):
        fmt = DecimalStringFormat()
        self.assertEqual(fmt.minDecimals, 4)
        self.assertEqual(fmt.maxDecimals, 4)

    def test_time_string_format(self):
        fmt = TimeStringFormat(TimeUnit.SECONDS, human_friendly=True)
        self.assertEqual(fmt.type, "time")
        self.assertEqual(fmt.unit, TimeUnit.SECONDS)
        self.assertTrue(fmt.humanFriendly)

    def test_time_string_format_not_human_friendly(self):
        fmt = TimeStringFormat(TimeUnit.MILLISECONDS)
        self.assertFalse(fmt.humanFriendly)

    def test_image_format_with_width(self):
        fmt = ImageFormat(width=100)
        self.assertEqual(fmt.type, "image")
        self.assertEqual(fmt.width, 100)

    def test_image_format_without_width(self):
        fmt = ImageFormat()
        self.assertFalse(hasattr(fmt, 'width'))

    def test_html_format_with_width(self):
        fmt = HTMLFormat(width=200)
        self.assertEqual(fmt.type, "html")
        self.assertEqual(fmt.width, 200)

    def test_html_format_without_width(self):
        fmt = HTMLFormat()
        self.assertFalse(hasattr(fmt, 'width'))


class TestTableItemsHighlighters(unittest.TestCase):

    def test_heatmap_highlighter(self):
        h = HeatmapHighlighter("col1", HighlightStyle.FULL_ROW, 0, 100, "#ff0000", "#0000ff")
        self.assertEqual(h.type, "HeatmapHighlighter")
        self.assertEqual(h.colName, "col1")
        self.assertEqual(h.style, "FULL_ROW")
        self.assertEqual(h.minVal, 0)
        self.assertEqual(h.maxVal, 100)
        self.assertEqual(h.minColor, "#ff0000")
        self.assertEqual(h.maxColor, "#0000ff")

    def test_unique_entries_highlighter_default_style(self):
        h = UniqueEntriesHighlighter("col2")
        self.assertEqual(h.type, "UniqueEntriesHighlighter")
        self.assertEqual(h.colName, "col2")
        self.assertEqual(h.style, "FULL_ROW")

    def test_unique_entries_highlighter_custom_style(self):
        h = UniqueEntriesHighlighter("col3", HighlightStyle.SINGLE_COLUMN)
        self.assertEqual(h.style, "SINGLE_COLUMN")

    def test_three_color_heatmap_highlighter(self):
        h = ThreeColorHeatmapHighlighter(
            "col1", HighlightStyle.FULL_ROW, 0, 50, 100,
            "#ff0000", "#00ff00", "#0000ff"
        )
        self.assertEqual(h.type, "ThreeColorHeatmapHighlighter")
        self.assertEqual(h.getMidVal(), 50)
        self.assertEqual(h.getMidColor(), "#00ff00")
        self.assertEqual(h.minVal, 0)
        self.assertEqual(h.maxVal, 100)


class TestTableItemsFactories(unittest.TestCase):

    def test_get_time_format_default(self):
        fmt = TableDisplayStringFormat.getTimeFormat()
        self.assertIsInstance(fmt, TimeStringFormat)
        self.assertEqual(fmt.unit, TimeUnit.MILLISECONDS)
        self.assertFalse(fmt.humanFriendly)

    def test_get_time_format_custom(self):
        fmt = TableDisplayStringFormat.getTimeFormat(TimeUnit.SECONDS, True)
        self.assertEqual(fmt.unit, TimeUnit.SECONDS)
        self.assertTrue(fmt.humanFriendly)

    def test_get_decimal_format(self):
        fmt = TableDisplayStringFormat.getDecimalFormat(2, 8)
        self.assertIsInstance(fmt, DecimalStringFormat)
        self.assertEqual(fmt.minDecimals, 2)
        self.assertEqual(fmt.maxDecimals, 8)

    def test_get_html_format(self):
        fmt = TableDisplayStringFormat.getHTMLFormat(width=300)
        self.assertIsInstance(fmt, HTMLFormat)
        self.assertEqual(fmt.width, 300)

    def test_get_image_format(self):
        fmt = TableDisplayStringFormat.getImageFormat(width=150)
        self.assertIsInstance(fmt, ImageFormat)
        self.assertEqual(fmt.width, 150)

    def test_get_data_bars_renderer(self):
        renderer = TableDisplayCellRenderer.getDataBarsRenderer()
        self.assertIsInstance(renderer, DataBarsRenderer)
        self.assertTrue(renderer.includeText)

    def test_get_data_bars_renderer_no_text(self):
        renderer = TableDisplayCellRenderer.getDataBarsRenderer(include_text=False)
        self.assertFalse(renderer.includeText)

    def test_get_heatmap_highlighter(self):
        h = TableDisplayCellHighlighter.getHeatmapHighlighter("col1")
        self.assertIsInstance(h, HeatmapHighlighter)
        self.assertEqual(h.colName, "col1")

    def test_get_unique_entries_highlighter(self):
        h = TableDisplayCellHighlighter.getUniqueEntriesHighlighter("col2")
        self.assertIsInstance(h, UniqueEntriesHighlighter)
        self.assertEqual(h.colName, "col2")


class TestTableGetTz(unittest.TestCase):

    def test_get_tz_from_datetime_index_with_tz(self):
        import pytz
        idx = pd.DatetimeIndex(["2020-01-01"], tz=pytz.timezone("US/Eastern"))
        result = Table.get_tz(idx)
        self.assertEqual(result, "US/Eastern")

    def test_get_tz_from_datetime_index_without_tz(self):
        idx = pd.DatetimeIndex(["2020-01-01"])
        result = Table.get_tz(idx)
        self.assertIsNone(result)

    def test_get_tz_from_non_datetime_index(self):
        idx = pd.Index([1, 2, 3])
        result = Table.get_tz(idx)
        self.assertIsNone(result)


class TestConvertNoneToIndexName(unittest.TestCase):

    def test_none_becomes_index(self):
        self.assertEqual(Table.convert_none_to_index_name(None), "index")

    def test_non_none_preserved(self):
        self.assertEqual(Table.convert_none_to_index_name("my_index"), "my_index")


if __name__ == '__main__':
    unittest.main()
