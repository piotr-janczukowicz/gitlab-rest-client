package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsStateTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsState> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsStateTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsState.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsState::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsState::value,
                "unknown-value");
    }
}
