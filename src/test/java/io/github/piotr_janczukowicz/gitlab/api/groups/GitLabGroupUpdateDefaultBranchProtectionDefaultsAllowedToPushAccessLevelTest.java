package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPushAccessLevelTest
        extends AbstractClosedEnumTest<
                GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPushAccessLevel, Integer> {

    GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPushAccessLevelTest() {
        super(
                GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPushAccessLevel.class,
                GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPushAccessLevel::of,
                GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPushAccessLevel::value,
                -12_345);
    }
}
