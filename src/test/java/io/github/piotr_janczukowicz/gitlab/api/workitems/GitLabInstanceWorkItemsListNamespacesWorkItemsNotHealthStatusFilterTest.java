package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsNotHealthStatusFilterTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsNotHealthStatusFilter> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsNotHealthStatusFilterTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsNotHealthStatusFilter.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsNotHealthStatusFilter::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsNotHealthStatusFilter::value,
                "unknown-value");
    }
}
