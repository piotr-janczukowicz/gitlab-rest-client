package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApplicationSettingOtherTest {

    @Test
    void toString_shouldMaskTheValue_whenAkismetApiKeyIsACredential() {
        final GitLabApplicationSettingOther value = GitLabApplicationSettingOtherBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOther())
                .akismetApiKey("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("akismetApiKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.akismetApiKey()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenStaticObjectsExternalStorageAuthTokenIsACredential() {
        final GitLabApplicationSettingOther value = GitLabApplicationSettingOtherBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOther())
                .staticObjectsExternalStorageAuthToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("staticObjectsExternalStorageAuthToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.staticObjectsExternalStorageAuthToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenOauthAccessTokenExpiresInIsACredential() {
        final GitLabApplicationSettingOther value = GitLabApplicationSettingOtherBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOther())
                .oauthAccessTokenExpiresIn("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("oauthAccessTokenExpiresIn=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.oauthAccessTokenExpiresIn()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenDisableFeedTokenIsACredential() {
        final GitLabApplicationSettingOther value = GitLabApplicationSettingOtherBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOther())
                .disableFeedToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("disableFeedToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.disableFeedToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenDisablePasswordAuthenticationForUsersWithSsoIdentitiesIsACredential() {
        final GitLabApplicationSettingOther value = GitLabApplicationSettingOtherBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOther())
                .disablePasswordAuthenticationForUsersWithSsoIdentities("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("disablePasswordAuthenticationForUsersWithSsoIdentities=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.disablePasswordAuthenticationForUsersWithSsoIdentities())
                    .isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenDisablePersonalAccessTokensIsACredential() {
        final GitLabApplicationSettingOther value = GitLabApplicationSettingOtherBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOther())
                .disablePersonalAccessTokens("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("disablePersonalAccessTokens=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.disablePersonalAccessTokens()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenEnforceGranularTokensIsACredential() {
        final GitLabApplicationSettingOther value = GitLabApplicationSettingOtherBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOther())
                .enforceGranularTokens("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("enforceGranularTokens=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.enforceGranularTokens()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenRequirePersonalAccessTokenExpiryIsACredential() {
        final GitLabApplicationSettingOther value = GitLabApplicationSettingOtherBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOther())
                .requirePersonalAccessTokenExpiry("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("requirePersonalAccessTokenExpiry=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.requirePersonalAccessTokenExpiry()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenInactiveResourceAccessTokensDeleteAfterDaysIsACredential() {
        final GitLabApplicationSettingOther value = GitLabApplicationSettingOtherBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOther())
                .inactiveResourceAccessTokensDeleteAfterDays("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("inactiveResourceAccessTokensDeleteAfterDays=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.inactiveResourceAccessTokensDeleteAfterDays())
                    .isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenMinimumPasswordLengthIsACredential() {
        final GitLabApplicationSettingOther value = GitLabApplicationSettingOtherBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOther())
                .minimumPasswordLength("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("minimumPasswordLength=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.minimumPasswordLength()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
