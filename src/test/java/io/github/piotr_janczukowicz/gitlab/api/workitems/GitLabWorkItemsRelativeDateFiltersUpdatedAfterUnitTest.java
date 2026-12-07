package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabWorkItemsRelativeDateFiltersUpdatedAfterUnitTest
        extends AbstractClosedStringEnumTest<GitLabWorkItemsRelativeDateFiltersUpdatedAfterUnit> {

    GitLabWorkItemsRelativeDateFiltersUpdatedAfterUnitTest() {
        super(
                GitLabWorkItemsRelativeDateFiltersUpdatedAfterUnit.class,
                GitLabWorkItemsRelativeDateFiltersUpdatedAfterUnit::of,
                GitLabWorkItemsRelativeDateFiltersUpdatedAfterUnit::value,
                "unknown-value");
    }
}
