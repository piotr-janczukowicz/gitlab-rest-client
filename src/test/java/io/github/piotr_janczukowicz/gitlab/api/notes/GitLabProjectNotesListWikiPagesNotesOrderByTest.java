package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectNotesListWikiPagesNotesOrderByTest
        extends AbstractClosedStringEnumTest<GitLabProjectNotesListWikiPagesNotesOrderBy> {

    GitLabProjectNotesListWikiPagesNotesOrderByTest() {
        super(
                GitLabProjectNotesListWikiPagesNotesOrderBy.class,
                GitLabProjectNotesListWikiPagesNotesOrderBy::of,
                GitLabProjectNotesListWikiPagesNotesOrderBy::value,
                "unknown-value");
    }
}
