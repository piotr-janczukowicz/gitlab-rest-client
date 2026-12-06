package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectMergeRequestsListScopeTest
        extends AbstractClosedStringEnumTest<GitLabProjectMergeRequestsListScope> {

    GitLabProjectMergeRequestsListScopeTest() {
        super(
                GitLabProjectMergeRequestsListScope.class,
                GitLabProjectMergeRequestsListScope::of,
                GitLabProjectMergeRequestsListScope::value,
                "unknown-value");
    }
}
