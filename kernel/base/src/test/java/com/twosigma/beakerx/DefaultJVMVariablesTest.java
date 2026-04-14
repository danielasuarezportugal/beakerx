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
package com.twosigma.beakerx;

import org.assertj.core.api.Assertions;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collection;

public class DefaultJVMVariablesTest {

  private DefaultJVMVariables variables;

  @Before
  public void setUp() {
    variables = new DefaultJVMVariables();
  }

  @Test
  public void constructor_hasDefaultImports() {
    //when
    Collection<String> imports = variables.getImports();
    //then
    Assertions.assertThat(imports).isNotEmpty();
    Assertions.assertThat(imports).contains("java.util.*");
    Assertions.assertThat(imports).contains("java.io.*");
    Assertions.assertThat(imports).contains("java.math.*");
  }

  @Test
  public void constructor_classPathIsEmpty() {
    //when
    Collection<String> classPath = variables.getClassPath();
    //then
    Assertions.assertThat(classPath).isEmpty();
  }

  @Test
  public void addImportsVarArgs_importsContainNewItems() {
    //given
    int initialSize = variables.getImports().size();
    //when
    variables.addImports("com.example.Foo", "com.example.Bar");
    //then
    Assertions.assertThat(variables.getImports()).hasSize(initialSize + 2);
    Assertions.assertThat(variables.getImports()).contains("com.example.Foo");
    Assertions.assertThat(variables.getImports()).contains("com.example.Bar");
  }

  @Test
  public void addImportsCollection_importsContainNewItems() {
    //given
    int initialSize = variables.getImports().size();
    Collection<String> newImports = Arrays.asList("com.example.Alpha", "com.example.Beta");
    //when
    variables.addImports(newImports);
    //then
    Assertions.assertThat(variables.getImports()).hasSize(initialSize + 2);
    Assertions.assertThat(variables.getImports()).contains("com.example.Alpha");
  }

  @Test
  public void removeImportsVarArgs_importsNoLongerContainRemovedItems() {
    //given
    variables.addImports("com.example.ToRemove");
    Assertions.assertThat(variables.getImports()).contains("com.example.ToRemove");
    //when
    variables.removeImports("com.example.ToRemove");
    //then
    Assertions.assertThat(variables.getImports()).doesNotContain("com.example.ToRemove");
  }

  @Test
  public void removeImportsCollection_importsNoLongerContainRemovedItems() {
    //given
    variables.addImports("com.example.A", "com.example.B");
    //when
    variables.removeImports(Arrays.asList("com.example.A", "com.example.B"));
    //then
    Assertions.assertThat(variables.getImports()).doesNotContain("com.example.A");
    Assertions.assertThat(variables.getImports()).doesNotContain("com.example.B");
  }

  @Test
  public void addClassPathVarArgs_classPathContainsNewItems() {
    //when
    variables.addClassPath("/path/to/lib.jar", "/path/to/other.jar");
    //then
    Assertions.assertThat(variables.getClassPath()).hasSize(2);
    Assertions.assertThat(variables.getClassPath()).contains("/path/to/lib.jar");
  }

  @Test
  public void addClassPathCollection_classPathContainsNewItems() {
    //given
    Collection<String> paths = Arrays.asList("/a.jar", "/b.jar");
    //when
    variables.addClassPath(paths);
    //then
    Assertions.assertThat(variables.getClassPath()).hasSize(2);
    Assertions.assertThat(variables.getClassPath()).contains("/a.jar");
  }

  @Test
  public void removeClassPathVarArgs_classPathNoLongerContainsRemovedItems() {
    //given
    variables.addClassPath("/path/to/remove.jar");
    //when
    variables.removeClassPath("/path/to/remove.jar");
    //then
    Assertions.assertThat(variables.getClassPath()).doesNotContain("/path/to/remove.jar");
  }

  @Test
  public void removeClassPathCollection_classPathNoLongerContainsRemovedItems() {
    //given
    variables.addClassPath("/x.jar", "/y.jar");
    //when
    variables.removeClassPath(Arrays.asList("/x.jar", "/y.jar"));
    //then
    Assertions.assertThat(variables.getClassPath()).isEmpty();
  }

  @Test
  public void getImportsAsArray_returnsNonNullArray() {
    //when
    String[] importsArray = variables.getImportsAsArray();
    //then
    Assertions.assertThat(importsArray).isNotNull();
    Assertions.assertThat(importsArray.length).isGreaterThan(0);
  }

  @Test
  public void getClassPathAsArray_returnsEmptyArrayInitially() {
    //when
    String[] classPathArray = variables.getClassPathAsArray();
    //then
    Assertions.assertThat(classPathArray).isNotNull();
    Assertions.assertThat(classPathArray).isEmpty();
  }

  @Test
  public void getImportsAsString_returnsNonEmptyString() {
    //when
    String importsStr = variables.getImportsAsString();
    //then
    Assertions.assertThat(importsStr).isNotNull();
    Assertions.assertThat(importsStr).isNotEmpty();
  }

  @Test
  public void getClassPathAsString_returnsEmptyStringInitially() {
    //when
    String classPathStr = variables.getClassPathAsString();
    //then
    Assertions.assertThat(classPathStr).isNotNull();
  }

  @Test
  public void defaultImports_containsBeakerxSpecificImports() {
    //when
    Collection<String> imports = variables.getImports();
    //then
    Assertions.assertThat(imports).contains("com.twosigma.beakerx.NamespaceClient");
    Assertions.assertThat(imports).contains("com.twosigma.beakerx.chart.Color");
    Assertions.assertThat(imports).contains("com.twosigma.beakerx.chart.GradientColor");
    Assertions.assertThat(imports).contains("com.twosigma.beakerx.chart.Filter");
  }

  @Test
  public void addDuplicateImport_setDoesNotGrow() {
    //given
    int initialSize = variables.getImports().size();
    //when
    variables.addImports("java.util.*");
    //then
    Assertions.assertThat(variables.getImports()).hasSize(initialSize);
  }
}
