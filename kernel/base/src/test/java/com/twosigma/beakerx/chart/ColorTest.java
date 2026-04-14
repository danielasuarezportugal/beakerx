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

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ColorTest {

  @Test
  public void constructor_rgb_setsColor() {
    Color color = new Color(255, 0, 0);
    assertThat(color.getRed()).isEqualTo(255);
    assertThat(color.getGreen()).isEqualTo(0);
    assertThat(color.getBlue()).isEqualTo(0);
  }

  @Test
  public void constructor_rgba_setsColor() {
    Color color = new Color(255, 0, 0, 128);
    assertThat(color.getRed()).isEqualTo(255);
    assertThat(color.getRGB()).isNotEqualTo(0);
  }

  @Test
  public void constructor_awtColor_convertsCorrectly() {
    Color color = new Color(java.awt.Color.BLUE);
    assertThat(color.getBlue()).isEqualTo(255);
    assertThat(color.getRed()).isEqualTo(0);
    assertThat(color.getGreen()).isEqualTo(0);
  }

  @Test
  public void constructor_singleInt_decodesColor() {
    Color color = new Color(0xFF0000);
    assertThat(color.getRed()).isEqualTo(255);
    assertThat(color.getGreen()).isEqualTo(0);
    assertThat(color.getBlue()).isEqualTo(0);
  }

  @Test
  public void staticConstants_exist() {
    assertThat(Color.RED.getRed()).isEqualTo(255);
    assertThat(Color.GREEN.getGreen()).isEqualTo(255);
    assertThat(Color.BLUE.getBlue()).isEqualTo(255);
    assertThat(Color.WHITE.getRed()).isEqualTo(255);
    assertThat(Color.BLACK.getRed()).isEqualTo(0);
  }

  @Test
  public void equals_sameComponents_returnsTrue() {
    Color c1 = new Color(100, 200, 50);
    Color c2 = new Color(100, 200, 50);
    assertThat(c1).isEqualTo(c2);
  }

  @Test
  public void equals_differentComponents_returnsFalse() {
    Color c1 = new Color(100, 200, 50);
    Color c2 = new Color(100, 200, 51);
    assertThat(c1).isNotEqualTo(c2);
  }

  @Test
  public void hashCode_sameComponents_sameHash() {
    Color c1 = new Color(100, 200, 50);
    Color c2 = new Color(100, 200, 50);
    assertThat(c1.hashCode()).isEqualTo(c2.hashCode());
  }

  @Test
  public void getRGB_returnsPackedValue() {
    Color color = new Color(255, 128, 64, 200);
    int rgb = color.getRGB();
    assertThat(rgb).isNotEqualTo(0);
  }

  @Test
  public void constructor_invalidRange_throwsException() {
    assertThatThrownBy(() -> new Color(256, 0, 0))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  public void constructor_negativeValue_throwsException() {
    assertThatThrownBy(() -> new Color(-1, 0, 0))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  public void additionalColors_exist() {
    assertThat(Color.CYAN).isNotNull();
    assertThat(Color.MAGENTA).isNotNull();
    assertThat(Color.YELLOW).isNotNull();
    assertThat(Color.ORANGE).isNotNull();
    assertThat(Color.PINK).isNotNull();
    assertThat(Color.GRAY).isNotNull();
    assertThat(Color.LIGHT_GRAY).isNotNull();
    assertThat(Color.DARK_GRAY).isNotNull();
    assertThat(Color.PURPLE).isNotNull();
    assertThat(Color.INDIGO).isNotNull();
    assertThat(Color.MAROON).isNotNull();
    assertThat(Color.OLIVE).isNotNull();
    assertThat(Color.LIGHT_GREEN).isNotNull();
    assertThat(Color.DARK_GREEN).isNotNull();
    assertThat(Color.LIGHT_BLUE).isNotNull();
    assertThat(Color.ORANGE_RED).isNotNull();
  }
}
