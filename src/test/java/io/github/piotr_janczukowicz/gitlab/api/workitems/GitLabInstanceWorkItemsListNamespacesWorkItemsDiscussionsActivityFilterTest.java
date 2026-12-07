package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsActivityFilterTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsActivityFilter> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsActivityFilterTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsActivityFilter.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsActivityFilter::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsActivityFilter::value,
                "unknown-value");
    }
}
