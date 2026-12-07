package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabWorkItemsRelativeDateFiltersClosedBeforeUnitTest
        extends AbstractClosedStringEnumTest<GitLabWorkItemsRelativeDateFiltersClosedBeforeUnit> {

    GitLabWorkItemsRelativeDateFiltersClosedBeforeUnitTest() {
        super(
                GitLabWorkItemsRelativeDateFiltersClosedBeforeUnit.class,
                GitLabWorkItemsRelativeDateFiltersClosedBeforeUnit::of,
                GitLabWorkItemsRelativeDateFiltersClosedBeforeUnit::value,
                "unknown-value");
    }
}
