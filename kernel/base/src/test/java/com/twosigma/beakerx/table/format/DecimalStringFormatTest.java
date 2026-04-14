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
package com.twosigma.beakerx.table.format;

import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class DecimalStringFormatTest {

  @Test
  public void defaultConstructor_setsDefaultDecimals() {
    DecimalStringFormat fmt = new DecimalStringFormat();
    assertThat(fmt.getMinDecimals()).isEqualTo(4);
    assertThat(fmt.getMaxDecimals()).isEqualTo(4);
  }

  @Test
  public void constructor_withValues_setsDecimals() {
    DecimalStringFormat fmt = new DecimalStringFormat(2, 8);
    assertThat(fmt.getMinDecimals()).isEqualTo(2);
    assertThat(fmt.getMaxDecimals()).isEqualTo(8);
  }

  @Test
  public void constructor_withZero_setsZeroDecimals() {
    DecimalStringFormat fmt = new DecimalStringFormat(0, 0);
    assertThat(fmt.getMinDecimals()).isEqualTo(0);
    assertThat(fmt.getMaxDecimals()).isEqualTo(0);
  }
}
