package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectDraftNotesBulkPublishReviewerStateTest
        extends AbstractClosedStringEnumTest<GitLabProjectDraftNotesBulkPublishReviewerState> {

    GitLabProjectDraftNotesBulkPublishReviewerStateTest() {
        super(
                GitLabProjectDraftNotesBulkPublishReviewerState.class,
                GitLabProjectDraftNotesBulkPublishReviewerState::of,
                GitLabProjectDraftNotesBulkPublishReviewerState::value,
                "unknown-value");
    }
}
