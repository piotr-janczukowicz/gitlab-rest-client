package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabDraftNoteBuilder {

    private Long id;
    private Long authorId;
    private Long mergeRequestId;
    private Boolean resolveDiscussion;
    private String discussionId;
    private String note;
    private String commitId;
    private String lineCode;
    private Map<String, Object> position;

    private GitLabDraftNoteBuilder() {}

    public static GitLabDraftNoteBuilder builder() {
        return new GitLabDraftNoteBuilder();
    }

    public static GitLabDraftNoteBuilder builder(final GitLabDraftNote from) {
        return new GitLabDraftNoteBuilder()
                .id(from.id())
                .authorId(from.authorId())
                .mergeRequestId(from.mergeRequestId())
                .resolveDiscussion(from.resolveDiscussion())
                .discussionId(from.discussionId())
                .note(from.note())
                .commitId(from.commitId())
                .lineCode(from.lineCode())
                .position(from.position());
    }

    public GitLabDraftNoteBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabDraftNoteBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabDraftNoteBuilder mergeRequestId(final Long mergeRequestId) {
        this.mergeRequestId = mergeRequestId;
        return this;
    }

    public GitLabDraftNoteBuilder resolveDiscussion(final Boolean resolveDiscussion) {
        this.resolveDiscussion = resolveDiscussion;
        return this;
    }

    public GitLabDraftNoteBuilder discussionId(final String discussionId) {
        this.discussionId = discussionId;
        return this;
    }

    public GitLabDraftNoteBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitLabDraftNoteBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitLabDraftNoteBuilder lineCode(final String lineCode) {
        this.lineCode = lineCode;
        return this;
    }

    public GitLabDraftNoteBuilder position(final Map<String, Object> position) {
        this.position = position;
        return this;
    }

    public GitLabDraftNote build() {
        return new GitLabDraftNote(id, authorId, mergeRequestId, resolveDiscussion, discussionId, note, commitId, lineCode, position);
    }
}
