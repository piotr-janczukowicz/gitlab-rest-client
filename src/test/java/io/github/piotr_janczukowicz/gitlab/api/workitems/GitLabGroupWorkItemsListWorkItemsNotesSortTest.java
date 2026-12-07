package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsNotesSortTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsNotesSort> {

    GitLabGroupWorkItemsListWorkItemsNotesSortTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsNotesSort.class,
                GitLabGroupWorkItemsListWorkItemsNotesSort::of,
                GitLabGroupWorkItemsListWorkItemsNotesSort::value,
                "unknown-value");
    }
}
