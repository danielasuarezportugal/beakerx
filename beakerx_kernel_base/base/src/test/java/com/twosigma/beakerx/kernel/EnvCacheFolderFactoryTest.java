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
import org.junit.Before;

import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class EnvCacheFolderFactoryTest {

  @Test
  public void shouldReturnCachePathWhenCondaPrefixSet() {
    // given
    String expectedPrefix = "/opt/conda";
    EnvCacheFolderFactory.EnvPrefix mockPrefix = () -> expectedPrefix;
    EnvCacheFolderFactory factory = new EnvCacheFolderFactory(
            Arrays.asList(mockPrefix)
    );
    // when
    Path cache = factory.getCache();
    // then
    assertThat(cache.toString()).startsWith(expectedPrefix);
    assertThat(cache.toString()).contains("share");
    assertThat(cache.toString()).contains("beakerx");
  }

  @Test
  public void shouldFallbackToTmpDirWhenNoPrefixSet() {
    // given
    EnvCacheFolderFactory.EnvPrefix emptyPrefix = () -> null;
    EnvCacheFolderFactory factory = new EnvCacheFolderFactory(
            Arrays.asList(emptyPrefix)
    );
    // when
    Path cache = factory.getCache();
    // then
    String tmpDir = System.getProperty("java.io.tmpdir");
    assertThat(cache.toString()).startsWith(tmpDir);
  }

  @Test
  public void shouldFallbackToTmpDirWhenPrefixIsEmpty() {
    // given
    EnvCacheFolderFactory.EnvPrefix emptyPrefix = () -> "";
    EnvCacheFolderFactory factory = new EnvCacheFolderFactory(
            Arrays.asList(emptyPrefix)
    );
    // when
    Path cache = factory.getCache();
    // then
    String tmpDir = System.getProperty("java.io.tmpdir");
    assertThat(cache.toString()).startsWith(tmpDir);
  }

  @Test
  public void shouldUseFirstAvailablePrefix() {
    // given
    String firstPrefix = "/opt/first";
    String secondPrefix = "/opt/second";
    EnvCacheFolderFactory factory = new EnvCacheFolderFactory(
            Arrays.asList(
                    (EnvCacheFolderFactory.EnvPrefix) () -> firstPrefix,
                    (EnvCacheFolderFactory.EnvPrefix) () -> secondPrefix
            )
    );
    // when
    Path cache = factory.getCache();
    // then
    assertThat(cache.toString()).startsWith(firstPrefix);
    assertThat(cache.toString()).doesNotContain("second");
  }

  @Test
  public void shouldSkipNullPrefixAndUseSecond() {
    // given
    String secondPrefix = "/opt/second";
    EnvCacheFolderFactory factory = new EnvCacheFolderFactory(
            Arrays.asList(
                    (EnvCacheFolderFactory.EnvPrefix) () -> null,
                    (EnvCacheFolderFactory.EnvPrefix) () -> secondPrefix
            )
    );
    // when
    Path cache = factory.getCache();
    // then
    assertThat(cache.toString()).startsWith(secondPrefix);
  }

  @Test
  public void shouldCachePath() {
    // given
    String prefix = "/tmp/test-beakerx-cache";
    EnvCacheFolderFactory factory = new EnvCacheFolderFactory(
            Arrays.asList((EnvCacheFolderFactory.EnvPrefix) () -> prefix)
    );
    // when
    Path firstCall = factory.getCache();
    Path secondCall = factory.getCache();
    // then
    assertThat(firstCall).isSameAs(secondCall);
  }

  @Test
  public void condaPrefixShouldReturnSystemEnv() {
    // given
    EnvCacheFolderFactory.CondaPrefix condaPrefix = new EnvCacheFolderFactory.CondaPrefix();
    // when
    String result = condaPrefix.get();
    // then - result could be null or a string depending on environment
    // just verify no exception is thrown and the method works
    if (System.getenv("CONDA_PREFIX") != null) {
      assertThat(result).isNotNull();
    }
  }

  @Test
  public void virtualEnvPrefixShouldReturnSystemEnv() {
    // given
    EnvCacheFolderFactory.VirtualEnvPrefix virtualEnvPrefix = new EnvCacheFolderFactory.VirtualEnvPrefix();
    // when
    String result = virtualEnvPrefix.get();
    // then - result could be null or a string depending on environment
    if (System.getenv("VIRTUAL_ENV") != null) {
      assertThat(result).isNotNull();
    }
  }
}
