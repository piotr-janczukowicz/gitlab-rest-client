package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersCreatedAfterUnitTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersCreatedAfterUnit> {

    GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersCreatedAfterUnitTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersCreatedAfterUnit.class,
                GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersCreatedAfterUnit::of,
                GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersCreatedAfterUnit::value,
                "unknown-value");
    }
}
