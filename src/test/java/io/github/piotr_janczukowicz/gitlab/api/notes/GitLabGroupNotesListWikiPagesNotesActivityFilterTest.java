package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupNotesListWikiPagesNotesActivityFilterTest
        extends AbstractClosedStringEnumTest<GitLabGroupNotesListWikiPagesNotesActivityFilter> {

    GitLabGroupNotesListWikiPagesNotesActivityFilterTest() {
        super(
                GitLabGroupNotesListWikiPagesNotesActivityFilter.class,
                GitLabGroupNotesListWikiPagesNotesActivityFilter::of,
                GitLabGroupNotesListWikiPagesNotesActivityFilter::value,
                "unknown-value");
    }
}
