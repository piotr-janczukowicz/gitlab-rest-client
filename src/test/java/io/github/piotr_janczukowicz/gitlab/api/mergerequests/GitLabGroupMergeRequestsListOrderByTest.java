package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupMergeRequestsListOrderByTest
        extends AbstractClosedStringEnumTest<GitLabGroupMergeRequestsListOrderBy> {

    GitLabGroupMergeRequestsListOrderByTest() {
        super(
                GitLabGroupMergeRequestsListOrderBy.class,
                GitLabGroupMergeRequestsListOrderBy::of,
                GitLabGroupMergeRequestsListOrderBy::value,
                "unknown-value");
    }
}
