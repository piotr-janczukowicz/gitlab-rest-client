package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersUpdatedBeforeUnitTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersUpdatedBeforeUnit> {

    GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersUpdatedBeforeUnitTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersUpdatedBeforeUnit.class,
                GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersUpdatedBeforeUnit::of,
                GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersUpdatedBeforeUnit::value,
                "unknown-value");
    }
}
