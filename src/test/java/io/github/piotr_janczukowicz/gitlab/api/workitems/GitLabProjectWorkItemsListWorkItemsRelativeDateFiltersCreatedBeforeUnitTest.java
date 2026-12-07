package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersCreatedBeforeUnitTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersCreatedBeforeUnit> {

    GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersCreatedBeforeUnitTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersCreatedBeforeUnit.class,
                GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersCreatedBeforeUnit::of,
                GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersCreatedBeforeUnit::value,
                "unknown-value");
    }
}
