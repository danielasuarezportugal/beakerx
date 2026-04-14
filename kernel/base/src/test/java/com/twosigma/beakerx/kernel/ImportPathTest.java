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

public class ImportPathTest {

  @Test
  public void constructor_setsImportPath() {
    ImportPath ip = new ImportPath("java.util.List");
    assertThat(ip.asString()).isEqualTo("java.util.List");
  }

  @Test
  public void isStatic_nonStaticImport_returnsFalse() {
    ImportPath ip = new ImportPath("java.util.List");
    assertThat(ip.isStatic()).isFalse();
  }

  @Test
  public void isStatic_staticImport_returnsTrue() {
    ImportPath ip = new ImportPath("static java.util.Collections.emptyList");
    assertThat(ip.isStatic()).isTrue();
  }

  @Test
  public void path_nonStaticImport_returnsAsIs() {
    ImportPath ip = new ImportPath("java.util.List");
    assertThat(ip.path()).isEqualTo("java.util.List");
  }

  @Test
  public void path_staticImport_removesStaticPrefix() {
    ImportPath ip = new ImportPath("static java.util.Collections.emptyList");
    assertThat(ip.path()).isEqualTo("java.util.Collections.emptyList");
  }

  @Test
  public void equals_sameImport_returnsTrue() {
    ImportPath ip1 = new ImportPath("java.util.List");
    ImportPath ip2 = new ImportPath("java.util.List");
    assertThat(ip1).isEqualTo(ip2);
  }

  @Test
  public void equals_differentImport_returnsFalse() {
    ImportPath ip1 = new ImportPath("java.util.List");
    ImportPath ip2 = new ImportPath("java.util.Map");
    assertThat(ip1).isNotEqualTo(ip2);
  }

  @Test
  public void hashCode_sameImport_sameHash() {
    ImportPath ip1 = new ImportPath("java.util.List");
    ImportPath ip2 = new ImportPath("java.util.List");
    assertThat(ip1.hashCode()).isEqualTo(ip2.hashCode());
  }

  @Test
  public void constructor_emptyString_throwsException() {
    assertThatThrownBy(() -> new ImportPath(""))
        .isInstanceOf(IllegalStateException.class);
  }

  @Test
  public void constructor_null_throwsException() {
    assertThatThrownBy(() -> new ImportPath(null))
        .isInstanceOf(NullPointerException.class);
  }

  @Test
  public void toString_isNotNull() {
    ImportPath ip = new ImportPath("java.util.List");
    assertThat(ip.toString()).isNotNull();
  }
}
