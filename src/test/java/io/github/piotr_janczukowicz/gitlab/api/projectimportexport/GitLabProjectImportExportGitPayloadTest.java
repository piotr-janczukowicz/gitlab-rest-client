package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectImportExportGitPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenImportUrlIsNull() {
        final GitLabProjectImportExportGitPayloadBuilder builder = GitLabProjectImportExportGitPayloadBuilder.builder(
                        ProjectImportExportCatalogFixtures.projectImportExportGitPayload())
                .importUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("importUrl");
    }

    @Test
    void toString_shouldMaskTheValue_whenImportUrlPasswordIsACredential() {
        final GitLabProjectImportExportGitPayload value = GitLabProjectImportExportGitPayloadBuilder.builder(
                        ProjectImportExportCatalogFixtures.projectImportExportGitPayload())
                .importUrlPassword("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("importUrlPassword=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.importUrlPassword()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
