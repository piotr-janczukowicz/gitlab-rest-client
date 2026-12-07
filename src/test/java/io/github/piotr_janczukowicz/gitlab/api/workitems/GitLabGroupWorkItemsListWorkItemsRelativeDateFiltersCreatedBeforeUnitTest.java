package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersCreatedBeforeUnitTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersCreatedBeforeUnit> {

    GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersCreatedBeforeUnitTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersCreatedBeforeUnit.class,
                GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersCreatedBeforeUnit::of,
                GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersCreatedBeforeUnit::value,
                "unknown-value");
    }
}
