package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDraftNotesUpdatePositionBuilder {

    private String baseSha;
    private String startSha;
    private String headSha;
    private GitLabProjectDraftNotesUpdatePositionType positionType;
    private String newPath;
    private Integer newLine;
    private String oldPath;
    private Integer oldLine;
    private Integer width;
    private Integer height;
    private Integer x;
    private Integer y;
    private GitLabProjectDraftNotesUpdatePositionLineRange lineRange;

    private GitLabProjectDraftNotesUpdatePositionBuilder() {}

    public static GitLabProjectDraftNotesUpdatePositionBuilder builder() {
        return new GitLabProjectDraftNotesUpdatePositionBuilder();
    }

    public static GitLabProjectDraftNotesUpdatePositionBuilder builder(final GitLabProjectDraftNotesUpdatePosition from) {
        return new GitLabProjectDraftNotesUpdatePositionBuilder()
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

    public GitLabProjectDraftNotesUpdatePositionBuilder baseSha(final String baseSha) {
        this.baseSha = baseSha;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionBuilder startSha(final String startSha) {
        this.startSha = startSha;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionBuilder positionType(final GitLabProjectDraftNotesUpdatePositionType positionType) {
        this.positionType = positionType;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionBuilder newPath(final String newPath) {
        this.newPath = newPath;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionBuilder newLine(final Integer newLine) {
        this.newLine = newLine;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionBuilder oldPath(final String oldPath) {
        this.oldPath = oldPath;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionBuilder oldLine(final Integer oldLine) {
        this.oldLine = oldLine;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionBuilder width(final Integer width) {
        this.width = width;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionBuilder height(final Integer height) {
        this.height = height;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionBuilder x(final Integer x) {
        this.x = x;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionBuilder y(final Integer y) {
        this.y = y;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionBuilder lineRange(final GitLabProjectDraftNotesUpdatePositionLineRange lineRange) {
        this.lineRange = lineRange;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePosition build() {
        return new GitLabProjectDraftNotesUpdatePosition(baseSha, startSha, headSha, positionType, newPath, newLine, oldPath, oldLine, width, height, x, y, lineRange);
    }
}
