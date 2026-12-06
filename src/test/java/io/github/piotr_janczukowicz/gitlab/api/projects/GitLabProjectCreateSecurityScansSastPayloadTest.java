package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCreateSecurityScansSastPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenFilePathIsNull() {
        final GitLabProjectCreateSecurityScansSastPayloadBuilder builder =
                GitLabProjectCreateSecurityScansSastPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateSecurityScansSastPayload())
                        .filePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filePath");
    }

    @Test
    void constructor_shouldRefuseNull_whenContentIsNull() {
        final GitLabProjectCreateSecurityScansSastPayloadBuilder builder =
                GitLabProjectCreateSecurityScansSastPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateSecurityScansSastPayload())
                        .content(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("content");
    }
}
