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

import static org.assertj.core.api.Assertions.assertThat;

public class HeatmapHighlighterTest {

  @Test
  public void constructor_colNameAndStyle_setsProperties() {
    HeatmapHighlighter h = new HeatmapHighlighter("col1", HighlightStyle.FULL_ROW);
    assertThat(h.getColName()).isEqualTo("col1");
    assertThat(h.getStyle()).isEqualTo(HighlightStyle.FULL_ROW);
    assertThat(h.getMinVal()).isNull();
    assertThat(h.getMaxVal()).isNull();
  }

  @Test
  public void constructor_withMinMax_setsValues() {
    HeatmapHighlighter h = new HeatmapHighlighter("col1", HighlightStyle.SINGLE_COLUMN, 0, 100);
    assertThat(h.getColName()).isEqualTo("col1");
    assertThat(h.getMinVal()).isEqualTo(0);
    assertThat(h.getMaxVal()).isEqualTo(100);
  }

  @Test
  public void constructor_withColors_setsColors() {
    HeatmapHighlighter h = new HeatmapHighlighter("col1", HighlightStyle.FULL_ROW, 0, 100, Color.RED, Color.BLUE);
    assertThat(h.getMinColor()).isEqualTo(Color.RED);
    assertThat(h.getMaxColor()).isEqualTo(Color.BLUE);
  }

  @Test
  public void minAndMaxColor_defaultToNull() {
    HeatmapHighlighter h = new HeatmapHighlighter("col1", HighlightStyle.FULL_ROW, 0, 100);
    assertThat(h.getMinColor()).isNull();
    assertThat(h.getMaxColor()).isNull();
  }
}
