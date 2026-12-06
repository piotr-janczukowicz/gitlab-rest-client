package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectNotesListWikiPagesNotesActivityFilterTest
        extends AbstractClosedStringEnumTest<GitLabProjectNotesListWikiPagesNotesActivityFilter> {

    GitLabProjectNotesListWikiPagesNotesActivityFilterTest() {
        super(
                GitLabProjectNotesListWikiPagesNotesActivityFilter.class,
                GitLabProjectNotesListWikiPagesNotesActivityFilter::of,
                GitLabProjectNotesListWikiPagesNotesActivityFilter::value,
                "unknown-value");
    }
}
