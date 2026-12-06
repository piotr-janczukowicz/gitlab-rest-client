package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceMergeRequestsListOrderByTest
        extends AbstractClosedStringEnumTest<GitLabInstanceMergeRequestsListOrderBy> {

    GitLabInstanceMergeRequestsListOrderByTest() {
        super(
                GitLabInstanceMergeRequestsListOrderBy.class,
                GitLabInstanceMergeRequestsListOrderBy::of,
                GitLabInstanceMergeRequestsListOrderBy::value,
                "unknown-value");
    }
}
