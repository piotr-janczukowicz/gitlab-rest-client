package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsIterationWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsIterationWildcardId> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsIterationWildcardIdTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsIterationWildcardId.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsIterationWildcardId::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsIterationWildcardId::value,
                "unknown-value");
    }
}
