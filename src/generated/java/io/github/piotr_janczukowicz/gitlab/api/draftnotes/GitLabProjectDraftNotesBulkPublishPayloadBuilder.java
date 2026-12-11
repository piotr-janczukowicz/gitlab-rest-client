package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectDraftNotesBulkPublishPayloadBuilder {

    private GitLabProjectDraftNotesBulkPublishReviewerState reviewerState;
    private String note;
    private Boolean internal;
    private List<Long> ids;

    private GitLabProjectDraftNotesBulkPublishPayloadBuilder() {}

    public static GitLabProjectDraftNotesBulkPublishPayloadBuilder builder() {
        return new GitLabProjectDraftNotesBulkPublishPayloadBuilder();
    }

    public static GitLabProjectDraftNotesBulkPublishPayloadBuilder builder(final GitLabProjectDraftNotesBulkPublishPayload from) {
        return new GitLabProjectDraftNotesBulkPublishPayloadBuilder()
                .reviewerState(from.reviewerState())
                .note(from.note())
                .internal(from.internal())
                .ids(from.ids());
    }

    public GitLabProjectDraftNotesBulkPublishPayloadBuilder reviewerState(final GitLabProjectDraftNotesBulkPublishReviewerState reviewerState) {
        this.reviewerState = reviewerState;
        return this;
    }

    public GitLabProjectDraftNotesBulkPublishPayloadBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitLabProjectDraftNotesBulkPublishPayloadBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabProjectDraftNotesBulkPublishPayloadBuilder ids(final List<Long> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabProjectDraftNotesBulkPublishPayload build() {
        return new GitLabProjectDraftNotesBulkPublishPayload(reviewerState, note, internal, ids);
    }
}
