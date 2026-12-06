package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApplicationSettingMaxTest {

    @Test
    void toString_shouldMaskTheValue_whenMaxPersonalAccessTokenLifetimeIsACredential() {
        final GitLabApplicationSettingMax value = GitLabApplicationSettingMaxBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingMax())
                .maxPersonalAccessTokenLifetime("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("maxPersonalAccessTokenLifetime=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.maxPersonalAccessTokenLifetime()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
