/*
 *  Copyright 2018 TWO SIGMA OPEN SOURCE, LLC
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
package com.twosigma.beakerx.table;

import com.twosigma.beakerx.chart.Color;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.twosigma.beakerx.table.serializer.TableDisplaySerializer.ALIGNMENT_FOR_COLUMN;
import static com.twosigma.beakerx.table.serializer.TableDisplaySerializer.COLUMNS_FROZEN;
import static com.twosigma.beakerx.table.serializer.TableDisplaySerializer.COLUMNS_VISIBLE;
import static com.twosigma.beakerx.table.serializer.TableDisplaySerializer.COLUMN_ORDER;
import static com.twosigma.beakerx.table.serializer.TableDisplaySerializer.DATA_FONT_SIZE;
import static com.twosigma.beakerx.table.serializer.TableDisplaySerializer.FILTERED_VALUES;
import static com.twosigma.beakerx.table.serializer.TableDisplaySerializer.FONT_COLOR;
import static com.twosigma.beakerx.table.serializer.TableDisplaySerializer.HAS_INDEX;
import static com.twosigma.beakerx.table.serializer.TableDisplaySerializer.HEADERS_VERTICAL;
import static com.twosigma.beakerx.table.serializer.TableDisplaySerializer.HEADER_FONT_SIZE;
import static com.twosigma.beakerx.table.serializer.TableDisplaySerializer.TIME_ZONE;
import static com.twosigma.beakerx.table.serializer.TableDisplaySerializer.TOOLTIPS;
import static com.twosigma.beakerx.table.serializer.TableDisplaySerializer.VALUES;
import static com.twosigma.beakerx.table.serializer.ObservableTableDisplaySerializer.DOUBLE_CLICK_TAG;
import static com.twosigma.beakerx.table.serializer.ObservableTableDisplaySerializer.HAS_DOUBLE_CLICK_ACTION;
import static org.assertj.core.api.Assertions.assertThat;

public class TableDisplayToJsonTest {

  private TableDisplayToJson toJson;

  @Before
  public void setUp() {
    toJson = new TableDisplayToJson();
  }

  @Test
  public void serializeAlignmentForColumn() {
    // given
    Map<String, TableDisplayAlignmentProvider> alignmentMap = new LinkedHashMap<>();
    alignmentMap.put("name", TableDisplayAlignmentProvider.CENTER_ALIGNMENT);
    alignmentMap.put("age", TableDisplayAlignmentProvider.RIGHT_ALIGNMENT);
    // when
    Map<Object, Object> result = toJson.serializeAlignmentForColumn(alignmentMap);
    // then
    assertThat(result).containsKey(ALIGNMENT_FOR_COLUMN);
    Map alignments = (Map) result.get(ALIGNMENT_FOR_COLUMN);
    assertThat(alignments).hasSize(2);
    assertThat(alignments.get("name")).isEqualTo("C");
    assertThat(alignments.get("age")).isEqualTo("R");
  }

  @Test
  public void serializeColumnsFrozen() {
    // given
    Map<String, Boolean> frozenMap = new LinkedHashMap<>();
    frozenMap.put("col1", true);
    frozenMap.put("col2", false);
    // when
    Map<Object, Object> result = toJson.serializeColumnsFrozen(frozenMap);
    // then
    assertThat(result).containsKey(COLUMNS_FROZEN);
    Map frozen = (Map) result.get(COLUMNS_FROZEN);
    assertThat(frozen.get("col1")).isEqualTo(true);
    assertThat(frozen.get("col2")).isEqualTo(false);
  }

  @Test
  public void serializeColumnsVisible() {
    // given
    Map<String, Boolean> visibleMap = new LinkedHashMap<>();
    visibleMap.put("id", true);
    visibleMap.put("secret", false);
    // when
    Map<Object, Object> result = toJson.serializeColumnsVisible(visibleMap);
    // then
    assertThat(result).containsKey(COLUMNS_VISIBLE);
    Map visible = (Map) result.get(COLUMNS_VISIBLE);
    assertThat(visible.get("id")).isEqualTo(true);
    assertThat(visible.get("secret")).isEqualTo(false);
  }

  @Test
  public void serializeColumnOrder() {
    // given
    List<String> order = Arrays.asList("col3", "col1", "col2");
    // when
    Map<Object, Object> result = toJson.serializeColumnOrder(order);
    // then
    assertThat(result).containsKey(COLUMN_ORDER);
    List resultOrder = (List) result.get(COLUMN_ORDER);
    assertThat(resultOrder).containsExactly("col3", "col1", "col2");
  }

  @Test
  public void serializeColumnOrderEmpty() {
    // when
    Map<Object, Object> result = toJson.serializeColumnOrder(Collections.emptyList());
    // then
    assertThat(result).containsKey(COLUMN_ORDER);
    List resultOrder = (List) result.get(COLUMN_ORDER);
    assertThat(resultOrder).isEmpty();
  }

  @Test
  public void serializeTooltips() {
    // given
    List<List<String>> tooltips = Arrays.asList(
            Arrays.asList("tip1", "tip2"),
            Arrays.asList("tip3", "tip4")
    );
    // when
    Map<Object, Object> result = toJson.serializeTooltips(tooltips);
    // then
    assertThat(result).containsKey(TOOLTIPS);
  }

  @Test
  public void serializeDataFontSize() {
    // when
    Map<Object, Object> result = toJson.serializeDataFontSize(14);
    // then
    assertThat(result).containsKey(DATA_FONT_SIZE);
    assertThat(result.get(DATA_FONT_SIZE)).isEqualTo(14);
  }

  @Test
  public void serializeHeaderFontSize() {
    // when
    Map<Object, Object> result = toJson.serializeHeaderFontSize(18);
    // then
    assertThat(result).containsKey(HEADER_FONT_SIZE);
    assertThat(result.get(HEADER_FONT_SIZE)).isEqualTo(18);
  }

  @Test
  public void serializeHeadersVerticalTrue() {
    // when
    Map<Object, Object> result = toJson.serializeHeadersVertical(true);
    // then
    assertThat(result).containsKey(HEADERS_VERTICAL);
    assertThat(result.get(HEADERS_VERTICAL)).isEqualTo(true);
  }

  @Test
  public void serializeHeadersVerticalFalse() {
    // when
    Map<Object, Object> result = toJson.serializeHeadersVertical(false);
    // then
    assertThat(result.get(HEADERS_VERTICAL)).isEqualTo(false);
  }

  @Test
  public void serializeRowsToShow() {
    // when
    Map<Object, Object> result = toJson.serializeRowsToShow(RowsToShow.SHOW_25);
    // then
    assertThat(result).containsKey("rowsToShow");
    assertThat(result.get("rowsToShow")).isEqualTo(25);
  }

  @Test
  public void serializeRowsToShowAll() {
    // when
    Map<Object, Object> result = toJson.serializeRowsToShow(RowsToShow.SHOW_ALL);
    // then
    assertThat(result.get("rowsToShow")).isEqualTo(-1);
  }

  @Test
  public void serializeHasIndex() {
    // when
    Map<Object, Object> result = toJson.serializeHasIndex("true");
    // then
    assertThat(result).containsKey(HAS_INDEX);
    assertThat(result.get(HAS_INDEX)).isEqualTo("true");
  }

  @Test
  public void serializeTimeZone() {
    // when
    Map<Object, Object> result = toJson.serializeTimeZone("America/New_York");
    // then
    assertThat(result).containsKey(TIME_ZONE);
    assertThat(result.get(TIME_ZONE)).isEqualTo("America/New_York");
  }

  @Test
  public void serializeDoubleClickAction() {
    // when
    Map<Object, Object> result = toJson.serializeDoubleClickAction("myTag", true);
    // then
    assertThat(result).containsKey(HAS_DOUBLE_CLICK_ACTION);
    assertThat(result).containsKey(DOUBLE_CLICK_TAG);
    assertThat(result.get(HAS_DOUBLE_CLICK_ACTION)).isEqualTo(true);
    assertThat(result.get(DOUBLE_CLICK_TAG)).isEqualTo("myTag");
  }

  @Test
  public void serializeDoubleClickActionFalse() {
    // when
    Map<Object, Object> result = toJson.serializeDoubleClickAction(null, false);
    // then
    assertThat(result.get(HAS_DOUBLE_CLICK_ACTION)).isEqualTo(false);
    assertThat(result.get(DOUBLE_CLICK_TAG)).isNull();
  }

  @Test
  public void serializeValues() {
    // given
    List<Object> values = Arrays.asList("a", "b", "c");
    // when
    Map<Object, Object> result = toJson.serializeValues(values);
    // then
    assertThat(result).containsKey(VALUES);
    assertThat((List) result.get(VALUES)).containsExactly("a", "b", "c");
  }

  @Test
  public void serializeValuesWithFonts() {
    // given
    List<Object> values = Arrays.asList("a", "b");
    Map<Object, Object> fonts = new LinkedHashMap<>();
    fonts.put("fontKey", "fontValue");
    // when
    Map<Object, Object> result = toJson.serializeValuesWithFonts(values, fonts);
    // then
    assertThat(result).containsKey(VALUES);
    assertThat(result).containsKey("fontKey");
    assertThat(result.get("fontKey")).isEqualTo("fontValue");
  }

  @Test
  public void serializeFontColor() {
    // given
    List<List<Color>> fontColors = new ArrayList<>();
    List<Color> row1 = Arrays.asList(Color.RED, Color.BLUE);
    fontColors.add(row1);
    // when
    Map<Object, Object> result = toJson.serializeFontColor(fontColors);
    // then
    assertThat(result).containsKey(FONT_COLOR);
    List<List<String>> resultColors = (List<List<String>>) result.get(FONT_COLOR);
    assertThat(resultColors).hasSize(1);
    assertThat(resultColors.get(0)).hasSize(2);
  }

  @Test
  public void serializeFilteredValues() {
    // given
    List<List<?>> filtered = new ArrayList<>();
    filtered.add(Arrays.asList("a", "b"));
    filtered.add(Arrays.asList("c", "d"));
    // when
    Map<Object, Object> result = toJson.serializeFilteredValues(filtered);
    // then
    assertThat(result).containsKey(FILTERED_VALUES);
    List<List<String>> resultFiltered = (List<List<String>>) result.get(FILTERED_VALUES);
    assertThat(resultFiltered).hasSize(2);
  }

  @Test
  public void serializeEmptyColumnsFrozen() {
    // when
    Map<Object, Object> result = toJson.serializeColumnsFrozen(Collections.emptyMap());
    // then
    assertThat(result).containsKey(COLUMNS_FROZEN);
    Map frozen = (Map) result.get(COLUMNS_FROZEN);
    assertThat(frozen).isEmpty();
  }
}
