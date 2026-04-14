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
package com.twosigma.beakerx.table.highlight;

import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class HighlightStyleTest {

  @Test
  public void allValuesExist() {
    HighlightStyle[] values = HighlightStyle.values();
    assertThat(values).hasSize(2);
  }

  @Test
  public void valueOf_FULL_ROW() {
    assertThat(HighlightStyle.valueOf("FULL_ROW")).isEqualTo(HighlightStyle.FULL_ROW);
  }

  @Test
  public void valueOf_SINGLE_COLUMN() {
    assertThat(HighlightStyle.valueOf("SINGLE_COLUMN")).isEqualTo(HighlightStyle.SINGLE_COLUMN);
  }
}
