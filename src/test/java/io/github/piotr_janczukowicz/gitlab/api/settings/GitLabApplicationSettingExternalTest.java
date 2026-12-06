package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApplicationSettingExternalTest {

    @Test
    void toString_shouldMaskTheValue_whenExternalPipelineValidationServiceTokenIsACredential() {
        final GitLabApplicationSettingExternal value = GitLabApplicationSettingExternalBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingExternal())
                .externalPipelineValidationServiceToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("externalPipelineValidationServiceToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.externalPipelineValidationServiceToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenExternalAuthClientKeyIsACredential() {
        final GitLabApplicationSettingExternal value = GitLabApplicationSettingExternalBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingExternal())
                .externalAuthClientKey("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("externalAuthClientKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.externalAuthClientKey()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenExternalAuthClientKeyPassIsACredential() {
        final GitLabApplicationSettingExternal value = GitLabApplicationSettingExternalBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingExternal())
                .externalAuthClientKeyPass("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("externalAuthClientKeyPass=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.externalAuthClientKeyPass()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
