package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApplicationSettingBranchProtectionPushAccessLevelTest
        extends AbstractOpenEnumTest<GitLabApplicationSettingBranchProtectionPushAccessLevel, Integer> {

    GitLabApplicationSettingBranchProtectionPushAccessLevelTest() {
        super(
                GitLabApplicationSettingBranchProtectionPushAccessLevel.class,
                GitLabApplicationSettingBranchProtectionPushAccessLevel::of,
                GitLabApplicationSettingBranchProtectionPushAccessLevel::value,
                -12_345,
                GitLabApplicationSettingBranchProtectionPushAccessLevel.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown =
                catchThrowable(GitLabApplicationSettingBranchProtectionPushAccessLevel.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalStateException.class).hasMessage("UNRECOGNIZED has no value");
    }
}
