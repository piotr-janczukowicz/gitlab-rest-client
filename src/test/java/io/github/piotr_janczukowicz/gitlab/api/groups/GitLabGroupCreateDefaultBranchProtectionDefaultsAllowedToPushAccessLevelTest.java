package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushAccessLevelTest
        extends AbstractClosedEnumTest<
                GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushAccessLevel, Integer> {

    GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushAccessLevelTest() {
        super(
                GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushAccessLevel.class,
                GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushAccessLevel::of,
                GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushAccessLevel::value,
                -12_345);
    }
}
