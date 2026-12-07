package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsNotesSortTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsNotesSort> {

    GitLabProjectWorkItemsListWorkItemsNotesSortTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsNotesSort.class,
                GitLabProjectWorkItemsListWorkItemsNotesSort::of,
                GitLabProjectWorkItemsListWorkItemsNotesSort::value,
                "unknown-value");
    }
}
