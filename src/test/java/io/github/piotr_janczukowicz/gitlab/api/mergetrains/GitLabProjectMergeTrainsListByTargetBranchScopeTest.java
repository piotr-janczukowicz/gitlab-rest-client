package io.github.piotr_janczukowicz.gitlab.api.mergetrains;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectMergeTrainsListByTargetBranchScopeTest
        extends AbstractClosedStringEnumTest<GitLabProjectMergeTrainsListByTargetBranchScope> {

    GitLabProjectMergeTrainsListByTargetBranchScopeTest() {
        super(
                GitLabProjectMergeTrainsListByTargetBranchScope.class,
                GitLabProjectMergeTrainsListByTargetBranchScope::of,
                GitLabProjectMergeTrainsListByTargetBranchScope::value,
                "unknown-value");
    }
}
