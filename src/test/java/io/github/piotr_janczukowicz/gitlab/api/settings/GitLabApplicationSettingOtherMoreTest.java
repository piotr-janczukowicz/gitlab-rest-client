package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApplicationSettingOtherMoreTest {

    @Test
    void toString_shouldMaskTheValue_whenPasswordAuthenticationEnabledForWebIsACredential() {
        final GitLabApplicationSettingOtherMore value = GitLabApplicationSettingOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherMore())
                .passwordAuthenticationEnabledForWeb("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("passwordAuthenticationEnabledForWeb=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.passwordAuthenticationEnabledForWeb()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenPasswordAuthenticationEnabledForGitIsACredential() {
        final GitLabApplicationSettingOtherMore value = GitLabApplicationSettingOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherMore())
                .passwordAuthenticationEnabledForGit("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("passwordAuthenticationEnabledForGit=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.passwordAuthenticationEnabledForGit()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenPasswordNumberRequiredIsACredential() {
        final GitLabApplicationSettingOtherMore value = GitLabApplicationSettingOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherMore())
                .passwordNumberRequired("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("passwordNumberRequired=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.passwordNumberRequired()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenPasswordSymbolRequiredIsACredential() {
        final GitLabApplicationSettingOtherMore value = GitLabApplicationSettingOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherMore())
                .passwordSymbolRequired("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("passwordSymbolRequired=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.passwordSymbolRequired()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenPasswordUppercaseRequiredIsACredential() {
        final GitLabApplicationSettingOtherMore value = GitLabApplicationSettingOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherMore())
                .passwordUppercaseRequired("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("passwordUppercaseRequired=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.passwordUppercaseRequired()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenPasswordLowercaseRequiredIsACredential() {
        final GitLabApplicationSettingOtherMore value = GitLabApplicationSettingOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherMore())
                .passwordLowercaseRequired("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("passwordLowercaseRequired=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.passwordLowercaseRequired()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenPersonalAccessTokenPrefixIsACredential() {
        final GitLabApplicationSettingOtherMore value = GitLabApplicationSettingOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherMore())
                .personalAccessTokenPrefix("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("personalAccessTokenPrefix=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.personalAccessTokenPrefix()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenInstanceTokenPrefixIsACredential() {
        final GitLabApplicationSettingOtherMore value = GitLabApplicationSettingOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherMore())
                .instanceTokenPrefix("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("instanceTokenPrefix=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.instanceTokenPrefix()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenRecaptchaPrivateKeyIsACredential() {
        final GitLabApplicationSettingOtherMore value = GitLabApplicationSettingOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherMore())
                .recaptchaPrivateKey("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("recaptchaPrivateKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.recaptchaPrivateKey()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenSlackAppSecretIsACredential() {
        final GitLabApplicationSettingOtherMore value = GitLabApplicationSettingOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherMore())
                .slackAppSecret("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("slackAppSecret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.slackAppSecret()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenSlackAppSigningSecretIsACredential() {
        final GitLabApplicationSettingOtherMore value = GitLabApplicationSettingOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherMore())
                .slackAppSigningSecret("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("slackAppSigningSecret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.slackAppSigningSecret()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenSlackAppVerificationTokenIsACredential() {
        final GitLabApplicationSettingOtherMore value = GitLabApplicationSettingOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherMore())
                .slackAppVerificationToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("slackAppVerificationToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.slackAppVerificationToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenSpamCheckApiKeyIsACredential() {
        final GitLabApplicationSettingOtherMore value = GitLabApplicationSettingOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherMore())
                .spamCheckApiKey("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("spamCheckApiKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.spamCheckApiKey()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenMailgunSigningKeyIsACredential() {
        final GitLabApplicationSettingOtherMore value = GitLabApplicationSettingOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherMore())
                .mailgunSigningKey("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("mailgunSigningKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.mailgunSigningKey()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenResourceAccessTokenNotifyInheritedIsACredential() {
        final GitLabApplicationSettingOtherMore value = GitLabApplicationSettingOtherMoreBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherMore())
                .resourceAccessTokenNotifyInherited("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("resourceAccessTokenNotifyInherited=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.resourceAccessTokenNotifyInherited()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
