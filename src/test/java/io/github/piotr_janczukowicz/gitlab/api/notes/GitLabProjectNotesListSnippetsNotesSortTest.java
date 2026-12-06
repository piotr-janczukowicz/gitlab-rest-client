package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectNotesListSnippetsNotesSortTest
        extends AbstractClosedStringEnumTest<GitLabProjectNotesListSnippetsNotesSort> {

    GitLabProjectNotesListSnippetsNotesSortTest() {
        super(
                GitLabProjectNotesListSnippetsNotesSort.class,
                GitLabProjectNotesListSnippetsNotesSort::of,
                GitLabProjectNotesListSnippetsNotesSort::value,
                "unknown-value");
    }
}
