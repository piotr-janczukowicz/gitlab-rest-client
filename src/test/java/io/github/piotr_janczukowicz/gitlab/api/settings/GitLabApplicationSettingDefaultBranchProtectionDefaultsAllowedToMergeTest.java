package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToMergeTest {

    @Test
    void constructor_shouldRefuseNull_whenAccessLevelIsNull() {
        final GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToMergeBuilder builder =
                GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToMergeBuilder.builder(
                                SettingsCatalogFixtures
                                        .applicationSettingDefaultBranchProtectionDefaultsAllowedToMerge())
                        .accessLevel(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("accessLevel");
    }
}
