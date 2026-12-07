package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsStateTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsState> {

    GitLabProjectWorkItemsListWorkItemsStateTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsState.class,
                GitLabProjectWorkItemsListWorkItemsState::of,
                GitLabProjectWorkItemsListWorkItemsState::value,
                "unknown-value");
    }
}
