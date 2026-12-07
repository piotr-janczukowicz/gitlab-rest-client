package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsNotesSortTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsNotesSort> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsNotesSortTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsNotesSort.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsNotesSort::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsNotesSort::value,
                "unknown-value");
    }
}
