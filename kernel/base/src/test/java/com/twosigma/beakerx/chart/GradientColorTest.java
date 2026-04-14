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
package com.twosigma.beakerx.chart;

import org.assertj.core.api.Assertions;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GradientColorTest {

  @Test
  public void brownRedYellow_hasThreeColors() {
    //when
    Color[] colors = GradientColor.BROWN_RED_YELLOW.getColors();
    //then
    Assertions.assertThat(colors).hasSize(3);
    Assertions.assertThat(colors[0].getRed()).isEqualTo(120);
    Assertions.assertThat(colors[0].getGreen()).isEqualTo(0);
    Assertions.assertThat(colors[0].getBlue()).isEqualTo(4);
  }

  @Test
  public void greenYellowWhite_hasSixColors() {
    //when
    Color[] colors = GradientColor.GREEN_YELLOW_WHITE.getColors();
    //then
    Assertions.assertThat(colors).hasSize(6);
    Assertions.assertThat(colors[0].getGreen()).isEqualTo(170);
  }

  @Test
  public void whiteBlue_hasNineColors() {
    //when
    Color[] colors = GradientColor.WHITE_BLUE.getColors();
    //then
    Assertions.assertThat(colors).hasSize(9);
  }

  @Test
  public void constructWithListOfBeakerColors_hasCorrectColors() {
    //given
    List<Object> colorList = new ArrayList<>();
    colorList.add(new Color(255, 0, 0));
    colorList.add(new Color(0, 255, 0));
    colorList.add(new Color(0, 0, 255));
    //when
    GradientColor gradient = new GradientColor(colorList);
    //then
    Assertions.assertThat(gradient.getColors()).hasSize(3);
    Assertions.assertThat(gradient.getColors()[0].getRed()).isEqualTo(255);
    Assertions.assertThat(gradient.getColors()[1].getGreen()).isEqualTo(255);
    Assertions.assertThat(gradient.getColors()[2].getBlue()).isEqualTo(255);
  }

  @Test
  public void constructWithListOfAwtColors_hasCorrectColors() {
    //given
    List<Object> colorList = new ArrayList<>();
    colorList.add(new java.awt.Color(100, 150, 200));
    //when
    GradientColor gradient = new GradientColor(colorList);
    //then
    Assertions.assertThat(gradient.getColors()).hasSize(1);
    Assertions.assertThat(gradient.getColors()[0].getRed()).isEqualTo(100);
  }

  @Test
  public void constructWithEmptyList_usesDefaultBrownRedYellow() {
    //given
    List<Object> emptyList = new ArrayList<>();
    //when
    GradientColor gradient = new GradientColor(emptyList);
    //then
    Assertions.assertThat(gradient.getColors()).hasSize(3);
    Assertions.assertThat(gradient.getColors()[0].getRed()).isEqualTo(120);
  }

  @Test(expected = IllegalArgumentException.class)
  public void constructWithInvalidType_throwsIllegalArgumentException() {
    //given
    List<Object> colorList = new ArrayList<>();
    colorList.add("not a color");
    //when
    new GradientColor(colorList);
  }

  @Test
  public void constructWithMixedColorTypes_hasCorrectColors() {
    //given
    List<Object> colorList = new ArrayList<>();
    colorList.add(new Color(10, 20, 30));
    colorList.add(new java.awt.Color(40, 50, 60));
    //when
    GradientColor gradient = new GradientColor(colorList);
    //then
    Assertions.assertThat(gradient.getColors()).hasSize(2);
    Assertions.assertThat(gradient.getColors()[0].getRed()).isEqualTo(10);
    Assertions.assertThat(gradient.getColors()[1].getRed()).isEqualTo(40);
  }
}
