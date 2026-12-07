package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsStateTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsState> {

    GitLabGroupWorkItemsListWorkItemsStateTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsState.class,
                GitLabGroupWorkItemsListWorkItemsState::of,
                GitLabGroupWorkItemsListWorkItemsState::value,
                "unknown-value");
    }
}
