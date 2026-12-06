package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApplicationSettingRunnerTest {

    @Test
    void toString_shouldMaskTheValue_whenRunnerTokenExpirationIntervalIsACredential() {
        final GitLabApplicationSettingRunner value = GitLabApplicationSettingRunnerBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingRunner())
                .runnerTokenExpirationInterval("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("runnerTokenExpirationInterval=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.runnerTokenExpirationInterval()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
