package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnitTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnit> {

    GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnitTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnit.class,
                GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnit::of,
                GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnit::value,
                "unknown-value");
    }
}
