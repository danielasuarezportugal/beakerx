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
package com.twosigma.beakerx.table.action;

import org.junit.Before;
import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class TableActionDetailsTest {

  private TableActionDetails details;

  @Before
  public void setUp() {
    details = new TableActionDetails();
  }

  @Test
  public void setRow_updatesRow() {
    details.setRow(5);
    assertThat(details.getRow()).isEqualTo(5);
  }

  @Test
  public void setCol_updatesCol() {
    details.setCol(3);
    assertThat(details.getCol()).isEqualTo(3);
  }

  @Test
  public void setContextMenuItem_updatesContextMenuItem() {
    details.setContextMenuItem("Copy");
    assertThat(details.getContextMenuItem()).isEqualTo("Copy");
  }

  @Test
  public void setTag_updatesTag() {
    details.setTag("myTag");
    assertThat(details.getTag()).isEqualTo("myTag");
  }

  @Test
  public void toString_containsRowAndCol() {
    details.setRow(1);
    details.setCol(2);
    details.setTag("test");
    String str = details.toString();
    assertThat(str).contains("1");
    assertThat(str).contains("2");
    assertThat(str).contains("test");
  }

  @Test
  public void defaultRow_isZero() {
    assertThat(details.getRow()).isEqualTo(0);
  }

  @Test
  public void defaultCol_isZero() {
    assertThat(details.getCol()).isEqualTo(0);
  }

  @Test
  public void defaultContextMenuItem_isNull() {
    assertThat(details.getContextMenuItem()).isNull();
  }

  @Test
  public void defaultTag_isNull() {
    assertThat(details.getTag()).isNull();
  }
}
