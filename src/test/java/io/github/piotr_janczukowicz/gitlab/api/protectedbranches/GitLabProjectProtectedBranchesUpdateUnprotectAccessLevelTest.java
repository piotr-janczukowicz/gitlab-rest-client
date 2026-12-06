package io.github.piotr_janczukowicz.gitlab.api.protectedbranches;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabProjectProtectedBranchesUpdateUnprotectAccessLevelTest
        extends AbstractClosedEnumTest<GitLabProjectProtectedBranchesUpdateUnprotectAccessLevel, Integer> {

    GitLabProjectProtectedBranchesUpdateUnprotectAccessLevelTest() {
        super(
                GitLabProjectProtectedBranchesUpdateUnprotectAccessLevel.class,
                GitLabProjectProtectedBranchesUpdateUnprotectAccessLevel::of,
                GitLabProjectProtectedBranchesUpdateUnprotectAccessLevel::value,
                -12_345);
    }
}
