package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsNotHealthStatusFilterTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsNotHealthStatusFilter> {

    GitLabProjectWorkItemsListWorkItemsNotHealthStatusFilterTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsNotHealthStatusFilter.class,
                GitLabProjectWorkItemsListWorkItemsNotHealthStatusFilter::of,
                GitLabProjectWorkItemsListWorkItemsNotHealthStatusFilter::value,
                "unknown-value");
    }
}
