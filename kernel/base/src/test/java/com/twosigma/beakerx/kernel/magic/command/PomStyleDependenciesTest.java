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
package com.twosigma.beakerx.kernel.magic.command;

import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class PomStyleDependenciesTest {

  @Test
  public void constructor_setsDependencies() {
    PomStyleDependencies pom = new PomStyleDependencies("<dependency>test</dependency>");
    assertThat(pom.asString()).isEqualTo("<dependency>test</dependency>");
  }

  @Test
  public void asString_returnsStoredDependencies() {
    String deps = "<dependencies><dependency>foo</dependency></dependencies>";
    PomStyleDependencies pom = new PomStyleDependencies(deps);
    assertThat(pom.asString()).isEqualTo(deps);
  }

  @Test
  public void constructor_emptyString() {
    PomStyleDependencies pom = new PomStyleDependencies("");
    assertThat(pom.asString()).isEmpty();
  }
}
