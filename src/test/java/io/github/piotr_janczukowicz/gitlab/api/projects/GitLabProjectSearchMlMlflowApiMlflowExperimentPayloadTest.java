package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSearchMlMlflowApiMlflowExperimentPayloadTest {

    @Test
    void toString_shouldMaskTheValue_whenPageTokenIsACredential() {
        final GitLabProjectSearchMlMlflowApiMlflowExperimentPayload value =
                GitLabProjectSearchMlMlflowApiMlflowExperimentPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectSearchMlMlflowApiMlflowExperimentPayload())
                        .pageToken("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("pageToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.pageToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
