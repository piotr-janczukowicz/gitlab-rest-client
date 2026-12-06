package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSettingsUpdateGroupTest {

    @Test
    void toString_shouldMaskTheValue_whenGroupSecretsLimitIsACredential() {
        final GitLabSettingsUpdateGroup value = GitLabSettingsUpdateGroupBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateGroup())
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
