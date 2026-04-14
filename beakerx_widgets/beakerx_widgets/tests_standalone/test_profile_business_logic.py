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

import importlib
import importlib.util
import json
import os
import tempfile
import unittest


def _import_profile_module():
    """Import profile module directly to avoid beakerx __init__.py import chain."""
    base_dir = os.path.join(os.path.dirname(__file__), '..', 'beakerx', 'spark')
    spec = importlib.util.spec_from_file_location(
        "spark_profile",
        os.path.join(base_dir, "profile.py")
    )
    mod = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(mod)
    return mod


_profile_mod = _import_profile_module()
Profile = _profile_mod.Profile
_get_path_to_beakerx_json = _profile_mod._get_path_to_beakerx_json


class TestGetPathToBeakerxJson(unittest.TestCase):

    def test_returns_path_from_jupyter_config_dir_env(self):
        original = os.environ.get("JUPYTER_CONFIG_DIR")
        try:
            os.environ["JUPYTER_CONFIG_DIR"] = "/custom/jupyter/config"
            result = _get_path_to_beakerx_json()
            self.assertEqual(result, "/custom/jupyter/config" + os.path.sep + "beakerx.json")
        finally:
            if original is not None:
                os.environ["JUPYTER_CONFIG_DIR"] = original
            else:
                os.environ.pop("JUPYTER_CONFIG_DIR", None)

    def test_returns_home_jupyter_path_when_no_env(self):
        original = os.environ.pop("JUPYTER_CONFIG_DIR", None)
        try:
            result = _get_path_to_beakerx_json()
            from pathlib import Path
            expected = str(Path.home()) + os.path.sep + ".jupyter" + os.path.sep + "beakerx.json"
            self.assertEqual(result, expected)
        finally:
            if original is not None:
                os.environ["JUPYTER_CONFIG_DIR"] = original


class TestProfile(unittest.TestCase):

    def setUp(self):
        self.test_data = {
            "beakerx": {
                "spark_options": {
                    "current_profile": "default",
                    "profiles": [
                        {
                            "name": "default",
                            "spark.executor.memory": "4g",
                            "spark.master": "local[4]",
                            "spark.executor.cores": "4",
                            "properties": []
                        }
                    ]
                }
            }
        }
        self.temp_file = tempfile.NamedTemporaryFile(
            mode='w', suffix='.json', delete=False
        )
        json.dump(self.test_data, self.temp_file, indent=2)
        self.temp_file.close()
        self.profile = Profile(path_to_beakerx_json=self.temp_file.name)

    def tearDown(self):
        if os.path.exists(self.temp_file.name):
            os.remove(self.temp_file.name)

    def test_load_beakerx_json(self):
        result, err = self.profile.load_beakerx_json()
        self.assertIsNone(err)
        self.assertIn("beakerx", result)
        self.assertIn("spark_options", result["beakerx"])

    def test_load_profiles(self):
        result, err = self.profile.load_profiles()
        self.assertIsNone(err)
        self.assertIn("profiles", result)
        self.assertIn("current_profile", result)

    def test_load_profiles_returns_correct_data(self):
        result, err = self.profile.load_profiles()
        profiles = result["profiles"]
        self.assertEqual(len(profiles), 1)
        self.assertEqual(profiles[0]["name"], "default")
        self.assertEqual(profiles[0]["spark.executor.memory"], "4g")

    def test_save_profiles(self):
        new_profiles = [
            {
                "name": "test_profile",
                "spark.executor.memory": "16g",
                "spark.master": "local[8]",
                "spark.executor.cores": "8",
                "properties": [{"name": "p1", "value": "v1"}]
            }
        ]
        result, err = self.profile.save(new_profiles)
        self.assertTrue(result)
        self.assertIsNone(err)

        loaded, _ = self.profile.load_profiles()
        self.assertEqual(len(loaded["profiles"]), 1)
        self.assertEqual(loaded["profiles"][0]["name"], "test_profile")
        self.assertEqual(loaded["profiles"][0]["spark.executor.memory"], "16g")

    def test_save_current_profile(self):
        result, err = self.profile.save_current_profile("my_new_profile")
        self.assertTrue(result)
        self.assertIsNone(err)

        loaded, _ = self.profile.load_profiles()
        self.assertEqual(loaded["current_profile"], "my_new_profile")

    def test_save_preserves_other_data(self):
        new_profiles = [{"name": "new"}]
        self.profile.save(new_profiles)

        result, _ = self.profile.load_beakerx_json()
        self.assertIn("current_profile", result["beakerx"]["spark_options"])

    def test_save_current_profile_preserves_profiles_list(self):
        self.profile.save_current_profile("changed")

        result, _ = self.profile.load_profiles()
        self.assertEqual(len(result["profiles"]), 1)
        self.assertEqual(result["profiles"][0]["name"], "default")

    def test_dump_produces_sorted_json(self):
        new_profiles = [{"name": "z_profile"}, {"name": "a_profile"}]
        self.profile.save(new_profiles)

        with open(self.temp_file.name) as f:
            content = f.read()
        data = json.loads(content)
        keys = list(data.keys())
        self.assertEqual(keys, sorted(keys))

    def test_err_is_none_class_attribute(self):
        self.assertIsNone(Profile.ERR)

    def test_default_path_used_when_none(self):
        profile = Profile(path_to_beakerx_json=None)
        expected_suffix = "beakerx.json"
        self.assertTrue(profile.path_to_beakerx_json.endswith(expected_suffix))


if __name__ == '__main__':
    unittest.main()
