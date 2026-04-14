/*
 *  Copyright 2018 TWO SIGMA OPEN SOURCE, LLC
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
package com.twosigma.beakerx;

import org.assertj.core.api.Assertions;
import org.junit.Test;

import java.util.NoSuchElementException;

public class TryResultTest {

  @Test
  public void createResult_isResultReturnsTrue() {
    //when
    TryResult result = TryResult.createResult("hello");
    //then
    Assertions.assertThat(result.isResult()).isTrue();
    Assertions.assertThat(result.isError()).isFalse();
  }

  @Test
  public void createResult_resultReturnsValue() {
    //given
    Object value = "test value";
    //when
    TryResult result = TryResult.createResult(value);
    //then
    Assertions.assertThat(result.result()).isEqualTo(value);
  }

  @Test
  public void createResultWithNull_resultReturnsNull() {
    //when
    TryResult result = TryResult.createResult(null);
    //then
    Assertions.assertThat(result.result()).isNull();
    Assertions.assertThat(result.isResult()).isTrue();
  }

  @Test(expected = NoSuchElementException.class)
  public void createResult_errorThrowsNoSuchElementException() {
    //given
    TryResult result = TryResult.createResult("value");
    //when
    result.error();
  }

  @Test
  public void createError_isErrorReturnsTrue() {
    //when
    TryResult error = TryResult.createError("something failed");
    //then
    Assertions.assertThat(error.isError()).isTrue();
    Assertions.assertThat(error.isResult()).isFalse();
  }

  @Test
  public void createError_errorReturnsMessage() {
    //given
    String errorMsg = "evaluation failed";
    //when
    TryResult error = TryResult.createError(errorMsg);
    //then
    Assertions.assertThat(error.error()).isEqualTo(errorMsg);
  }

  @Test
  public void createErrorWithNull_errorReturnsNull() {
    //when
    TryResult error = TryResult.createError(null);
    //then
    Assertions.assertThat(error.error()).isNull();
    Assertions.assertThat(error.isError()).isTrue();
  }

  @Test(expected = NoSuchElementException.class)
  public void createError_resultThrowsNoSuchElementException() {
    //given
    TryResult error = TryResult.createError("error");
    //when
    error.result();
  }

  @Test
  public void createResultWithIntegerValue_resultReturnsInteger() {
    //given
    Integer value = 42;
    //when
    TryResult result = TryResult.createResult(value);
    //then
    Assertions.assertThat(result.result()).isEqualTo(42);
    Assertions.assertThat(result.isResult()).isTrue();
  }
}
