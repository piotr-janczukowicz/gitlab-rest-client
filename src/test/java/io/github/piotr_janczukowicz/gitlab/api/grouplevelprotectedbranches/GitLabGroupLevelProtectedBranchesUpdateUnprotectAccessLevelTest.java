package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedbranches;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupLevelProtectedBranchesUpdateUnprotectAccessLevelTest
        extends AbstractClosedEnumTest<GitLabGroupLevelProtectedBranchesUpdateUnprotectAccessLevel, Integer> {

    GitLabGroupLevelProtectedBranchesUpdateUnprotectAccessLevelTest() {
        super(
                GitLabGroupLevelProtectedBranchesUpdateUnprotectAccessLevel.class,
                GitLabGroupLevelProtectedBranchesUpdateUnprotectAccessLevel::of,
                GitLabGroupLevelProtectedBranchesUpdateUnprotectAccessLevel::value,
                -12_345);
    }
}
