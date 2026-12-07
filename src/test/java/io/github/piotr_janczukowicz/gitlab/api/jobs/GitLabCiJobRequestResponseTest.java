package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiJobRequestResponseTest {

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabCiJobRequestResponse value = GitLabCiJobRequestResponseBuilder.builder(
                        JobsCatalogFixtures.ciJobRequestResponse())
                .token("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("token=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.token()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenJobScopedRunnerTokenIsACredential() {
        final GitLabCiJobRequestResponse value = GitLabCiJobRequestResponseBuilder.builder(
                        JobsCatalogFixtures.ciJobRequestResponse())
                .jobScopedRunnerToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("jobScopedRunnerToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.jobScopedRunnerToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretsIsACredential() {
        final GitLabCiJobRequestResponse value = GitLabCiJobRequestResponseBuilder.builder(
                        JobsCatalogFixtures.ciJobRequestResponse())
                .secrets("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("secrets=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.secrets()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
