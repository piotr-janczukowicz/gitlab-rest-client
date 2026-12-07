package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsNotesActivityFilterTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsNotesActivityFilter> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsNotesActivityFilterTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsNotesActivityFilter.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsNotesActivityFilter::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsNotesActivityFilter::value,
                "unknown-value");
    }
}
