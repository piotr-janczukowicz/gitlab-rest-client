package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsCurrentUserTodosStateTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsCurrentUserTodosState> {

    GitLabGroupWorkItemsListWorkItemsCurrentUserTodosStateTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsCurrentUserTodosState.class,
                GitLabGroupWorkItemsListWorkItemsCurrentUserTodosState::of,
                GitLabGroupWorkItemsListWorkItemsCurrentUserTodosState::value,
                "unknown-value");
    }
}
