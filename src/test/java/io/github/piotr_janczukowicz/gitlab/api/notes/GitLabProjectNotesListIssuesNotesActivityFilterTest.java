package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectNotesListIssuesNotesActivityFilterTest
        extends AbstractClosedStringEnumTest<GitLabProjectNotesListIssuesNotesActivityFilter> {

    GitLabProjectNotesListIssuesNotesActivityFilterTest() {
        super(
                GitLabProjectNotesListIssuesNotesActivityFilter.class,
                GitLabProjectNotesListIssuesNotesActivityFilter::of,
                GitLabProjectNotesListIssuesNotesActivityFilter::value,
                "unknown-value");
    }
}
