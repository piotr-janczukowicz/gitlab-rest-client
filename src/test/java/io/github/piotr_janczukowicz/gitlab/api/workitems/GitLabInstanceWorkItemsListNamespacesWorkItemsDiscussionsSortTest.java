package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsSortTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsSort> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsSortTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsSort.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsSort::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsSort::value,
                "unknown-value");
    }
}
