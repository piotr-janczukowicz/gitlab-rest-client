package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceMergeRequestsListScopeTest
        extends AbstractClosedStringEnumTest<GitLabInstanceMergeRequestsListScope> {

    GitLabInstanceMergeRequestsListScopeTest() {
        super(
                GitLabInstanceMergeRequestsListScope.class,
                GitLabInstanceMergeRequestsListScope::of,
                GitLabInstanceMergeRequestsListScope::value,
                "unknown-value");
    }
}
