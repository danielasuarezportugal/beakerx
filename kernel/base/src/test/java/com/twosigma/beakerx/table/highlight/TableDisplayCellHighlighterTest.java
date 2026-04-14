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

public class TableDisplayCellHighlighterTest {

  @Test
  public void getHeatmapHighlighter_columnOnly_returnsHighlighter() {
    TableDisplayCellHighlighter h = TableDisplayCellHighlighter.getHeatmapHighlighter("col1");
    assertThat(h).isNotNull();
    assertThat(h).isInstanceOf(HeatmapHighlighter.class);
  }

  @Test
  public void getHeatmapHighlighter_withStyle_returnsHighlighter() {
    TableDisplayCellHighlighter h = TableDisplayCellHighlighter.getHeatmapHighlighter("col1", HighlightStyle.SINGLE_COLUMN);
    assertThat(h).isNotNull();
  }

  @Test
  public void getHeatmapHighlighter_withMinMax_returnsHighlighter() {
    TableDisplayCellHighlighter h = TableDisplayCellHighlighter.getHeatmapHighlighter("col1", 0, 100);
    assertThat(h).isNotNull();
  }

  @Test
  public void getHeatmapHighlighter_withStyleAndMinMax_returnsHighlighter() {
    TableDisplayCellHighlighter h = TableDisplayCellHighlighter.getHeatmapHighlighter("col1", HighlightStyle.FULL_ROW, 0, 100);
    assertThat(h).isNotNull();
  }

  @Test
  public void getHeatmapHighlighter_withColors_returnsHighlighter() {
    TableDisplayCellHighlighter h = TableDisplayCellHighlighter.getHeatmapHighlighter("col1", 0, 100, Color.RED, Color.BLUE);
    assertThat(h).isNotNull();
  }

  @Test
  public void getUniqueEntriesHighlighter_columnOnly_returnsHighlighter() {
    TableDisplayCellHighlighter h = TableDisplayCellHighlighter.getUniqueEntriesHighlighter("col1");
    assertThat(h).isNotNull();
    assertThat(h).isInstanceOf(UniqueEntriesHighlighter.class);
  }

  @Test
  public void getUniqueEntriesHighlighter_withStyle_returnsHighlighter() {
    TableDisplayCellHighlighter h = TableDisplayCellHighlighter.getUniqueEntriesHighlighter("col1", HighlightStyle.SINGLE_COLUMN);
    assertThat(h).isNotNull();
  }

  @Test
  public void staticConstants_exist() {
    assertThat(TableDisplayCellHighlighter.FULL_ROW).isEqualTo(HighlightStyle.FULL_ROW);
    assertThat(TableDisplayCellHighlighter.SINGLE_COLUMN).isEqualTo(HighlightStyle.SINGLE_COLUMN);
  }
}
