package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsWeightWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsWeightWildcardId> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsWeightWildcardIdTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsWeightWildcardId.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsWeightWildcardId::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsWeightWildcardId::value,
                "unknown-value");
    }
}
