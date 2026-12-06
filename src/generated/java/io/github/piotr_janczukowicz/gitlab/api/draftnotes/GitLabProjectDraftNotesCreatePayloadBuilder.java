package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDraftNotesCreatePayloadBuilder {

    private String note;
    private String inReplyToDiscussionId;
    private String commitId;
    private Boolean resolveDiscussion;
    private GitLabProjectDraftNotesCreatePosition position;

    private GitLabProjectDraftNotesCreatePayloadBuilder() {}

    public static GitLabProjectDraftNotesCreatePayloadBuilder builder() {
        return new GitLabProjectDraftNotesCreatePayloadBuilder();
    }

    public static GitLabProjectDraftNotesCreatePayloadBuilder builder(final GitLabProjectDraftNotesCreatePayload from) {
        return new GitLabProjectDraftNotesCreatePayloadBuilder()
                .note(from.note())
                .inReplyToDiscussionId(from.inReplyToDiscussionId())
                .commitId(from.commitId())
                .resolveDiscussion(from.resolveDiscussion())
                .position(from.position());
    }

    public GitLabProjectDraftNotesCreatePayloadBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitLabProjectDraftNotesCreatePayloadBuilder inReplyToDiscussionId(final String inReplyToDiscussionId) {
        this.inReplyToDiscussionId = inReplyToDiscussionId;
        return this;
    }

    public GitLabProjectDraftNotesCreatePayloadBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitLabProjectDraftNotesCreatePayloadBuilder resolveDiscussion(final Boolean resolveDiscussion) {
        this.resolveDiscussion = resolveDiscussion;
        return this;
    }

    public GitLabProjectDraftNotesCreatePayloadBuilder position(final GitLabProjectDraftNotesCreatePosition position) {
        this.position = position;
        return this;
    }

    public GitLabProjectDraftNotesCreatePayload build() {
        return new GitLabProjectDraftNotesCreatePayload(note, inReplyToDiscussionId, commitId, resolveDiscussion, position);
    }
}
