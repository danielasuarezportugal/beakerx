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
package com.twosigma.beakerx.chart.legend;

import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LegendPositionTest {

  @Test
  public void defaultConstructor_setsTopRight() {
    LegendPosition pos = new LegendPosition();
    assertThat(pos.getPosition()).isEqualTo(LegendPosition.Position.TOP_RIGHT);
  }

  @Test
  public void constructor_withPosition_setsPosition() {
    LegendPosition pos = new LegendPosition(LegendPosition.Position.BOTTOM_LEFT);
    assertThat(pos.getPosition()).isEqualTo(LegendPosition.Position.BOTTOM_LEFT);
  }

  @Test
  public void constructor_withCoordinates_setsXAndY() {
    LegendPosition pos = new LegendPosition(new int[]{100, 200});
    assertThat(pos.getX()).isEqualTo(100);
    assertThat(pos.getY()).isEqualTo(200);
  }

  @Test
  public void constructor_withSingleCoordinate_setsX() {
    LegendPosition pos = new LegendPosition(new int[]{50});
    assertThat(pos.getX()).isEqualTo(50);
    assertThat(pos.getY()).isEqualTo(0);
  }

  @Test
  public void constructor_withEmptyCoordinates_setsDefaults() {
    LegendPosition pos = new LegendPosition(new int[]{});
    assertThat(pos.getX()).isEqualTo(0);
    assertThat(pos.getY()).isEqualTo(0);
  }

  @Test
  public void setPosition_updatesPosition() {
    LegendPosition pos = new LegendPosition();
    pos.setPosition(LegendPosition.Position.LEFT);
    assertThat(pos.getPosition()).isEqualTo(LegendPosition.Position.LEFT);
  }

  @Test
  public void setX_updatesX() {
    LegendPosition pos = new LegendPosition();
    pos.setX(42);
    assertThat(pos.getX()).isEqualTo(42);
  }

  @Test
  public void setY_updatesY() {
    LegendPosition pos = new LegendPosition();
    pos.setY(99);
    assertThat(pos.getY()).isEqualTo(99);
  }

  @Test
  public void staticConstants_exist() {
    assertThat(LegendPosition.TOP.getPosition()).isEqualTo(LegendPosition.Position.TOP);
    assertThat(LegendPosition.LEFT.getPosition()).isEqualTo(LegendPosition.Position.LEFT);
    assertThat(LegendPosition.BOTTOM.getPosition()).isEqualTo(LegendPosition.Position.BOTTOM);
    assertThat(LegendPosition.RIGHT.getPosition()).isEqualTo(LegendPosition.Position.RIGHT);
    assertThat(LegendPosition.TOP_LEFT.getPosition()).isEqualTo(LegendPosition.Position.TOP_LEFT);
    assertThat(LegendPosition.TOP_RIGHT.getPosition()).isEqualTo(LegendPosition.Position.TOP_RIGHT);
    assertThat(LegendPosition.BOTTOM_LEFT.getPosition()).isEqualTo(LegendPosition.Position.BOTTOM_LEFT);
    assertThat(LegendPosition.BOTTOM_RIGHT.getPosition()).isEqualTo(LegendPosition.Position.BOTTOM_RIGHT);
  }
}
