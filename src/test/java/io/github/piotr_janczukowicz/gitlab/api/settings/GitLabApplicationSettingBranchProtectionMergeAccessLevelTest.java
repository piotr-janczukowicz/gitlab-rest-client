package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApplicationSettingBranchProtectionMergeAccessLevelTest
        extends AbstractOpenEnumTest<GitLabApplicationSettingBranchProtectionMergeAccessLevel, Integer> {

    GitLabApplicationSettingBranchProtectionMergeAccessLevelTest() {
        super(
                GitLabApplicationSettingBranchProtectionMergeAccessLevel.class,
                GitLabApplicationSettingBranchProtectionMergeAccessLevel::of,
                GitLabApplicationSettingBranchProtectionMergeAccessLevel::value,
                -12_345,
                GitLabApplicationSettingBranchProtectionMergeAccessLevel.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown =
                catchThrowable(GitLabApplicationSettingBranchProtectionMergeAccessLevel.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalStateException.class).hasMessage("UNRECOGNIZED has no value");
    }
}
