package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder {

    private String baseSha;
    private String startSha;
    private String headSha;
    private GitLabProjectDiscussionsCreateRequestsDiscussionsPositionType positionType;
    private String newPath;
    private Integer newLine;
    private String oldPath;
    private Integer oldLine;
    private Integer width;
    private Integer height;
    private Integer x;
    private Integer y;
    private GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRange lineRange;

    private GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder() {}

    public static GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder builder() {
        return new GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder();
    }

    public static GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder builder(final GitLabProjectDiscussionsCreateRequestsDiscussionsPosition from) {
        return new GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder()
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

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder baseSha(final String baseSha) {
        this.baseSha = baseSha;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder startSha(final String startSha) {
        this.startSha = startSha;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder positionType(final GitLabProjectDiscussionsCreateRequestsDiscussionsPositionType positionType) {
        this.positionType = positionType;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder newPath(final String newPath) {
        this.newPath = newPath;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder newLine(final Integer newLine) {
        this.newLine = newLine;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder oldPath(final String oldPath) {
        this.oldPath = oldPath;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder oldLine(final Integer oldLine) {
        this.oldLine = oldLine;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder width(final Integer width) {
        this.width = width;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder height(final Integer height) {
        this.height = height;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder x(final Integer x) {
        this.x = x;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder y(final Integer y) {
        this.y = y;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder lineRange(final GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRange lineRange) {
        this.lineRange = lineRange;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPosition build() {
        return new GitLabProjectDiscussionsCreateRequestsDiscussionsPosition(baseSha, startSha, headSha, positionType, newPath, newLine, oldPath, oldLine, width, height, x, y, lineRange);
    }
}
