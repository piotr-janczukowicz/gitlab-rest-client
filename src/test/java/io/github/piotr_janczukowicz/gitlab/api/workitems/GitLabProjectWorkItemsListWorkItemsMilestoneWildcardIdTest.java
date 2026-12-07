package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsMilestoneWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsMilestoneWildcardId> {

    GitLabProjectWorkItemsListWorkItemsMilestoneWildcardIdTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsMilestoneWildcardId.class,
                GitLabProjectWorkItemsListWorkItemsMilestoneWildcardId::of,
                GitLabProjectWorkItemsListWorkItemsMilestoneWildcardId::value,
                "unknown-value");
    }
}
