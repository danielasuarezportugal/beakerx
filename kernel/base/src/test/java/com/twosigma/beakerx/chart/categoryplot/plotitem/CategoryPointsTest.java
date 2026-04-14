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

import com.twosigma.beakerx.chart.Color;
import com.twosigma.beakerx.chart.xychart.plotitem.ShapeType;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class CategoryPointsTest {

  private CategoryPoints points;

  @Before
  public void setUp() {
    points = new CategoryPoints();
  }

  @Test
  public void defaultSize_is6() {
    assertThat(points.getSize()).isEqualTo(6.0f);
  }

  @Test
  public void setSize_number_updatesSize() {
    points.setSize(10);
    assertThat(points.getSize()).isEqualTo(10.0f);
  }

  @Test
  public void setSize_list_setSizes() {
    List<Number> sizes = Arrays.asList(5, 10, 15);
    points.setSize(sizes);
    assertThat(points.getSizes()).isEqualTo(sizes);
  }

  @Test
  public void defaultShape_isDefault() {
    assertThat(points.getShape()).isEqualTo(ShapeType.DEFAULT);
  }

  @Test
  public void setShape_updatesShape() {
    points.setShape(ShapeType.CIRCLE);
    assertThat(points.getShape()).isEqualTo(ShapeType.CIRCLE);
  }

  @Test
  public void setShape_list_setsShapes() {
    List<ShapeType> shapes = Arrays.asList(ShapeType.CIRCLE, ShapeType.SQUARE);
    points.setShape(shapes);
    assertThat(points.getShapes()).isEqualTo(shapes);
  }

  @Test
  public void setFill_boolean_setsBaseFill() {
    points.setFill(true);
    assertThat(points.getFill()).isTrue();
  }

  @Test
  public void setFill_list_setsFills() {
    List<Boolean> fills = Arrays.asList(true, false, true);
    points.setFill(fills);
    assertThat(points.getFills()).isEqualTo(fills);
  }

  @Test
  public void setOutlineColor_color_setsOutlineColor() {
    Color color = new Color(255, 0, 0);
    points.setOutlineColor(color);
    assertThat(points.getOutlineColor()).isEqualTo(color);
  }

  @Test
  public void setOutlineColor_awtColor_setsOutlineColor() {
    points.setOutlineColor(java.awt.Color.RED);
    assertThat(points.getOutlineColor()).isNotNull();
  }

  @Test
  public void setOutlineColor_nullList_setsOutlineColorsToNull() {
    points.setOutlineColor((List<Object>) null);
    assertThat(points.getOutlineColors()).isNull();
  }
}
