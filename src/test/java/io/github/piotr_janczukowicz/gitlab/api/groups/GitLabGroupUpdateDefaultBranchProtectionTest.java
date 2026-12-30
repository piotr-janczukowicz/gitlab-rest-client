package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupUpdateDefaultBranchProtectionTest
        extends AbstractClosedEnumTest<GitLabGroupUpdateDefaultBranchProtection, Integer> {

    GitLabGroupUpdateDefaultBranchProtectionTest() {
        super(
                GitLabGroupUpdateDefaultBranchProtection.class,
                GitLabGroupUpdateDefaultBranchProtection::of,
                GitLabGroupUpdateDefaultBranchProtection::value,
                -12_345);
    }
}
