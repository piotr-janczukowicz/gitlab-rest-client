package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabWorkItemsRelativeDateFiltersCreatedAfterUnitTest
        extends AbstractClosedStringEnumTest<GitLabWorkItemsRelativeDateFiltersCreatedAfterUnit> {

    GitLabWorkItemsRelativeDateFiltersCreatedAfterUnitTest() {
        super(
                GitLabWorkItemsRelativeDateFiltersCreatedAfterUnit.class,
                GitLabWorkItemsRelativeDateFiltersCreatedAfterUnit::of,
                GitLabWorkItemsRelativeDateFiltersCreatedAfterUnit::value,
                "unknown-value");
    }
}
