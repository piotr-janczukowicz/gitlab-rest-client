package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedbranches;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupLevelProtectedBranchesCreateUnprotectAccessLevelTest
        extends AbstractClosedEnumTest<GitLabGroupLevelProtectedBranchesCreateUnprotectAccessLevel, Integer> {

    GitLabGroupLevelProtectedBranchesCreateUnprotectAccessLevelTest() {
        super(
                GitLabGroupLevelProtectedBranchesCreateUnprotectAccessLevel.class,
                GitLabGroupLevelProtectedBranchesCreateUnprotectAccessLevel::of,
                GitLabGroupLevelProtectedBranchesCreateUnprotectAccessLevel::value,
                -12_345);
    }
}
