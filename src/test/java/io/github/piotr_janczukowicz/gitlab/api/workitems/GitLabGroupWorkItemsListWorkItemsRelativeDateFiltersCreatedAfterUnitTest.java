package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersCreatedAfterUnitTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersCreatedAfterUnit> {

    GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersCreatedAfterUnitTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersCreatedAfterUnit.class,
                GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersCreatedAfterUnit::of,
                GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersCreatedAfterUnit::value,
                "unknown-value");
    }
}
