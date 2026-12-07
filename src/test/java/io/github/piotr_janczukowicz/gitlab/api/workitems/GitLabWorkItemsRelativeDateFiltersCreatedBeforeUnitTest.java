package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabWorkItemsRelativeDateFiltersCreatedBeforeUnitTest
        extends AbstractClosedStringEnumTest<GitLabWorkItemsRelativeDateFiltersCreatedBeforeUnit> {

    GitLabWorkItemsRelativeDateFiltersCreatedBeforeUnitTest() {
        super(
                GitLabWorkItemsRelativeDateFiltersCreatedBeforeUnit.class,
                GitLabWorkItemsRelativeDateFiltersCreatedBeforeUnit::of,
                GitLabWorkItemsRelativeDateFiltersCreatedBeforeUnit::value,
                "unknown-value");
    }
}
