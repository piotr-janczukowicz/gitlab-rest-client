package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectNotesListSnippetsNotesOrderByTest
        extends AbstractClosedStringEnumTest<GitLabProjectNotesListSnippetsNotesOrderBy> {

    GitLabProjectNotesListSnippetsNotesOrderByTest() {
        super(
                GitLabProjectNotesListSnippetsNotesOrderBy.class,
                GitLabProjectNotesListSnippetsNotesOrderBy::of,
                GitLabProjectNotesListSnippetsNotesOrderBy::value,
                "unknown-value");
    }
}
