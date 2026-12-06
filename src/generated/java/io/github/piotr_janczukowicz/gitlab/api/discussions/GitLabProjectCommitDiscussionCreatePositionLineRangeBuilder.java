package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCommitDiscussionCreatePositionLineRangeBuilder {

    private GitLabProjectCommitDiscussionCreatePositionLineRangeStart start;
    private GitLabProjectCommitDiscussionCreatePositionLineRangeEnd end;

    private GitLabProjectCommitDiscussionCreatePositionLineRangeBuilder() {}

    public static GitLabProjectCommitDiscussionCreatePositionLineRangeBuilder builder() {
        return new GitLabProjectCommitDiscussionCreatePositionLineRangeBuilder();
    }

    public static GitLabProjectCommitDiscussionCreatePositionLineRangeBuilder builder(final GitLabProjectCommitDiscussionCreatePositionLineRange from) {
        return new GitLabProjectCommitDiscussionCreatePositionLineRangeBuilder()
                .start(from.start())
                .end(from.end());
    }

    public GitLabProjectCommitDiscussionCreatePositionLineRangeBuilder start(final GitLabProjectCommitDiscussionCreatePositionLineRangeStart start) {
        this.start = start;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionLineRangeBuilder end(final GitLabProjectCommitDiscussionCreatePositionLineRangeEnd end) {
        this.end = end;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionLineRange build() {
        return new GitLabProjectCommitDiscussionCreatePositionLineRange(start, end);
    }
}
