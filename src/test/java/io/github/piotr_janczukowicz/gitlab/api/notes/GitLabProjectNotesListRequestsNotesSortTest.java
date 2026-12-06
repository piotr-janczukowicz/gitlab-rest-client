package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectNotesListRequestsNotesSortTest
        extends AbstractClosedStringEnumTest<GitLabProjectNotesListRequestsNotesSort> {

    GitLabProjectNotesListRequestsNotesSortTest() {
        super(
                GitLabProjectNotesListRequestsNotesSort.class,
                GitLabProjectNotesListRequestsNotesSort::of,
                GitLabProjectNotesListRequestsNotesSort::value,
                "unknown-value");
    }
}
