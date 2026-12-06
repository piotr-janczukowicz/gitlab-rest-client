package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectNotesListRequestsNotesActivityFilterTest
        extends AbstractClosedStringEnumTest<GitLabProjectNotesListRequestsNotesActivityFilter> {

    GitLabProjectNotesListRequestsNotesActivityFilterTest() {
        super(
                GitLabProjectNotesListRequestsNotesActivityFilter.class,
                GitLabProjectNotesListRequestsNotesActivityFilter::of,
                GitLabProjectNotesListRequestsNotesActivityFilter::value,
                "unknown-value");
    }
}
