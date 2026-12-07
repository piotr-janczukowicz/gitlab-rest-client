package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsStateTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsState> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsStateTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsState.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsState::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsState::value,
                "unknown-value");
    }
}
