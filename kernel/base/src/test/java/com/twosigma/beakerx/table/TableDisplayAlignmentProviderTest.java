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
package com.twosigma.beakerx.table;

import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class TableDisplayAlignmentProviderTest {

  @Test
  public void allValuesExist() {
    TableDisplayAlignmentProvider[] values = TableDisplayAlignmentProvider.values();
    assertThat(values).hasSize(3);
  }

  @Test
  public void centerAlignment_hasCodeC() {
    assertThat(TableDisplayAlignmentProvider.CENTER_ALIGNMENT.getCode()).isEqualTo("C");
  }

  @Test
  public void leftAlignment_hasCodeL() {
    assertThat(TableDisplayAlignmentProvider.LEFT_ALIGNMENT.getCode()).isEqualTo("L");
  }

  @Test
  public void rightAlignment_hasCodeR() {
    assertThat(TableDisplayAlignmentProvider.RIGHT_ALIGNMENT.getCode()).isEqualTo("R");
  }

  @Test
  public void toString_returnsCode() {
    assertThat(TableDisplayAlignmentProvider.CENTER_ALIGNMENT.toString()).isEqualTo("C");
    assertThat(TableDisplayAlignmentProvider.LEFT_ALIGNMENT.toString()).isEqualTo("L");
    assertThat(TableDisplayAlignmentProvider.RIGHT_ALIGNMENT.toString()).isEqualTo("R");
  }
}
