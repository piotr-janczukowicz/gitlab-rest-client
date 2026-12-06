package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApplicationSettingLockTest {

    @Test
    void toString_shouldMaskTheValue_whenLockResourceAccessTokenNotifyInheritedIsACredential() {
        final GitLabApplicationSettingLock value = GitLabApplicationSettingLockBuilder.builder(
                        SettingsCatalogFixtures.applicationSettingLock())
                .lockResourceAccessTokenNotifyInherited("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("lockResourceAccessTokenNotifyInherited=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.lockResourceAccessTokenNotifyInherited()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
