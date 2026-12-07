package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsNotHealthStatusFilterTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsNotHealthStatusFilter> {

    GitLabGroupWorkItemsListWorkItemsNotHealthStatusFilterTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsNotHealthStatusFilter.class,
                GitLabGroupWorkItemsListWorkItemsNotHealthStatusFilter::of,
                GitLabGroupWorkItemsListWorkItemsNotHealthStatusFilter::value,
                "unknown-value");
    }
}
