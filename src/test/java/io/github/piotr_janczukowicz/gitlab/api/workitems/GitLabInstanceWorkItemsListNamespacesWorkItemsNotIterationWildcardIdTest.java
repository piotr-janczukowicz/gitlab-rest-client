package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsNotIterationWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsNotIterationWildcardId> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsNotIterationWildcardIdTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsNotIterationWildcardId.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsNotIterationWildcardId::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsNotIterationWildcardId::value,
                "unknown-value");
    }
}
