package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsSortTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsSort> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsSortTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsSort.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsSort::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsSort::value,
                "unknown-value");
    }
}
