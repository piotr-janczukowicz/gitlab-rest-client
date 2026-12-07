package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsNotMilestoneWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsNotMilestoneWildcardId> {

    GitLabGroupWorkItemsListWorkItemsNotMilestoneWildcardIdTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsNotMilestoneWildcardId.class,
                GitLabGroupWorkItemsListWorkItemsNotMilestoneWildcardId::of,
                GitLabGroupWorkItemsListWorkItemsNotMilestoneWildcardId::value,
                "unknown-value");
    }
}
