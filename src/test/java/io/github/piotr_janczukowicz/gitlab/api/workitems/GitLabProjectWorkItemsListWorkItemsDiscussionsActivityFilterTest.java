package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsDiscussionsActivityFilterTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsDiscussionsActivityFilter> {

    GitLabProjectWorkItemsListWorkItemsDiscussionsActivityFilterTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsDiscussionsActivityFilter.class,
                GitLabProjectWorkItemsListWorkItemsDiscussionsActivityFilter::of,
                GitLabProjectWorkItemsListWorkItemsDiscussionsActivityFilter::value,
                "unknown-value");
    }
}
