package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupNotesListWikiPagesNotesOrderByTest
        extends AbstractClosedStringEnumTest<GitLabGroupNotesListWikiPagesNotesOrderBy> {

    GitLabGroupNotesListWikiPagesNotesOrderByTest() {
        super(
                GitLabGroupNotesListWikiPagesNotesOrderBy.class,
                GitLabGroupNotesListWikiPagesNotesOrderBy::of,
                GitLabGroupNotesListWikiPagesNotesOrderBy::value,
                "unknown-value");
    }
}
