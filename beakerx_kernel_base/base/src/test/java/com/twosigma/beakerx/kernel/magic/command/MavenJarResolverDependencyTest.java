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

import com.twosigma.beakerx.kernel.magic.command.MavenJarResolver.AddMvnCommandResult;
import com.twosigma.beakerx.kernel.magic.command.MavenJarResolver.Dependency;
import com.twosigma.beakerx.kernel.magic.command.MavenJarResolver.ResolverParams;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

public class MavenJarResolverDependencyTest {

  @Test
  public void createDependencyWithThreeArgs() {
    // given
    List<String> args = Arrays.asList("com.google.guava", "guava", "23.0");
    // when
    Dependency dep = Dependency.create(args);
    // then
    assertThat(dep.getGroupId()).isEqualTo("com.google.guava");
    assertThat(dep.getArtifactId()).isEqualTo("guava");
    assertThat(dep.getVersion()).isEqualTo("23.0");
    assertThat(dep.getType()).isEqualTo("jar");
    assertThat(dep.getClassifier()).isEqualTo(Optional.empty());
  }

  @Test
  public void createDependencyWithFourArgs() {
    // given
    List<String> args = Arrays.asList("org.apache.spark", "spark-core_2.11", "2.3.1", "pom");
    // when
    Dependency dep = Dependency.create(args);
    // then
    assertThat(dep.getGroupId()).isEqualTo("org.apache.spark");
    assertThat(dep.getArtifactId()).isEqualTo("spark-core_2.11");
    assertThat(dep.getVersion()).isEqualTo("2.3.1");
    assertThat(dep.getType()).isEqualTo("pom");
    assertThat(dep.getClassifier()).isEqualTo(Optional.empty());
  }

  @Test
  public void createDependencyWithFiveArgs() {
    // given
    List<String> args = Arrays.asList("net.sf.jung", "jung-api", "2.1.1", "jar", "sources");
    // when
    Dependency dep = Dependency.create(args);
    // then
    assertThat(dep.getGroupId()).isEqualTo("net.sf.jung");
    assertThat(dep.getArtifactId()).isEqualTo("jung-api");
    assertThat(dep.getVersion()).isEqualTo("2.1.1");
    assertThat(dep.getType()).isEqualTo("jar");
    assertThat(dep.getClassifier()).isEqualTo(Optional.of("sources"));
  }

  @Test
  public void dependencyDefaultTypeIsJar() {
    // given
    List<String> args = Arrays.asList("g", "a", "v");
    // when
    Dependency dep = Dependency.create(args);
    // then
    assertThat(dep.getType()).isEqualTo(Dependency.DEFAULT_TYPE);
    assertThat(dep.getType()).isEqualTo("jar");
  }

  @Test
  public void dependencyToStringContainsAllParts() {
    // given
    List<String> args = Arrays.asList("com.google.guava", "guava", "23.0");
    Dependency dep = Dependency.create(args);
    // when
    String result = dep.toString();
    // then
    assertThat(result).contains("com.google.guava");
    assertThat(result).contains("guava");
    assertThat(result).contains("23.0");
    assertThat(result).contains("jar");
  }

  @Test
  public void dependencyToStringWithCustomType() {
    // given
    List<String> args = Arrays.asList("org.apache", "commons", "1.0", "war");
    Dependency dep = Dependency.create(args);
    // when
    String result = dep.toString();
    // then
    assertThat(result).contains("war");
    assertThat(result).doesNotContain("jar");
  }

  @Test
  public void addMvnCommandResultSuccess() {
    // given
    List<String> paths = Arrays.asList("/path/to/jar1.jar", "/path/to/jar2.jar");
    // when
    AddMvnCommandResult result = AddMvnCommandResult.success(paths);
    // then
    assertThat(result.isJarRetrieved()).isTrue();
    assertThat(result.getErrorMessage()).isEmpty();
    assertThat(result.getAddedJarPaths()).hasSize(2);
    assertThat(result.getAddedJarPaths()).containsExactly("/path/to/jar1.jar", "/path/to/jar2.jar");
  }

  @Test
  public void addMvnCommandResultError() {
    // given
    String errorMsg = "Could not resolve dependency";
    // when
    AddMvnCommandResult result = AddMvnCommandResult.error(errorMsg);
    // then
    assertThat(result.isJarRetrieved()).isFalse();
    assertThat(result.getErrorMessage()).isEqualTo("Could not resolve dependency");
    assertThat(result.getAddedJarPaths()).isEmpty();
  }

  @Test
  public void addMvnCommandResultSuccessWithEmptyPaths() {
    // when
    AddMvnCommandResult result = AddMvnCommandResult.success(Collections.emptyList());
    // then
    assertThat(result.isJarRetrieved()).isTrue();
    assertThat(result.getAddedJarPaths()).isEmpty();
  }

  @Test
  public void resolverParamsWithTwoArgs() {
    // given
    String pathToCache = "/tmp/cache";
    String pathToNotebookJars = "/tmp/jars";
    // when
    ResolverParams params = new ResolverParams(pathToCache, pathToNotebookJars);
    // then
    assertThat(params.getPathToCache()).isEqualTo("/tmp/cache");
    assertThat(params.getPathToNotebookJars()).isEqualTo("/tmp/jars");
    assertThat(params.getOffline()).isFalse();
    assertThat(params.getRepos()).isEmpty();
  }

  @Test
  public void resolverParamsWithOfflineMode() {
    // when
    ResolverParams params = new ResolverParams("/tmp/cache", "/tmp/jars", true);
    // then
    assertThat(params.getOffline()).isTrue();
  }

  @Test
  public void resolverParamsSetRepos() {
    // given
    ResolverParams params = new ResolverParams("/tmp/cache", "/tmp/jars");
    Map<String, String> repos = Collections.singletonMap("central", "https://repo1.maven.org/maven2");
    // when
    params.setRepos(repos);
    // then
    assertThat(params.getRepos()).hasSize(1);
    assertThat(params.getRepos()).containsEntry("central", "https://repo1.maven.org/maven2");
  }

  @Test(expected = NullPointerException.class)
  public void resolverParamsNullCacheThrows() {
    new ResolverParams(null, "/tmp/jars");
  }

  @Test(expected = NullPointerException.class)
  public void resolverParamsNullNotebookJarsThrows() {
    new ResolverParams("/tmp/cache", null);
  }
}
