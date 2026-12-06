package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSettingsUpdateProjectTest {

    @Test
    void toString_shouldMaskTheValue_whenProjectSecretsLimitIsACredential() {
        final GitLabSettingsUpdateProject value = GitLabSettingsUpdateProjectBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateProject())
                .projectSecretsLimit("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("projectSecretsLimit=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.projectSecretsLimit()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
