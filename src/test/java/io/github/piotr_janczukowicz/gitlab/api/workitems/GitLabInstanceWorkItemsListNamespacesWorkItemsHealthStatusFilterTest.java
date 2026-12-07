package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsHealthStatusFilterTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsHealthStatusFilter> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsHealthStatusFilterTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsHealthStatusFilter.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsHealthStatusFilter::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsHealthStatusFilter::value,
                "unknown-value");
    }
}
