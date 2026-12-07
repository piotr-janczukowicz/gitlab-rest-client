package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosStateTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosState> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosStateTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosState.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosState::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosState::value,
                "unknown-value");
    }
}
