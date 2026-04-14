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
package com.twosigma.beakerx.chart;

import org.assertj.core.api.Assertions;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListColorConverterTest {

  @Test
  public void convertListOfColors_returnsListOfColors() {
    //given
    List<Object> colorList = new ArrayList<>();
    colorList.add(new Color(255, 0, 0));
    colorList.add(new Color(0, 255, 0));
    //when
    List<Color> result = ListColorConverter.convert(colorList);
    //then
    Assertions.assertThat(result).hasSize(2);
    Assertions.assertThat(result.get(0).getRed()).isEqualTo(255);
    Assertions.assertThat(result.get(1).getGreen()).isEqualTo(255);
  }

  @Test
  public void convertListOfAwtColors_returnsListOfBeakerxColors() {
    //given
    List<Object> colorList = new ArrayList<>();
    colorList.add(new java.awt.Color(100, 150, 200));
    //when
    List<Color> result = ListColorConverter.convert(colorList);
    //then
    Assertions.assertThat(result).hasSize(1);
    Assertions.assertThat(result.get(0).getRed()).isEqualTo(100);
    Assertions.assertThat(result.get(0).getGreen()).isEqualTo(150);
    Assertions.assertThat(result.get(0).getBlue()).isEqualTo(200);
  }

  @Test
  public void convertMixedColorList_returnsCorrectColors() {
    //given
    List<Object> colorList = new ArrayList<>();
    colorList.add(new Color(10, 20, 30));
    colorList.add(new java.awt.Color(40, 50, 60));
    //when
    List<Color> result = ListColorConverter.convert(colorList);
    //then
    Assertions.assertThat(result).hasSize(2);
    Assertions.assertThat(result.get(0).getRed()).isEqualTo(10);
    Assertions.assertThat(result.get(1).getRed()).isEqualTo(40);
  }

  @Test
  public void convertEmptyList_returnsEmptyList() {
    //given
    List<Object> colorList = new ArrayList<>();
    //when
    List<Color> result = ListColorConverter.convert(colorList);
    //then
    Assertions.assertThat(result).isEmpty();
  }

  @Test(expected = IllegalArgumentException.class)
  public void convertInvalidType_throwsIllegalArgumentException() {
    //given
    List<Object> colorList = new ArrayList<>();
    colorList.add("not a color");
    //when
    ListColorConverter.convert(colorList);
  }

  @Test(expected = IllegalArgumentException.class)
  public void convertMixedWithInvalidType_throwsIllegalArgumentException() {
    //given
    List<Object> colorList = new ArrayList<>();
    colorList.add(new Color(255, 0, 0));
    colorList.add(42);
    //when
    ListColorConverter.convert(colorList);
  }
}
