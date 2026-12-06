package io.github.piotr_janczukowicz.gitlab.api.branches;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectBranchesListSortTest extends AbstractClosedStringEnumTest<GitLabProjectBranchesListSort> {

    GitLabProjectBranchesListSortTest() {
        super(
                GitLabProjectBranchesListSort.class,
                GitLabProjectBranchesListSort::of,
                GitLabProjectBranchesListSort::value,
                "unknown-value");
    }
}
