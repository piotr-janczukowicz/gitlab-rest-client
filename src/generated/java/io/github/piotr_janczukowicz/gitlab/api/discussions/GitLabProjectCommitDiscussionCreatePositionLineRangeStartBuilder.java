package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCommitDiscussionCreatePositionLineRangeStartBuilder {

    private String lineCode;
    private String type;
    private Integer oldLine;
    private Integer newLine;

    private GitLabProjectCommitDiscussionCreatePositionLineRangeStartBuilder() {}

    public static GitLabProjectCommitDiscussionCreatePositionLineRangeStartBuilder builder() {
        return new GitLabProjectCommitDiscussionCreatePositionLineRangeStartBuilder();
    }

    public static GitLabProjectCommitDiscussionCreatePositionLineRangeStartBuilder builder(final GitLabProjectCommitDiscussionCreatePositionLineRangeStart from) {
        return new GitLabProjectCommitDiscussionCreatePositionLineRangeStartBuilder()
                .lineCode(from.lineCode())
                .type(from.type())
                .oldLine(from.oldLine())
                .newLine(from.newLine());
    }

    public GitLabProjectCommitDiscussionCreatePositionLineRangeStartBuilder lineCode(final String lineCode) {
        this.lineCode = lineCode;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionLineRangeStartBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionLineRangeStartBuilder oldLine(final Integer oldLine) {
        this.oldLine = oldLine;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionLineRangeStartBuilder newLine(final Integer newLine) {
        this.newLine = newLine;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionLineRangeStart build() {
        return new GitLabProjectCommitDiscussionCreatePositionLineRangeStart(lineCode, type, oldLine, newLine);
    }
}
