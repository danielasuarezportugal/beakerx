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

public class GradientColorTest {

  @Test
  public void brownRedYellow_hasColors() {
    assertThat(GradientColor.BROWN_RED_YELLOW.getColors()).isNotNull();
    assertThat(GradientColor.BROWN_RED_YELLOW.getColors().length).isEqualTo(3);
  }

  @Test
  public void greenYellowWhite_hasColors() {
    assertThat(GradientColor.GREEN_YELLOW_WHITE.getColors()).isNotNull();
    assertThat(GradientColor.GREEN_YELLOW_WHITE.getColors().length).isEqualTo(6);
  }

  @Test
  public void whiteBlue_hasColors() {
    assertThat(GradientColor.WHITE_BLUE.getColors()).isNotNull();
    assertThat(GradientColor.WHITE_BLUE.getColors().length).isEqualTo(9);
  }

  @Test
  public void constructor_withBeakerxColors() {
    List<Object> colors = Arrays.asList(new Color(255, 0, 0), new Color(0, 255, 0));
    GradientColor gc = new GradientColor(colors);
    assertThat(gc.getColors()).hasSize(2);
  }

  @Test
  public void constructor_withAwtColors() {
    List<Object> colors = Arrays.asList(java.awt.Color.RED, java.awt.Color.GREEN);
    GradientColor gc = new GradientColor(colors);
    assertThat(gc.getColors()).hasSize(2);
  }

  @Test
  public void constructor_emptyList_usesBrownRedYellow() {
    List<Object> colors = Arrays.asList();
    GradientColor gc = new GradientColor(colors);
    assertThat(gc.getColors()).isEqualTo(GradientColor.BROWN_RED_YELLOW.getColors());
  }

  @Test
  public void constructor_invalidType_throwsException() {
    List<Object> colors = Arrays.asList("not a color");
    assertThatThrownBy(() -> new GradientColor(colors))
        .isInstanceOf(IllegalArgumentException.class);
  }
}
