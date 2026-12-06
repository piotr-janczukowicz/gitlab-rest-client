package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApplicationSettingOtherFurtherTest {

    @Test
    void toString_shouldMaskTheValue_whenGranularTokensEnforcedAfterIsACredential() {
        final GitLabApplicationSettingOtherFurther value = GitLabApplicationSettingOtherFurtherBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherFurther())
                .granularTokensEnforcedAfter("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("granularTokensEnforcedAfter=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.granularTokensEnforcedAfter()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretDetectionTokenRevocationTokenIsACredential() {
        final GitLabApplicationSettingOtherFurther value = GitLabApplicationSettingOtherFurtherBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherFurther())
                .secretDetectionTokenRevocationToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("secretDetectionTokenRevocationToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.secretDetectionTokenRevocationToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretDetectionServiceAuthTokenIsACredential() {
        final GitLabApplicationSettingOtherFurther value = GitLabApplicationSettingOtherFurtherBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherFurther())
                .secretDetectionServiceAuthToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("secretDetectionServiceAuthToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.secretDetectionServiceAuthToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretPushProtectionAvailableIsACredential() {
        final GitLabApplicationSettingOtherFurther value = GitLabApplicationSettingOtherFurtherBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherFurther())
                .secretPushProtectionAvailable("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("secretPushProtectionAvailable=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.secretPushProtectionAvailable()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenCubeApiKeyIsACredential() {
        final GitLabApplicationSettingOtherFurther value = GitLabApplicationSettingOtherFurtherBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherFurther())
                .cubeApiKey("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("cubeApiKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.cubeApiKey()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenServiceAccessTokensExpirationEnforcedIsACredential() {
        final GitLabApplicationSettingOtherFurther value = GitLabApplicationSettingOtherFurtherBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingOtherFurther())
                .serviceAccessTokensExpirationEnforced("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("serviceAccessTokensExpirationEnforced=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.serviceAccessTokensExpirationEnforced()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
