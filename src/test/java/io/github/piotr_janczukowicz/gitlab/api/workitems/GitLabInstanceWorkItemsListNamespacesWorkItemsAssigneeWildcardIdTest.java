package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsAssigneeWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsAssigneeWildcardId> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsAssigneeWildcardIdTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsAssigneeWildcardId.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsAssigneeWildcardId::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsAssigneeWildcardId::value,
                "unknown-value");
    }
}
