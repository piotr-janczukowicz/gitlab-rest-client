package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsOrderByTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsOrderBy> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsOrderByTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsOrderBy.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsOrderBy::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsOrderBy::value,
                "unknown-value");
    }
}
