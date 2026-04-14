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
package com.twosigma.beakerx.chart.treemap;

import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ModeTest {

  @Test
  public void allValuesExist() {
    Mode[] values = Mode.values();
    assertThat(values).hasSize(4);
  }

  @Test
  public void squarify_jsName() {
    assertThat(Mode.SQUARIFY.getJsName()).isEqualTo("squarify");
  }

  @Test
  public void slice_jsName() {
    assertThat(Mode.SLICE.getJsName()).isEqualTo("slice");
  }

  @Test
  public void dice_jsName() {
    assertThat(Mode.DICE.getJsName()).isEqualTo("dice");
  }

  @Test
  public void sliceDic_jsName() {
    assertThat(Mode.SLICE_DIC.getJsName()).isEqualTo("slice-dic");
  }
}
