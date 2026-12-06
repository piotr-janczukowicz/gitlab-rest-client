package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabSettingsUpdateBranchProtectionMergeAccessLevelTest
        extends AbstractClosedEnumTest<GitLabSettingsUpdateBranchProtectionMergeAccessLevel, Integer> {

    GitLabSettingsUpdateBranchProtectionMergeAccessLevelTest() {
        super(
                GitLabSettingsUpdateBranchProtectionMergeAccessLevel.class,
                GitLabSettingsUpdateBranchProtectionMergeAccessLevel::of,
                GitLabSettingsUpdateBranchProtectionMergeAccessLevel::value,
                -12_345);
    }
}
