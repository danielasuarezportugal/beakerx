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
package com.twosigma.beakerx.table.highlight;

import com.twosigma.beakerx.chart.Color;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class ValueHighlighterTest {

  @Test
  public void constructor_setsColNameAndColors() {
    List<Color> colors = Arrays.asList(Color.RED, Color.GREEN, Color.BLUE);
    ValueHighlighter h = new ValueHighlighter("col1", colors);
    assertThat(h.getColName()).isEqualTo("col1");
    assertThat(h.getColors()).hasSize(3);
  }

  @Test
  public void getColors_returnsProvidedColors() {
    List<Color> colors = Arrays.asList(Color.BLACK);
    ValueHighlighter h = new ValueHighlighter("data", colors);
    assertThat(h.getColors()).containsExactly(Color.BLACK);
  }
}
