package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabSettingsUpdateBranchProtectionPushAccessLevelTest
        extends AbstractClosedEnumTest<GitLabSettingsUpdateBranchProtectionPushAccessLevel, Integer> {

    GitLabSettingsUpdateBranchProtectionPushAccessLevelTest() {
        super(
                GitLabSettingsUpdateBranchProtectionPushAccessLevel.class,
                GitLabSettingsUpdateBranchProtectionPushAccessLevel::of,
                GitLabSettingsUpdateBranchProtectionPushAccessLevel::value,
                -12_345);
    }
}
