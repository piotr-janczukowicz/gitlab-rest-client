package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueAfterUnitTest
        extends AbstractClosedStringEnumTest<
                GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueAfterUnit> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueAfterUnitTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueAfterUnit.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueAfterUnit::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueAfterUnit::value,
                "unknown-value");
    }
}
