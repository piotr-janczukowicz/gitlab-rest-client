package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnitTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnit> {

    GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnitTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnit.class,
                GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnit::of,
                GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnit::value,
                "unknown-value");
    }
}
