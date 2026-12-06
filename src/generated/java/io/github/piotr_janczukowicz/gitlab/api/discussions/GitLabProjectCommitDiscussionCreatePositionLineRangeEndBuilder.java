package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCommitDiscussionCreatePositionLineRangeEndBuilder {

    private String lineCode;
    private String type;
    private Integer oldLine;
    private Integer newLine;

    private GitLabProjectCommitDiscussionCreatePositionLineRangeEndBuilder() {}

    public static GitLabProjectCommitDiscussionCreatePositionLineRangeEndBuilder builder() {
        return new GitLabProjectCommitDiscussionCreatePositionLineRangeEndBuilder();
    }

    public static GitLabProjectCommitDiscussionCreatePositionLineRangeEndBuilder builder(final GitLabProjectCommitDiscussionCreatePositionLineRangeEnd from) {
        return new GitLabProjectCommitDiscussionCreatePositionLineRangeEndBuilder()
                .lineCode(from.lineCode())
                .type(from.type())
                .oldLine(from.oldLine())
                .newLine(from.newLine());
    }

    public GitLabProjectCommitDiscussionCreatePositionLineRangeEndBuilder lineCode(final String lineCode) {
        this.lineCode = lineCode;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionLineRangeEndBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionLineRangeEndBuilder oldLine(final Integer oldLine) {
        this.oldLine = oldLine;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionLineRangeEndBuilder newLine(final Integer newLine) {
        this.newLine = newLine;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionLineRangeEnd build() {
        return new GitLabProjectCommitDiscussionCreatePositionLineRangeEnd(lineCode, type, oldLine, newLine);
    }
}
