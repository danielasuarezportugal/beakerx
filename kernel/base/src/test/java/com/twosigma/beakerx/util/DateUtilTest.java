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

import org.assertj.core.api.Assertions;
import org.junit.Test;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

public class DateUtilTest {

  @Test
  public void dateToLong_withDate_returnsTimeInMillis() {
    //given
    long expectedMillis = 1000000000000L;
    Date date = new Date(expectedMillis);
    //when
    long result = DateUtil.dateToLong(date);
    //then
    Assertions.assertThat(result).isEqualTo(expectedMillis);
  }

  @Test
  public void dateToLong_withCalendar_returnsTimeInMillis() {
    //given
    long expectedMillis = 1000000000000L;
    Calendar calendar = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
    calendar.setTimeInMillis(expectedMillis);
    //when
    long result = DateUtil.dateToLong(calendar);
    //then
    Assertions.assertThat(result).isEqualTo(expectedMillis);
  }

  @Test
  public void dateToLong_withInstant_returnsEpochMillis() {
    //given
    long expectedMillis = 1000000000000L;
    Instant instant = Instant.ofEpochMilli(expectedMillis);
    //when
    long result = DateUtil.dateToLong(instant);
    //then
    Assertions.assertThat(result).isEqualTo(expectedMillis);
  }

  @Test
  public void dateToLong_withLocalDateTime_returnsUTCMillis() {
    //given
    LocalDateTime localDateTime = LocalDateTime.of(2020, 1, 1, 0, 0, 0);
    long expectedMillis = localDateTime.atZone(ZoneId.of("UTC")).toInstant().toEpochMilli();
    //when
    long result = DateUtil.dateToLong(localDateTime);
    //then
    Assertions.assertThat(result).isEqualTo(expectedMillis);
  }

  @Test
  public void dateToLong_withLocalDate_returnsStartOfDayUTCMillis() {
    //given
    LocalDate localDate = LocalDate.of(2020, 6, 15);
    long expectedMillis = localDate.atStartOfDay(ZoneId.of("UTC")).toInstant().toEpochMilli();
    //when
    long result = DateUtil.dateToLong(localDate);
    //then
    Assertions.assertThat(result).isEqualTo(expectedMillis);
  }

  @Test(expected = IllegalArgumentException.class)
  public void dateToLong_withString_throwsIllegalArgumentException() {
    //when
    DateUtil.dateToLong("not a date");
  }

  @Test(expected = IllegalArgumentException.class)
  public void dateToLong_withInteger_throwsIllegalArgumentException() {
    //when
    DateUtil.dateToLong(42);
  }

  @Test
  public void dateToLong_withDateEpochZero_returnsZero() {
    //given
    Date date = new Date(0);
    //when
    long result = DateUtil.dateToLong(date);
    //then
    Assertions.assertThat(result).isEqualTo(0L);
  }

  @Test
  public void dateToLong_withInstantEpochZero_returnsZero() {
    //given
    Instant instant = Instant.EPOCH;
    //when
    long result = DateUtil.dateToLong(instant);
    //then
    Assertions.assertThat(result).isEqualTo(0L);
  }
}
