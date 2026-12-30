package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSettingsUpdateOtherFurtherTest {

    @Test
    void constructor_shouldCopyPackageMetadataPurlTypes_whenSourceChanges() {
        final List<Integer> source = new ArrayList<>(List.of(1));
        final GitLabSettingsUpdateOtherFurther value = GitLabSettingsUpdateOtherFurtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherFurther())
                .packageMetadataPurlTypes(source)
                .build();

        source.clear();

        assertThat(value.packageMetadataPurlTypes()).isEqualTo(List.of(1));
    }

    @Test
    void constructor_shouldLeaveSignInRestrictionsNull_whenSignInRestrictionsIsNull() {
        final GitLabSettingsUpdateOtherFurther value = GitLabSettingsUpdateOtherFurtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherFurther())
                .signInRestrictions(null)
                .build();

        assertThat(value.signInRestrictions()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenSignInRestrictionsHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabSettingsUpdateOtherFurther value = GitLabSettingsUpdateOtherFurtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherFurther())
                .signInRestrictions(values)
                .build();

        assertThat(value.signInRestrictions()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopySignInRestrictions_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabSettingsUpdateOtherFurther value = GitLabSettingsUpdateOtherFurtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherFurther())
                .signInRestrictions(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.signInRestrictions()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldCopyAllowedIntegrations_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabSettingsUpdateOtherFurther value = GitLabSettingsUpdateOtherFurtherBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateOtherFurther())
                .allowedIntegrations(source)
                .build();

        source.clear();

        assertThat(value.allowedIntegrations()).isEqualTo(List.of("item-0"));
    }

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
