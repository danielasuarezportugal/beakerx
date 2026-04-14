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
package com.twosigma.beakerx.kernel;

import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PathToJarTest {

  @Test
  public void constructor_existingPath_setsPath() {
    // Use the gradle wrapper jar that definitely exists
    PathToJar p = new PathToJar("/home/ubuntu/repos/beakerx/kernel/gradle/wrapper/gradle-wrapper.jar");
    assertThat(p.getPath()).isNotNull();
    assertThat(p.getPath()).endsWith("gradle-wrapper.jar");
  }

  @Test
  public void getUrl_existingPath_returnsUrl() {
    PathToJar p = new PathToJar("/home/ubuntu/repos/beakerx/kernel/gradle/wrapper/gradle-wrapper.jar");
    assertThat(p.getUrl()).isNotNull();
    assertThat(p.getUrl().toString()).contains("gradle-wrapper.jar");
  }

  @Test
  public void constructor_nonExistingPath_throwsException() {
    assertThatThrownBy(() -> new PathToJar("/nonexistent/path/to.jar"))
        .isInstanceOf(RuntimeException.class)
        .hasMessageContaining("Path does not exist");
  }

  @Test
  public void constructor_null_throwsException() {
    assertThatThrownBy(() -> new PathToJar(null))
        .isInstanceOf(NullPointerException.class);
  }

  @Test
  public void equals_samePath_returnsTrue() {
    PathToJar p1 = new PathToJar("/home/ubuntu/repos/beakerx/kernel/gradle/wrapper/gradle-wrapper.jar");
    PathToJar p2 = new PathToJar("/home/ubuntu/repos/beakerx/kernel/gradle/wrapper/gradle-wrapper.jar");
    assertThat(p1).isEqualTo(p2);
  }

  @Test
  public void hashCode_samePath_sameHash() {
    PathToJar p1 = new PathToJar("/home/ubuntu/repos/beakerx/kernel/gradle/wrapper/gradle-wrapper.jar");
    PathToJar p2 = new PathToJar("/home/ubuntu/repos/beakerx/kernel/gradle/wrapper/gradle-wrapper.jar");
    assertThat(p1.hashCode()).isEqualTo(p2.hashCode());
  }

  @Test
  public void toString_isNotNull() {
    PathToJar p = new PathToJar("/home/ubuntu/repos/beakerx/kernel/gradle/wrapper/gradle-wrapper.jar");
    assertThat(p.toString()).isNotNull();
  }
}
