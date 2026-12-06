package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApplicationSettingAllowTest {

    @Test
    void toString_shouldMaskTheValue_whenAllowApplicationDefaultCredentialsForOfflineTransferIsACredential() {
        final GitLabApplicationSettingAllow value = GitLabApplicationSettingAllowBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingAllow())
                .allowApplicationDefaultCredentialsForOfflineTransfer("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("allowApplicationDefaultCredentialsForOfflineTransfer=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.allowApplicationDefaultCredentialsForOfflineTransfer())
                    .isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenAllowRunnerRegistrationTokenIsACredential() {
        final GitLabApplicationSettingAllow value = GitLabApplicationSettingAllowBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingAllow())
                .allowRunnerRegistrationToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("allowRunnerRegistrationToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.allowRunnerRegistrationToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenAllowDeployTokensAndKeysWithExternalAuthnIsACredential() {
        final GitLabApplicationSettingAllow value = GitLabApplicationSettingAllowBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingAllow())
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
