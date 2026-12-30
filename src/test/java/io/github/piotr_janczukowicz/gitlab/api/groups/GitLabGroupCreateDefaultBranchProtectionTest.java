package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupCreateDefaultBranchProtectionTest
        extends AbstractClosedEnumTest<GitLabGroupCreateDefaultBranchProtection, Integer> {

    GitLabGroupCreateDefaultBranchProtectionTest() {
        super(
                GitLabGroupCreateDefaultBranchProtection.class,
                GitLabGroupCreateDefaultBranchProtection::of,
                GitLabGroupCreateDefaultBranchProtection::value,
                -12_345);
    }
}
