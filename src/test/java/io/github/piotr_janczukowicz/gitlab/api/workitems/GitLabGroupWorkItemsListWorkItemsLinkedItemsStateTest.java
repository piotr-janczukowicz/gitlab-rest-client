package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsLinkedItemsStateTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsLinkedItemsState> {

    GitLabGroupWorkItemsListWorkItemsLinkedItemsStateTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsLinkedItemsState.class,
                GitLabGroupWorkItemsListWorkItemsLinkedItemsState::of,
                GitLabGroupWorkItemsListWorkItemsLinkedItemsState::value,
                "unknown-value");
    }
}
