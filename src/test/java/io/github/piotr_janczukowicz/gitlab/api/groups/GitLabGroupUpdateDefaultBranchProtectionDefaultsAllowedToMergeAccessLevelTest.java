package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMergeAccessLevelTest
        extends AbstractClosedEnumTest<
                GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel, Integer> {

    GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMergeAccessLevelTest() {
        super(
                GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel.class,
                GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel::of,
                GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel::value,
                -12_345);
    }
}
