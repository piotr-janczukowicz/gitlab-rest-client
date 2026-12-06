package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectNotesListIssuesNotesSortTest
        extends AbstractClosedStringEnumTest<GitLabProjectNotesListIssuesNotesSort> {

    GitLabProjectNotesListIssuesNotesSortTest() {
        super(
                GitLabProjectNotesListIssuesNotesSort.class,
                GitLabProjectNotesListIssuesNotesSort::of,
                GitLabProjectNotesListIssuesNotesSort::value,
                "unknown-value");
    }
}
