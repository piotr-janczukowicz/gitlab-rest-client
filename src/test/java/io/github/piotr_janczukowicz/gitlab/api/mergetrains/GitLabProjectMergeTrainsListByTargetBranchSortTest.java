package io.github.piotr_janczukowicz.gitlab.api.mergetrains;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectMergeTrainsListByTargetBranchSortTest
        extends AbstractClosedStringEnumTest<GitLabProjectMergeTrainsListByTargetBranchSort> {

    GitLabProjectMergeTrainsListByTargetBranchSortTest() {
        super(
                GitLabProjectMergeTrainsListByTargetBranchSort.class,
                GitLabProjectMergeTrainsListByTargetBranchSort::of,
                GitLabProjectMergeTrainsListByTargetBranchSort::value,
                "unknown-value");
    }
}
