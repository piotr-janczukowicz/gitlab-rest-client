package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsNotMilestoneWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsNotMilestoneWildcardId> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsNotMilestoneWildcardIdTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsNotMilestoneWildcardId.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsNotMilestoneWildcardId::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsNotMilestoneWildcardId::value,
                "unknown-value");
    }
}
