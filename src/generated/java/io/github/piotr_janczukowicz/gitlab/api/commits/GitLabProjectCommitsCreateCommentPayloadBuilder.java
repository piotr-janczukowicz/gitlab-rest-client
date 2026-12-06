package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCommitsCreateCommentPayloadBuilder {

    private String note;
    private String path;
    private Integer line;
    private GitLabProjectCommitsCreateCommentLineType lineType;

    private GitLabProjectCommitsCreateCommentPayloadBuilder() {}

    public static GitLabProjectCommitsCreateCommentPayloadBuilder builder() {
        return new GitLabProjectCommitsCreateCommentPayloadBuilder();
    }

    public static GitLabProjectCommitsCreateCommentPayloadBuilder builder(final GitLabProjectCommitsCreateCommentPayload from) {
        return new GitLabProjectCommitsCreateCommentPayloadBuilder()
                .note(from.note())
                .path(from.path())
                .line(from.line())
                .lineType(from.lineType());
    }

    public GitLabProjectCommitsCreateCommentPayloadBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitLabProjectCommitsCreateCommentPayloadBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabProjectCommitsCreateCommentPayloadBuilder line(final Integer line) {
        this.line = line;
        return this;
    }

    public GitLabProjectCommitsCreateCommentPayloadBuilder lineType(final GitLabProjectCommitsCreateCommentLineType lineType) {
        this.lineType = lineType;
        return this;
    }

    public GitLabProjectCommitsCreateCommentPayload build() {
        return new GitLabProjectCommitsCreateCommentPayload(note, path, line, lineType);
    }
}
