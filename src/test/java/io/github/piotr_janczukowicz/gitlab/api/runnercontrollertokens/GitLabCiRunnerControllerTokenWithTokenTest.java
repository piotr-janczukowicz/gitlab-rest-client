package io.github.piotr_janczukowicz.gitlab.api.runnercontrollertokens;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiRunnerControllerTokenWithTokenTest {

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabCiRunnerControllerTokenWithToken value = GitLabCiRunnerControllerTokenWithTokenBuilder.builder(
                        RunnerControllerTokensCatalogFixtures.ciRunnerControllerTokenWithToken())
                .token("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("token=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.token()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
