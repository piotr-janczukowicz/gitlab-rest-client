package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersDueBeforeUnitTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersDueBeforeUnit> {

    GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersDueBeforeUnitTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersDueBeforeUnit.class,
                GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersDueBeforeUnit::of,
                GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersDueBeforeUnit::value,
                "unknown-value");
    }
}
