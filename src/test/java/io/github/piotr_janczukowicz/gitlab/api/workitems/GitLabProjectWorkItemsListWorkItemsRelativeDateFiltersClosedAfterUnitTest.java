package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedAfterUnitTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedAfterUnit> {

    GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedAfterUnitTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedAfterUnit.class,
                GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedAfterUnit::of,
                GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedAfterUnit::value,
                "unknown-value");
    }
}
