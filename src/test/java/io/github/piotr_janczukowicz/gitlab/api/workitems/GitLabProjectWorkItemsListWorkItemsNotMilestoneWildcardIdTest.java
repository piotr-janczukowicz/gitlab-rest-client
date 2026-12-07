package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsNotMilestoneWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsNotMilestoneWildcardId> {

    GitLabProjectWorkItemsListWorkItemsNotMilestoneWildcardIdTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsNotMilestoneWildcardId.class,
                GitLabProjectWorkItemsListWorkItemsNotMilestoneWildcardId::of,
                GitLabProjectWorkItemsListWorkItemsNotMilestoneWildcardId::value,
                "unknown-value");
    }
}
