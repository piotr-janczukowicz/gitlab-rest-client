package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMergeAccessLevelTest
        extends AbstractClosedEnumTest<
                GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel, Integer> {

    GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMergeAccessLevelTest() {
        super(
                GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel.class,
                GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel::of,
                GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel::value,
                -12_345);
    }
}
