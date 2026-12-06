package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupMergeRequestsListScopeTest extends AbstractClosedStringEnumTest<GitLabGroupMergeRequestsListScope> {

    GitLabGroupMergeRequestsListScopeTest() {
        super(
                GitLabGroupMergeRequestsListScope.class,
                GitLabGroupMergeRequestsListScope::of,
                GitLabGroupMergeRequestsListScope::value,
                "unknown-value");
    }
}
