package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenStateTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenState> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenStateTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenState.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenState::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenState::value,
                "unknown-value");
    }
}
