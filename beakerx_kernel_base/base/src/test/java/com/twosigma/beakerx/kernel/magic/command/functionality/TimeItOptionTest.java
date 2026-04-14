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
package com.twosigma.beakerx.kernel.magic.command.functionality;

import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class TimeItOptionTest {

  @Test
  public void defaultValues() {
    // when
    TimeItOption option = new TimeItOption();
    // then
    assertThat(option.getNumber()).isEqualTo(0);
    assertThat(option.getRepeat()).isEqualTo(3);
    assertThat(option.getQuietMode()).isFalse();
  }

  @Test
  public void setNumber() {
    // given
    TimeItOption option = new TimeItOption();
    // when
    option.setNumber(100);
    // then
    assertThat(option.getNumber()).isEqualTo(100);
  }

  @Test
  public void setRepeat() {
    // given
    TimeItOption option = new TimeItOption();
    // when
    option.setRepeat(7);
    // then
    assertThat(option.getRepeat()).isEqualTo(7);
  }

  @Test
  public void setQuietMode() {
    // given
    TimeItOption option = new TimeItOption();
    // when
    option.setQuietMode(true);
    // then
    assertThat(option.getQuietMode()).isTrue();
  }

  @Test
  public void setAllOptions() {
    // given
    TimeItOption option = new TimeItOption();
    // when
    option.setNumber(50);
    option.setRepeat(10);
    option.setQuietMode(true);
    // then
    assertThat(option.getNumber()).isEqualTo(50);
    assertThat(option.getRepeat()).isEqualTo(10);
    assertThat(option.getQuietMode()).isTrue();
  }

  @Test
  public void setNumberToZero() {
    // given
    TimeItOption option = new TimeItOption();
    option.setNumber(100);
    // when
    option.setNumber(0);
    // then
    assertThat(option.getNumber()).isEqualTo(0);
  }

  @Test
  public void setNegativeNumber() {
    // given
    TimeItOption option = new TimeItOption();
    // when
    option.setNumber(-1);
    // then
    assertThat(option.getNumber()).isEqualTo(-1);
  }
}
