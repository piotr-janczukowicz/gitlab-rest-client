package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsOrderByTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsOrderBy> {

    GitLabProjectWorkItemsListWorkItemsOrderByTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsOrderBy.class,
                GitLabProjectWorkItemsListWorkItemsOrderBy::of,
                GitLabProjectWorkItemsListWorkItemsOrderBy::value,
                "unknown-value");
    }
}
