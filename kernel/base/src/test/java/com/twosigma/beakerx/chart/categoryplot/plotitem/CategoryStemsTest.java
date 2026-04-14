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

public class CategoryStemsTest {

  private CategoryStems stems;

  @Before
  public void setUp() {
    stems = new CategoryStems();
  }

  @Test
  public void defaultWidth_is1point5() {
    assertThat(stems.getWidth()).isEqualTo(1.5f);
  }

  @Test
  public void setWidth_updatesWidth() {
    stems.setWidth(3.0f);
    assertThat(stems.getWidth()).isEqualTo(3.0f);
  }

  @Test
  public void defaultStyle_isSolid() {
    assertThat(stems.getStyle()).isEqualTo(StrokeType.SOLID);
  }

  @Test
  public void setStyle_updatesStyle() {
    stems.setStyle(StrokeType.DASH);
    assertThat(stems.getStyle()).isEqualTo(StrokeType.DASH);
  }

  @Test
  public void setStyle_list_setsStyles() {
    List<StrokeType> styles = Arrays.asList(StrokeType.SOLID, StrokeType.DOT);
    stems.setStyle(styles);
    assertThat(stems.getStyles()).isEqualTo(styles);
  }

  @Test
  public void defaultStyles_isNull() {
    assertThat(stems.getStyles()).isNull();
  }
}
