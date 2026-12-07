package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersUpdatedAfterUnitTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersUpdatedAfterUnit> {

    GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersUpdatedAfterUnitTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersUpdatedAfterUnit.class,
                GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersUpdatedAfterUnit::of,
                GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersUpdatedAfterUnit::value,
                "unknown-value");
    }
}
