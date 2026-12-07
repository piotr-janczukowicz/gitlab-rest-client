package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersClosedAfterUnitTest
        extends AbstractClosedStringEnumTest<
                GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersClosedAfterUnit> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersClosedAfterUnitTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersClosedAfterUnit.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersClosedAfterUnit::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersClosedAfterUnit::value,
                "unknown-value");
    }
}
