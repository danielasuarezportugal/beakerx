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
package com.twosigma.beakerx.inspect;

import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CodeParsingToolTest {

  @Test
  public void getCaretPositionInSingleLine() {
    // given
    String code = "System.out.println()";
    int caretPosition = 11;
    // when
    int result = CodeParsingTool.getCaretPositionInLine(code, caretPosition);
    // then
    assertThat(result).isEqualTo(11);
  }

  @Test
  public void getLineWithCursorSingleLine() {
    // given
    String code = "String x = new ArrayList()";
    int caretPosition = 5;
    // when
    String result = CodeParsingTool.getLineWithCursor(code, caretPosition);
    // then
    assertThat(result).isEqualTo("String x = new ArrayList()");
  }

  @Test
  public void getLineWithCursorMultiLine() {
    // given
    String code = "int a = 1;" + System.lineSeparator() + "String b = \"hello\";" + System.lineSeparator() + "double c = 2.0;";
    int caretPosition = code.indexOf("String");
    // when
    String result = CodeParsingTool.getLineWithCursor(code, caretPosition + 3);
    // then
    assertThat(result).isEqualTo("String b = \"hello\";");
  }

  @Test
  public void getSelectedMethodNameWithDot() {
    // given
    String code = "list.add(item)";
    int caretPosition = 6;
    // when
    String result = CodeParsingTool.getSelectedMethodName(code, caretPosition);
    // then
    assertThat(result).isEqualTo("add");
  }

  @Test
  public void getSelectedMethodNameWithoutDotReturnsNull() {
    // given
    String code = "ArrayList list";
    int caretPosition = 5;
    // when
    String result = CodeParsingTool.getSelectedMethodName(code, caretPosition);
    // then
    assertThat(result).isNull();
  }

  @Test
  public void getSelectedMethodNameChainedCalls() {
    // given
    String code = "list.stream().filter(x)";
    int caretPosition = 16;
    // when
    String result = CodeParsingTool.getSelectedMethodName(code, caretPosition);
    // then
    assertThat(result).isEqualTo("filter");
  }

  @Test
  public void getClassNameWithNewKeyword() {
    // given
    String code = "ArrayList list = new ArrayList()";
    String methodName = null;
    int caretPosition = 5;
    // when
    String result = CodeParsingTool.getClassName(code, caretPosition, methodName);
    // then
    assertThat(result).isEqualTo("ArrayList");
  }

  @Test
  public void getClassOfInspectObjectWithNewInstance() {
    // given
    String code = "MyObj obj = new HashMap()";
    String inspectObject = "obj";
    // when
    String result = CodeParsingTool.getClassOfInspectObject(code, inspectObject);
    // then
    assertThat(result).isEqualTo("HashMap");
  }

  @Test
  public void getClassOfInspectObjectWithoutNew() {
    // given
    String code = "String name = getValue()";
    String inspectObject = "name";
    // when
    String result = CodeParsingTool.getClassOfInspectObject(code, inspectObject);
    // then
    assertThat(result).isEqualTo("name");
  }

  @Test
  public void getInspectObjectForMethod() {
    // given
    String code = "list.add(item)";
    String methodName = "add";
    int caretPosition = 6;
    // when
    String result = CodeParsingTool.getInspectObject(code, caretPosition, methodName);
    // then
    assertThat(result).isEqualTo("list");
  }

  @Test
  public void getInspectObjectForClassWhenMethodIsNull() {
    // given
    String code = "ArrayList list";
    int caretPosition = 5;
    // when
    String result = CodeParsingTool.getInspectObject(code, caretPosition, null);
    // then
    assertThat(result).isNotEmpty();
  }
}
