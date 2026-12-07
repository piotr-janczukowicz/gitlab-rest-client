package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsCurrentUserTodosStateTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsCurrentUserTodosState> {

    GitLabProjectWorkItemsListWorkItemsCurrentUserTodosStateTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsCurrentUserTodosState.class,
                GitLabProjectWorkItemsListWorkItemsCurrentUserTodosState::of,
                GitLabProjectWorkItemsListWorkItemsCurrentUserTodosState::value,
                "unknown-value");
    }
}
