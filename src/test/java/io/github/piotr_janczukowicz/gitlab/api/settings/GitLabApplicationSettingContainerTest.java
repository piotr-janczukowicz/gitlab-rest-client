package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApplicationSettingContainerTest {

    @Test
    void toString_shouldMaskTheValue_whenContainerRegistryTokenExpireDelayIsACredential() {
        final GitLabApplicationSettingContainer value = GitLabApplicationSettingContainerBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingContainer())
                .containerRegistryTokenExpireDelay("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("containerRegistryTokenExpireDelay=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.containerRegistryTokenExpireDelay()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
