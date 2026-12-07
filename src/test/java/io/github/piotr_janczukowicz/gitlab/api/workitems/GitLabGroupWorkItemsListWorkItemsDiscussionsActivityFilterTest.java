package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsDiscussionsActivityFilterTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsDiscussionsActivityFilter> {

    GitLabGroupWorkItemsListWorkItemsDiscussionsActivityFilterTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsDiscussionsActivityFilter.class,
                GitLabGroupWorkItemsListWorkItemsDiscussionsActivityFilter::of,
                GitLabGroupWorkItemsListWorkItemsDiscussionsActivityFilter::value,
                "unknown-value");
    }
}
