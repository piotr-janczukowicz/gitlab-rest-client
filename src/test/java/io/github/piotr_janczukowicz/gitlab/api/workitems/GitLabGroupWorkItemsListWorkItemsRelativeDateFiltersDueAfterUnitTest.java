package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersDueAfterUnitTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersDueAfterUnit> {

    GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersDueAfterUnitTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersDueAfterUnit.class,
                GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersDueAfterUnit::of,
                GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersDueAfterUnit::value,
                "unknown-value");
    }
}
