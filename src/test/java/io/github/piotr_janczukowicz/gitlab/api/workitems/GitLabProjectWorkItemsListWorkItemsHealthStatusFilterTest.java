package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsHealthStatusFilterTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsHealthStatusFilter> {

    GitLabProjectWorkItemsListWorkItemsHealthStatusFilterTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsHealthStatusFilter.class,
                GitLabProjectWorkItemsListWorkItemsHealthStatusFilter::of,
                GitLabProjectWorkItemsListWorkItemsHealthStatusFilter::value,
                "unknown-value");
    }
}
