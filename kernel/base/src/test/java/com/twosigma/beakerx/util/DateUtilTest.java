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
package com.twosigma.beakerx.util;

import org.junit.Test;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Calendar;
import java.util.Date;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class DateUtilTest {

  @Test
  public void dateToLong_date_returnsTimeInMillis() {
    Date date = new Date(1000L);
    assertThat(DateUtil.dateToLong(date)).isEqualTo(1000L);
  }

  @Test
  public void dateToLong_calendar_returnsTimeInMillis() {
    Calendar cal = Calendar.getInstance();
    cal.setTimeInMillis(2000L);
    assertThat(DateUtil.dateToLong(cal)).isEqualTo(2000L);
  }

  @Test
  public void dateToLong_instant_returnsEpochMilli() {
    Instant instant = Instant.ofEpochMilli(3000L);
    assertThat(DateUtil.dateToLong(instant)).isEqualTo(3000L);
  }

  @Test
  public void dateToLong_localDateTime_returnsMillis() {
    LocalDateTime ldt = LocalDateTime.of(2020, 1, 1, 0, 0, 0);
    long result = DateUtil.dateToLong(ldt);
    assertThat(result).isGreaterThan(0);
  }

  @Test
  public void dateToLong_localDate_returnsMillis() {
    LocalDate ld = LocalDate.of(2020, 1, 1);
    long result = DateUtil.dateToLong(ld);
    assertThat(result).isGreaterThan(0);
  }

  @Test
  public void dateToLong_invalidType_throwsException() {
    assertThatThrownBy(() -> DateUtil.dateToLong("not a date"))
        .isInstanceOf(IllegalArgumentException.class);
  }
}
