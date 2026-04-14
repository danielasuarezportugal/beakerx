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
package com.twosigma.beakerx.chart;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ChartUtilsTest {

  @Test
  public void convertColors_beakerxColors_convertsSuccessfully() {
    List colors = Arrays.asList(new Color(255, 0, 0), new Color(0, 255, 0));
    List<Object> result = ChartUtils.convertColors(colors, "error");
    assertThat(result).hasSize(2);
    assertThat(result.get(0)).isInstanceOf(Color.class);
  }

  @Test
  public void convertColors_awtColors_convertsToBeakerxColors() {
    List colors = Arrays.asList(java.awt.Color.RED, java.awt.Color.BLUE);
    List<Object> result = ChartUtils.convertColors(colors, "error");
    assertThat(result).hasSize(2);
    assertThat(result.get(0)).isInstanceOf(Color.class);
  }

  @Test
  public void convertColors_nestedList_convertsRecursively() {
    List innerColors = Arrays.asList(new Color(255, 0, 0));
    List colors = Arrays.asList(innerColors);
    List<Object> result = ChartUtils.convertColors(colors, "error");
    assertThat(result).hasSize(1);
    assertThat(result.get(0)).isInstanceOf(List.class);
  }

  @Test
  public void convertColors_invalidType_throwsException() {
    List colors = Arrays.asList("not a color");
    assertThatThrownBy(() -> ChartUtils.convertColors(colors, "custom error"))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessage("custom error");
  }

  @Test
  public void convertColors_emptyList_returnsEmptyList() {
    List colors = Arrays.asList();
    List<Object> result = ChartUtils.convertColors(colors, "error");
    assertThat(result).isEmpty();
  }
}
