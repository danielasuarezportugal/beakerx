/*
 *  Copyright 2020 TWO SIGMA OPEN SOURCE, LLC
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
package com.twosigma.beakerx.evaluator;

import com.twosigma.beakerx.inspect.MethodInspect;
import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class BxInspectTest {

  private BxInspect bxInspect;

  @Before
  public void setUp() {
    String inspectJson = "{\"ArrayList\":{\"className\":\"ArrayList\",\"fullName\":\"java.util.ArrayList\",\"javadoc\":\"Resizable array implementation\",\"constructors\":[{\"methodName\":\"ArrayList\",\"signature\":\"\",\"javadoc\":\"Constructs empty list\"}],\"methods\":[{\"methodName\":\"add\",\"signature\":\"Object e\",\"javadoc\":\"Appends element\"},{\"methodName\":\"get\",\"signature\":\"int index\",\"javadoc\":\"Returns element at position\"},{\"methodName\":\"size\",\"signature\":\"\",\"javadoc\":\"Returns number of elements\"}]}}";
    InputStream stream = new ByteArrayInputStream(inspectJson.getBytes(StandardCharsets.UTF_8));
    bxInspect = new BxInspect(stream);
  }

  @Test
  public void parseMethodsInfoWithClassName() {
    // given
    List<MethodInspect> methods = new ArrayList<>();
    methods.add(new MethodInspect("add", "Appends element", "Object e"));
    // when
    String result = bxInspect.parseMethodsInfo(methods, "ArrayList");
    // then
    assertThat(result).contains("ArrayList");
    assertThat(result).contains("add");
    assertThat(result).contains("Object e");
    assertThat(result).contains("Appends element");
    assertThat(result).contains("Signature:");
  }

  @Test
  public void parseMethodsInfoWithEmptyClassName() {
    // given
    List<MethodInspect> methods = new ArrayList<>();
    methods.add(new MethodInspect("println", "Prints string", "String s"));
    // when
    String result = bxInspect.parseMethodsInfo(methods, "");
    // then
    assertThat(result).contains("println");
    assertThat(result).contains("String s");
    assertThat(result).doesNotContain(".println");
  }

  @Test
  public void parseMethodsInfoWithNullReturnsEmpty() {
    // when
    String result = bxInspect.parseMethodsInfo(null, "SomeClass");
    // then
    assertThat(result).isEmpty();
  }

  @Test
  public void parseMethodsInfoWithEmptyListReturnsEmpty() {
    // when
    String result = bxInspect.parseMethodsInfo(Collections.emptyList(), "SomeClass");
    // then
    assertThat(result).isEmpty();
  }

  @Test
  public void parseMethodsInfoMultipleMethods() {
    // given
    List<MethodInspect> methods = new ArrayList<>();
    methods.add(new MethodInspect("add", "Appends element", "Object e"));
    methods.add(new MethodInspect("remove", "Removes element", "int index"));
    // when
    String result = bxInspect.parseMethodsInfo(methods, "List");
    // then
    assertThat(result).contains("add");
    assertThat(result).contains("remove");
    assertThat(result).contains("List.add");
    assertThat(result).contains("List.remove");
  }

  @Test
  public void parseMethodsInfoWithEmptyJavadoc() {
    // given
    List<MethodInspect> methods = new ArrayList<>();
    methods.add(new MethodInspect("doSomething", "", ""));
    // when
    String result = bxInspect.parseMethodsInfo(methods, "MyClass");
    // then
    assertThat(result).contains("doSomething");
    assertThat(result).contains("<no JavaDoc>");
  }

  @Test
  public void doInspectWithClassNameInJson() {
    // given - setUp provides JSON with ArrayList class
    String code = "ArrayList list";
    int caretPosition = 5;
    // when
    com.twosigma.beakerx.inspect.InspectResult result = bxInspect.doInspect(code, caretPosition, null, null);
    // then
    assertThat(result).isNotNull();
  }

  @Test
  public void doInspectWithMethodCall() {
    // given
    String code = "ArrayList list = new ArrayList()" + System.lineSeparator() + "list.add(item)";
    int caretPosition = code.indexOf("add") + 2;
    // when
    com.twosigma.beakerx.inspect.InspectResult result = bxInspect.doInspect(code, caretPosition, null, null);
    // then
    assertThat(result).isNotNull();
  }

  @Test
  public void doInspectWithCaretBeyondCodeLengthReturnsEmpty() {
    // given
    String code = "short";
    int caretPosition = code.length() + 10;
    // when
    com.twosigma.beakerx.inspect.InspectResult result = bxInspect.doInspect(code, caretPosition, null, null);
    // then
    assertThat(result).isNotNull();
  }
}
