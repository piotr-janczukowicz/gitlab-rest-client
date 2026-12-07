package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsMilestoneWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsMilestoneWildcardId> {

    GitLabGroupWorkItemsListWorkItemsMilestoneWildcardIdTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsMilestoneWildcardId.class,
                GitLabGroupWorkItemsListWorkItemsMilestoneWildcardId::of,
                GitLabGroupWorkItemsListWorkItemsMilestoneWildcardId::value,
                "unknown-value");
    }
}
