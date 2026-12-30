package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSettingsUpdateAllowTest {

    @Test
    void toString_shouldMaskTheValue_whenAllowDeployTokensAndKeysWithExternalAuthnIsACredential() {
        final GitLabSettingsUpdateAllow value = GitLabSettingsUpdateAllowBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateAllow())
                .allowDeployTokensAndKeysWithExternalAuthn("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("allowDeployTokensAndKeysWithExternalAuthn=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.allowDeployTokensAndKeysWithExternalAuthn()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
