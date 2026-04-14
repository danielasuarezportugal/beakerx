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
package com.twosigma.beakerx.jvm.serialization;

import com.twosigma.beakerx.CodeCell;
import org.junit.Test;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;

public class BeakerCodeCellListTest {

  @Test
  public void theList_canBeSetAndRetrieved() {
    BeakerCodeCellList cellList = new BeakerCodeCellList();
    CodeCell cell = new CodeCell();
    cell.setCellType("code");
    cellList.theList = Arrays.asList(cell);
    assertThat(cellList.theList).hasSize(1);
    assertThat(cellList.theList.get(0).getCellType()).isEqualTo("code");
  }

  @Test
  public void theList_defaultIsNull() {
    BeakerCodeCellList cellList = new BeakerCodeCellList();
    assertThat(cellList.theList).isNull();
  }
}
