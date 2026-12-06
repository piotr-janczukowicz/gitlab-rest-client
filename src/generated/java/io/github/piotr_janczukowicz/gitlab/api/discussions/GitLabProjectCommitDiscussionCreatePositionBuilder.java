package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCommitDiscussionCreatePositionBuilder {

    private String baseSha;
    private String startSha;
    private String headSha;
    private GitLabProjectCommitDiscussionCreatePositionType positionType;
    private String newPath;
    private Integer newLine;
    private String oldPath;
    private Integer oldLine;
    private Integer width;
    private Integer height;
    private Integer x;
    private Integer y;
    private GitLabProjectCommitDiscussionCreatePositionLineRange lineRange;

    private GitLabProjectCommitDiscussionCreatePositionBuilder() {}

    public static GitLabProjectCommitDiscussionCreatePositionBuilder builder() {
        return new GitLabProjectCommitDiscussionCreatePositionBuilder();
    }

    public static GitLabProjectCommitDiscussionCreatePositionBuilder builder(final GitLabProjectCommitDiscussionCreatePosition from) {
        return new GitLabProjectCommitDiscussionCreatePositionBuilder()
                .baseSha(from.baseSha())
                .startSha(from.startSha())
                .headSha(from.headSha())
                .positionType(from.positionType())
                .newPath(from.newPath())
                .newLine(from.newLine())
                .oldPath(from.oldPath())
                .oldLine(from.oldLine())
                .width(from.width())
                .height(from.height())
                .x(from.x())
                .y(from.y())
                .lineRange(from.lineRange());
    }

    public GitLabProjectCommitDiscussionCreatePositionBuilder baseSha(final String baseSha) {
        this.baseSha = baseSha;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionBuilder startSha(final String startSha) {
        this.startSha = startSha;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionBuilder positionType(final GitLabProjectCommitDiscussionCreatePositionType positionType) {
        this.positionType = positionType;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionBuilder newPath(final String newPath) {
        this.newPath = newPath;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionBuilder newLine(final Integer newLine) {
        this.newLine = newLine;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionBuilder oldPath(final String oldPath) {
        this.oldPath = oldPath;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionBuilder oldLine(final Integer oldLine) {
        this.oldLine = oldLine;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionBuilder width(final Integer width) {
        this.width = width;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionBuilder height(final Integer height) {
        this.height = height;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionBuilder x(final Integer x) {
        this.x = x;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionBuilder y(final Integer y) {
        this.y = y;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePositionBuilder lineRange(final GitLabProjectCommitDiscussionCreatePositionLineRange lineRange) {
        this.lineRange = lineRange;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePosition build() {
        return new GitLabProjectCommitDiscussionCreatePosition(baseSha, startSha, headSha, positionType, newPath, newLine, oldPath, oldLine, width, height, x, y, lineRange);
    }
}
