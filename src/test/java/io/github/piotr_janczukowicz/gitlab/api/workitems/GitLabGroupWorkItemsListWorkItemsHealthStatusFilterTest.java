package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsHealthStatusFilterTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsHealthStatusFilter> {

    GitLabGroupWorkItemsListWorkItemsHealthStatusFilterTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsHealthStatusFilter.class,
                GitLabGroupWorkItemsListWorkItemsHealthStatusFilter::of,
                GitLabGroupWorkItemsListWorkItemsHealthStatusFilter::value,
                "unknown-value");
    }
}
