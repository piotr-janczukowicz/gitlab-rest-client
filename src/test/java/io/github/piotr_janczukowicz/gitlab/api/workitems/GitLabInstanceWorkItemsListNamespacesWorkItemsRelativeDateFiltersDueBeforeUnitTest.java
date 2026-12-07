package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueBeforeUnitTest
        extends AbstractClosedStringEnumTest<
                GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueBeforeUnit> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueBeforeUnitTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueBeforeUnit.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueBeforeUnit::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueBeforeUnit::value,
                "unknown-value");
    }
}
