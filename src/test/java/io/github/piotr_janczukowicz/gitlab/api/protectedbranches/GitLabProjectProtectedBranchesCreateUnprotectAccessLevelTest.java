package io.github.piotr_janczukowicz.gitlab.api.protectedbranches;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabProjectProtectedBranchesCreateUnprotectAccessLevelTest
        extends AbstractClosedEnumTest<GitLabProjectProtectedBranchesCreateUnprotectAccessLevel, Integer> {

    GitLabProjectProtectedBranchesCreateUnprotectAccessLevelTest() {
        super(
                GitLabProjectProtectedBranchesCreateUnprotectAccessLevel.class,
                GitLabProjectProtectedBranchesCreateUnprotectAccessLevel::of,
                GitLabProjectProtectedBranchesCreateUnprotectAccessLevel::value,
                -12_345);
    }
}
