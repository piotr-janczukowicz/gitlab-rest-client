package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectNotesListWikiPagesNotesSortTest
        extends AbstractClosedStringEnumTest<GitLabProjectNotesListWikiPagesNotesSort> {

    GitLabProjectNotesListWikiPagesNotesSortTest() {
        super(
                GitLabProjectNotesListWikiPagesNotesSort.class,
                GitLabProjectNotesListWikiPagesNotesSort::of,
                GitLabProjectNotesListWikiPagesNotesSort::value,
                "unknown-value");
    }
}
