package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToPushTest {

    @Test
    void constructor_shouldRefuseNull_whenAccessLevelIsNull() {
        final GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToPushBuilder builder =
                GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToPushBuilder.builder(
                                SettingsCatalogFixtures
                                        .applicationSettingDefaultBranchProtectionDefaultsAllowedToPush())
                        .accessLevel(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("accessLevel");
    }
}
