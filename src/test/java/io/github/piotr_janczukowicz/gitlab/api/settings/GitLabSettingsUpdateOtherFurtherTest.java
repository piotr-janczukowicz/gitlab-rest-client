package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSettingsUpdateOtherFurtherTest {

    @Test
    void toString_shouldMaskTheValue_whenStaticObjectsExternalStorageAuthTokenIsACredential() {
        final GitLabSettingsUpdateOtherFurther value = GitLabSettingsUpdateOtherFurtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherFurther())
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
    void toString_shouldMaskTheValue_whenSecretPushProtectionAvailableIsACredential() {
        final GitLabSettingsUpdateOtherFurther value = GitLabSettingsUpdateOtherFurtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherFurther())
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
    void toString_shouldMaskTheValue_whenSecretDetectionTokenRevocationTokenIsACredential() {
        final GitLabSettingsUpdateOtherFurther value = GitLabSettingsUpdateOtherFurtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherFurther())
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
        final GitLabSettingsUpdateOtherFurther value = GitLabSettingsUpdateOtherFurtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherFurther())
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
    void toString_shouldMaskTheValue_whenInstanceTokenPrefixIsACredential() {
        final GitLabSettingsUpdateOtherFurther value = GitLabSettingsUpdateOtherFurtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherFurther())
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
    void toString_shouldMaskTheValue_whenGranularTokensEnforcedAfterIsACredential() {
        final GitLabSettingsUpdateOtherFurther value = GitLabSettingsUpdateOtherFurtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherFurther())
                .granularTokensEnforcedAfter("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("granularTokensEnforcedAfter=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.granularTokensEnforcedAfter()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
