package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMlMlflowSearchExperimentsTest {

    @Test
    void toString_shouldMaskTheValue_whenNextPageTokenIsACredential() {
        final GitLabMlMlflowSearchExperiments value = GitLabMlMlflowSearchExperimentsBuilder.builder(
                        ProjectsCatalogFixtures.mlMlflowSearchExperiments())
                .nextPageToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("nextPageToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.nextPageToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
