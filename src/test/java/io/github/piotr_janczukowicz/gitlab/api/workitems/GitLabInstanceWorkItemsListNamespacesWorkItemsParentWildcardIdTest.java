package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsParentWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsParentWildcardId> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsParentWildcardIdTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsParentWildcardId.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsParentWildcardId::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsParentWildcardId::value,
                "unknown-value");
    }
}
