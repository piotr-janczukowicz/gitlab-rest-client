package io.github.piotr_janczukowicz.gitlab.api.importrepositoryfromgithub;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabImportRepositoryFromGitHubCreateGistPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPersonalAccessTokenIsNull() {
        final GitLabImportRepositoryFromGitHubCreateGistPayloadBuilder builder =
                GitLabImportRepositoryFromGitHubCreateGistPayloadBuilder.builder(
                                ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreateGistPayload())
                        .personalAccessToken(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("personalAccessToken");
    }

    @Test
    void toString_shouldMaskTheValue_whenPersonalAccessTokenIsACredential() {
        final GitLabImportRepositoryFromGitHubCreateGistPayload value =
                GitLabImportRepositoryFromGitHubCreateGistPayloadBuilder.builder(
                                ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreateGistPayload())
                        .personalAccessToken("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("personalAccessToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.personalAccessToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
