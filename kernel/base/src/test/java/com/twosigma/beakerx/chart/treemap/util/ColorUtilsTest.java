/*
 *  Copyright 2014 TWO SIGMA OPEN SOURCE, LLC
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
package com.twosigma.beakerx.chart.treemap.util;

import com.twosigma.beakerx.chart.Color;
import org.assertj.core.api.Assertions;
import org.junit.Test;

public class ColorUtilsTest {

  @Test
  public void interpolateColor_atFractionZero_returnsFirstColor() {
    //given
    java.awt.Color color1 = new java.awt.Color(255, 0, 0);
    java.awt.Color color2 = new java.awt.Color(0, 0, 255);
    //when
    Color result = ColorUtils.interpolateColor(color1, color2, 0.0f);
    //then
    Assertions.assertThat(result.getRed()).isEqualTo(255);
    Assertions.assertThat(result.getGreen()).isEqualTo(0);
    Assertions.assertThat(result.getBlue()).isEqualTo(0);
  }

  @Test
  public void interpolateColor_atFractionOne_returnsSecondColor() {
    //given
    java.awt.Color color1 = new java.awt.Color(255, 0, 0);
    java.awt.Color color2 = new java.awt.Color(0, 0, 255);
    //when
    Color result = ColorUtils.interpolateColor(color1, color2, 1.0f);
    //then
    Assertions.assertThat(result.getRed()).isEqualTo(0);
    Assertions.assertThat(result.getGreen()).isEqualTo(0);
    Assertions.assertThat(result.getBlue()).isEqualTo(255);
  }

  @Test
  public void interpolateColor_atFractionHalf_returnsMidpointColor() {
    //given
    java.awt.Color color1 = new java.awt.Color(0, 0, 0);
    java.awt.Color color2 = new java.awt.Color(254, 254, 254);
    //when
    Color result = ColorUtils.interpolateColor(color1, color2, 0.5f);
    //then
    Assertions.assertThat(result.getRed()).isBetween(126, 128);
    Assertions.assertThat(result.getGreen()).isBetween(126, 128);
    Assertions.assertThat(result.getBlue()).isBetween(126, 128);
  }

  @Test
  public void interpolateColor_fractionAboveOne_clampedToOne() {
    //given
    java.awt.Color color1 = new java.awt.Color(255, 0, 0);
    java.awt.Color color2 = new java.awt.Color(0, 0, 255);
    //when
    Color result = ColorUtils.interpolateColor(color1, color2, 2.0f);
    //then
    Assertions.assertThat(result.getRed()).isEqualTo(0);
    Assertions.assertThat(result.getBlue()).isEqualTo(255);
  }

  @Test
  public void interpolateColor_fractionBelowZero_clampedToZero() {
    //given
    java.awt.Color color1 = new java.awt.Color(255, 0, 0);
    java.awt.Color color2 = new java.awt.Color(0, 0, 255);
    //when
    Color result = ColorUtils.interpolateColor(color1, color2, -1.0f);
    //then
    Assertions.assertThat(result.getRed()).isEqualTo(255);
    Assertions.assertThat(result.getBlue()).isEqualTo(0);
  }

  @Test
  public void interpolateColor_withAlpha_alphaIsForcedToFullByColorConstructor() {
    //given
    // ColorUtils uses new Color(int rgb) which forces alpha to 0xFF
    java.awt.Color color1 = new java.awt.Color(0, 0, 0, 0);
    java.awt.Color color2 = new java.awt.Color(0, 0, 0, 255);
    //when
    Color result = ColorUtils.interpolateColor(color1, color2, 0.5f);
    //then
    int alpha = (result.getRGB() >> 24) & 0xFF;
    Assertions.assertThat(alpha).isEqualTo(255);
  }

  @Test
  public void interpolateColor_sameColors_returnsSameColor() {
    //given
    java.awt.Color color = new java.awt.Color(100, 150, 200);
    //when
    Color result = ColorUtils.interpolateColor(color, color, 0.5f);
    //then
    Assertions.assertThat(result.getRed()).isEqualTo(100);
    Assertions.assertThat(result.getGreen()).isEqualTo(150);
    Assertions.assertThat(result.getBlue()).isEqualTo(200);
  }
}
