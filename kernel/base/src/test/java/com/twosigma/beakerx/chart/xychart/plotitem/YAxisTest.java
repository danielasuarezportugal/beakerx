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
package com.twosigma.beakerx.chart.xychart.plotitem;

import org.junit.Before;
import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class YAxisTest {

  private YAxis yAxis;

  @Before
  public void setUp() {
    yAxis = new YAxis();
  }

  @Test
  public void defaultConstructor_setsEmptyLabel() {
    assertThat(yAxis.getLabel()).isEmpty();
  }

  @Test
  public void constructor_withLabel_setsLabel() {
    YAxis axis = new YAxis("Y Axis");
    assertThat(axis.getLabel()).isEqualTo("Y Axis");
  }

  @Test
  public void constructor_withMargins_setsMargins() {
    YAxis axis = new YAxis(0.1, 0.2);
    assertThat(axis.getLowerMargin()).isEqualTo(0.1);
    assertThat(axis.getUpperMargin()).isEqualTo(0.2);
  }

  @Test
  public void constructor_withLabelAndMargins_setsAll() {
    YAxis axis = new YAxis("label", 0.5, 1.0);
    assertThat(axis.getLabel()).isEqualTo("label");
    assertThat(axis.getLowerMargin()).isEqualTo(0.5);
    assertThat(axis.getUpperMargin()).isEqualTo(1.0);
  }

  @Test
  public void defaultAutoRange_isTrue() {
    assertThat(yAxis.getAutoRange()).isTrue();
  }

  @Test
  public void setAutoRange_updatesAutoRange() {
    yAxis.setAutoRange(false);
    assertThat(yAxis.getAutoRange()).isFalse();
  }

  @Test
  public void defaultAutoRangeIncludesZero_isFalse() {
    assertThat(yAxis.getAutoRangeIncludesZero()).isFalse();
  }

  @Test
  public void setAutoRangeIncludesZero_updatesValue() {
    yAxis.setAutoRangeIncludesZero(true);
    assertThat(yAxis.getAutoRangeIncludesZero()).isTrue();
  }

  @Test
  public void setBound_setsLowerAndUpperBound() {
    yAxis.setBound(10.0, 100.0);
    assertThat(yAxis.getLowerBound()).isEqualTo(10.0);
    assertThat(yAxis.getUpperBound()).isEqualTo(100.0);
    assertThat(yAxis.getAutoRange()).isFalse();
  }

  @Test
  public void defaultLog_isFalse() {
    assertThat(yAxis.getLog()).isFalse();
  }

  @Test
  public void setLog_updatesLog() {
    yAxis.setLog(true);
    assertThat(yAxis.getLog()).isTrue();
  }

  @Test
  public void defaultLogBase_isTen() {
    assertThat(yAxis.getLogBase()).isEqualTo(10.0);
  }

  @Test
  public void setLogBase_updatesLogBase() {
    yAxis.setLogBase(2.0);
    assertThat(yAxis.getLogBase()).isEqualTo(2.0);
  }

  @Test
  public void setLabel_updatesLabel() {
    yAxis.setLabel("New Label");
    assertThat(yAxis.getLabel()).isEqualTo("New Label");
  }

  @Test
  public void clone_returnsNewInstance() throws CloneNotSupportedException {
    yAxis.setLabel("cloned");
    YAxis cloned = (YAxis) yAxis.clone();
    assertThat(cloned.getLabel()).isEqualTo("cloned");
    assertThat(cloned).isNotSameAs(yAxis);
  }
}
