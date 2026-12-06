package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectMergeRequestsListOrderByTest
        extends AbstractClosedStringEnumTest<GitLabProjectMergeRequestsListOrderBy> {

    GitLabProjectMergeRequestsListOrderByTest() {
        super(
                GitLabProjectMergeRequestsListOrderBy.class,
                GitLabProjectMergeRequestsListOrderBy::of,
                GitLabProjectMergeRequestsListOrderBy::value,
                "unknown-value");
    }
}
