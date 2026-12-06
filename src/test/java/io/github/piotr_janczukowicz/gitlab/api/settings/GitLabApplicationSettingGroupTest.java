package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApplicationSettingGroupTest {

    @Test
    void toString_shouldMaskTheValue_whenGroupRunnerTokenExpirationIntervalIsACredential() {
        final GitLabApplicationSettingGroup value = GitLabApplicationSettingGroupBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingGroup())
                .groupRunnerTokenExpirationInterval("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("groupRunnerTokenExpirationInterval=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.groupRunnerTokenExpirationInterval()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenGroupSecretsLimitIsACredential() {
        final GitLabApplicationSettingGroup value = GitLabApplicationSettingGroupBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingGroup())
                .groupSecretsLimit("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("groupSecretsLimit=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.groupSecretsLimit()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
