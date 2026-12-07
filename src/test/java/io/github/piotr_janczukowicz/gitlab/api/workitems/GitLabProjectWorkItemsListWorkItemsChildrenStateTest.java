package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsChildrenStateTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsChildrenState> {

    GitLabProjectWorkItemsListWorkItemsChildrenStateTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsChildrenState.class,
                GitLabProjectWorkItemsListWorkItemsChildrenState::of,
                GitLabProjectWorkItemsListWorkItemsChildrenState::value,
                "unknown-value");
    }
}
