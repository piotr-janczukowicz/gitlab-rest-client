package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectImportExportRestoreGithubSyncPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPersonalAccessTokenIsNull() {
        final GitLabProjectImportExportRestoreGithubSyncPayloadBuilder builder =
                GitLabProjectImportExportRestoreGithubSyncPayloadBuilder.builder(
                                ProjectImportExportCatalogFixtures.projectImportExportRestoreGithubSyncPayload())
                        .personalAccessToken(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("personalAccessToken");
    }

    @Test
    void constructor_shouldRefuse_whenPersonalAccessTokenIsTooShort() {
        final GitLabProjectImportExportRestoreGithubSyncPayloadBuilder builder =
                GitLabProjectImportExportRestoreGithubSyncPayloadBuilder.builder(
                                ProjectImportExportCatalogFixtures.projectImportExportRestoreGithubSyncPayload())
                        .personalAccessToken("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPersonalAccessTokenHasTheMinimumLength() {
        final GitLabProjectImportExportRestoreGithubSyncPayloadBuilder builder =
                GitLabProjectImportExportRestoreGithubSyncPayloadBuilder.builder(
                                ProjectImportExportCatalogFixtures.projectImportExportRestoreGithubSyncPayload())
                        .personalAccessToken("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toString_shouldMaskTheValue_whenPersonalAccessTokenIsACredential() {
        final GitLabProjectImportExportRestoreGithubSyncPayload value =
                GitLabProjectImportExportRestoreGithubSyncPayloadBuilder.builder(
                                ProjectImportExportCatalogFixtures.projectImportExportRestoreGithubSyncPayload())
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
