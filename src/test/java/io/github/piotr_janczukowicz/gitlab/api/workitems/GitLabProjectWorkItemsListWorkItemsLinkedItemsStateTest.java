package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsLinkedItemsStateTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsLinkedItemsState> {

    GitLabProjectWorkItemsListWorkItemsLinkedItemsStateTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsLinkedItemsState.class,
                GitLabProjectWorkItemsListWorkItemsLinkedItemsState::of,
                GitLabProjectWorkItemsListWorkItemsLinkedItemsState::value,
                "unknown-value");
    }
}
