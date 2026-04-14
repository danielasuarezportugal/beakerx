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
package com.twosigma.beakerx.chart.categoryplot.plotitem;

import com.twosigma.beakerx.chart.xychart.plotitem.StrokeType;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CategoryLinesTest {

  private CategoryLines lines;

  @Before
  public void setUp() {
    lines = new CategoryLines();
  }

  @Test
  public void defaultWidth_is1point5() {
    assertThat(lines.getWidth()).isEqualTo(1.5f);
  }

  @Test
  public void setWidth_updatesWidth() {
    lines.setWidth(3.0f);
    assertThat(lines.getWidth()).isEqualTo(3.0f);
  }

  @Test
  public void defaultStyle_isSolid() {
    assertThat(lines.getStyle()).isEqualTo(StrokeType.SOLID);
  }

  @Test
  public void setStyle_updatesStyle() {
    lines.setStyle(StrokeType.DASH);
    assertThat(lines.getStyle()).isEqualTo(StrokeType.DASH);
  }

  @Test
  public void setStyle_list_setsStyles() {
    List<StrokeType> styles = Arrays.asList(StrokeType.SOLID, StrokeType.DOT);
    lines.setStyle(styles);
    assertThat(lines.getStyles()).isEqualTo(styles);
  }

  @Test
  public void defaultInterpolation_isNull() {
    assertThat(lines.getInterpolation()).isNull();
  }

  @Test
  public void setInterpolation_zero_succeeds() {
    lines.setInterpolation(0);
    assertThat(lines.getInterpolation()).isEqualTo(0);
  }

  @Test
  public void setInterpolation_two_succeeds() {
    lines.setInterpolation(2);
    assertThat(lines.getInterpolation()).isEqualTo(2);
  }

  @Test
  public void setInterpolation_three_throwsException() {
    assertThatThrownBy(() -> lines.setInterpolation(3))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  public void setInterpolation_negative_throwsException() {
    assertThatThrownBy(() -> lines.setInterpolation(-1))
        .isInstanceOf(IllegalArgumentException.class);
  }
}
