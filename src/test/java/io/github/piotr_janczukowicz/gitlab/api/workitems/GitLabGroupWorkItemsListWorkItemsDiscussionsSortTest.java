package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsDiscussionsSortTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsDiscussionsSort> {

    GitLabGroupWorkItemsListWorkItemsDiscussionsSortTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsDiscussionsSort.class,
                GitLabGroupWorkItemsListWorkItemsDiscussionsSort::of,
                GitLabGroupWorkItemsListWorkItemsDiscussionsSort::value,
                "unknown-value");
    }
}
