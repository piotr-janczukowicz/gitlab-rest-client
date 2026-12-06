package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupNotesListWikiPagesNotesSortTest
        extends AbstractClosedStringEnumTest<GitLabGroupNotesListWikiPagesNotesSort> {

    GitLabGroupNotesListWikiPagesNotesSortTest() {
        super(
                GitLabGroupNotesListWikiPagesNotesSort.class,
                GitLabGroupNotesListWikiPagesNotesSort::of,
                GitLabGroupNotesListWikiPagesNotesSort::value,
                "unknown-value");
    }
}
