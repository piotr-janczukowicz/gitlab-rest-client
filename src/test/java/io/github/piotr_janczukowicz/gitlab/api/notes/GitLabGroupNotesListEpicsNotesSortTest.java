package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupNotesListEpicsNotesSortTest extends AbstractClosedStringEnumTest<GitLabGroupNotesListEpicsNotesSort> {

    GitLabGroupNotesListEpicsNotesSortTest() {
        super(
                GitLabGroupNotesListEpicsNotesSort.class,
                GitLabGroupNotesListEpicsNotesSort::of,
                GitLabGroupNotesListEpicsNotesSort::value,
                "unknown-value");
    }
}
