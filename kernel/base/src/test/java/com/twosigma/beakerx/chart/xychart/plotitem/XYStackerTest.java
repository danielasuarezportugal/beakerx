/*
 *  Copyright 2014 TWO SIGMA OPEN SOURCE, LLC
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

import org.assertj.core.api.Assertions;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class XYStackerTest {

  @Test
  public void stackEmptyList_returnsEmptyList() {
    //given
    List<BasedXYGraphics> emptyList = new ArrayList<>();
    //when
    List<BasedXYGraphics> result = XYStacker.stack(emptyList);
    //then
    Assertions.assertThat(result).isEmpty();
  }

  @Test
  public void stackSingleItem_returnsSameItem() {
    //given
    Bars bar = new Bars();
    bar.setY(Arrays.asList(1, 2, 3));
    List<BasedXYGraphics> singleList = new ArrayList<>();
    singleList.add(bar);
    //when
    List<BasedXYGraphics> result = XYStacker.stack(singleList);
    //then
    Assertions.assertThat(result).hasSize(1);
    Assertions.assertThat(result.get(0).getY()).containsExactly(1, 2, 3);
  }

  @Test
  public void stackTwoItems_secondItemYsAreAccumulated() {
    //given
    Bars bar1 = new Bars();
    bar1.setY(Arrays.asList(1, 2, 3));
    Bars bar2 = new Bars();
    bar2.setY(Arrays.asList(4, 5, 6));
    List<BasedXYGraphics> list = new ArrayList<>();
    list.add(bar1);
    list.add(bar2);
    //when
    List<BasedXYGraphics> result = XYStacker.stack(list);
    //then
    Assertions.assertThat(result).hasSize(2);
    Assertions.assertThat(result.get(0).getY()).containsExactly(1, 2, 3);
    List<Number> secondYs = result.get(1).getY();
    Assertions.assertThat(secondYs.get(0).doubleValue()).isEqualTo(5.0);
    Assertions.assertThat(secondYs.get(1).doubleValue()).isEqualTo(7.0);
    Assertions.assertThat(secondYs.get(2).doubleValue()).isEqualTo(9.0);
  }

  @Test
  public void stackThreeItems_valuesAreAccumulatedSequentially() {
    //given
    Bars bar1 = new Bars();
    bar1.setY(Arrays.asList(1, 1, 1));
    Bars bar2 = new Bars();
    bar2.setY(Arrays.asList(2, 2, 2));
    Bars bar3 = new Bars();
    bar3.setY(Arrays.asList(3, 3, 3));
    List<BasedXYGraphics> list = new ArrayList<>();
    list.add(bar1);
    list.add(bar2);
    list.add(bar3);
    //when
    List<BasedXYGraphics> result = XYStacker.stack(list);
    //then
    Assertions.assertThat(result).hasSize(3);
    // first stays the same
    Assertions.assertThat(result.get(0).getY().get(0).doubleValue()).isEqualTo(1.0);
    // second = 2+1 = 3
    Assertions.assertThat(result.get(1).getY().get(0).doubleValue()).isEqualTo(3.0);
    // third = 3+3 = 6
    Assertions.assertThat(result.get(2).getY().get(0).doubleValue()).isEqualTo(6.0);
  }

  @Test
  public void stackUnequalSizes_padsToMaxSize() {
    //given
    Bars bar1 = new Bars();
    bar1.setY(Arrays.asList(10, 20));
    Bars bar2 = new Bars();
    bar2.setY(Arrays.asList(1, 2, 3, 4));
    List<BasedXYGraphics> list = new ArrayList<>();
    list.add(bar1);
    list.add(bar2);
    //when
    List<BasedXYGraphics> result = XYStacker.stack(list);
    //then
    Assertions.assertThat(result).hasSize(2);
    // bar1 should be padded to size 4
    Assertions.assertThat(result.get(0).getY()).hasSize(4);
    // bar2 ys should be accumulated on top of padded bar1
    Assertions.assertThat(result.get(1).getY()).hasSize(4);
  }

  @Test
  public void stackSetsBaseOnSecondItem() {
    //given
    Bars bar1 = new Bars();
    bar1.setY(Arrays.asList(5, 10));
    Bars bar2 = new Bars();
    bar2.setY(Arrays.asList(3, 7));
    List<BasedXYGraphics> list = new ArrayList<>();
    list.add(bar1);
    list.add(bar2);
    //when
    List<BasedXYGraphics> result = XYStacker.stack(list);
    //then
    // The second item should have bases set to the first item's Y values
    List<Number> bases = result.get(1).getBases();
    Assertions.assertThat(bases).isNotNull();
    Assertions.assertThat(bases.get(0).doubleValue()).isEqualTo(5.0);
    Assertions.assertThat(bases.get(1).doubleValue()).isEqualTo(10.0);
  }
}
