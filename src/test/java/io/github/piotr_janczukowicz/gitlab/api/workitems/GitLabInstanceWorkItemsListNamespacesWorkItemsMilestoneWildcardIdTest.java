package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsMilestoneWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsMilestoneWildcardId> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsMilestoneWildcardIdTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsMilestoneWildcardId.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsMilestoneWildcardId::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsMilestoneWildcardId::value,
                "unknown-value");
    }
}
