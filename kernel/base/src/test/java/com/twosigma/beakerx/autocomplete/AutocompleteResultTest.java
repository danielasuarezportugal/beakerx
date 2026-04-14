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
package com.twosigma.beakerx.autocomplete;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class AutocompleteResultTest {

  @Test
  public void constructor_setsMatchesAndStartIndex() {
    List<String> matches = Arrays.asList("foo", "bar");
    AutocompleteResult result = new AutocompleteResult(matches, 5);
    assertThat(result.getMatches()).isEqualTo(matches);
    assertThat(result.getStartIndex()).isEqualTo(5);
  }

  @Test
  public void getMatches_returnsMatches() {
    List<String> matches = Arrays.asList("abc");
    AutocompleteResult result = new AutocompleteResult(matches, 0);
    assertThat(result.getMatches()).hasSize(1);
    assertThat(result.getMatches().get(0)).isEqualTo("abc");
  }

  @Test
  public void equals_sameValues_returnsTrue() {
    AutocompleteResult r1 = new AutocompleteResult(Arrays.asList("a"), 1);
    AutocompleteResult r2 = new AutocompleteResult(Arrays.asList("a"), 1);
    assertThat(r1).isEqualTo(r2);
  }

  @Test
  public void equals_differentValues_returnsFalse() {
    AutocompleteResult r1 = new AutocompleteResult(Arrays.asList("a"), 1);
    AutocompleteResult r2 = new AutocompleteResult(Arrays.asList("b"), 1);
    assertThat(r1).isNotEqualTo(r2);
  }

  @Test
  public void toString_isNotNull() {
    AutocompleteResult result = new AutocompleteResult(Arrays.asList("x"), 0);
    assertThat(result.toString()).isNotNull();
  }

  @Test
  public void hashCode_sameValues_sameHash() {
    AutocompleteResult r1 = new AutocompleteResult(Arrays.asList("a"), 1);
    AutocompleteResult r2 = new AutocompleteResult(Arrays.asList("a"), 1);
    assertThat(r1.hashCode()).isEqualTo(r2.hashCode());
  }
}
