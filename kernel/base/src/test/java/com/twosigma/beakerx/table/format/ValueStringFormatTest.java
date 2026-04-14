/*
 *  Copyright 2017 TWO SIGMA OPEN SOURCE, LLC
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package com.twosigma.beakerx.table.format;

import org.junit.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class ValueStringFormatTest {

  @Test
  public void constructor_withColumnAndValues_setsValues() {
    List<?> vals = Arrays.asList("a", "b", "c");
    ValueStringFormat fmt = new ValueStringFormat("col1", vals);
    assertThat(fmt.getValues()).containsKey("col1");
    assertThat(fmt.getValues().get("col1")).isEqualTo(vals);
  }

  @Test
  public void constructor_withMap_setsValues() {
    Map<String, List<?>> map = new HashMap<>();
    map.put("col1", Arrays.asList(1, 2));
    map.put("col2", Arrays.asList(3, 4));
    ValueStringFormat fmt = new ValueStringFormat(map);
    assertThat(fmt.getValues()).hasSize(2);
    assertThat(fmt.getValues().get("col1")).isEqualTo(Arrays.asList(1, 2));
  }
}
