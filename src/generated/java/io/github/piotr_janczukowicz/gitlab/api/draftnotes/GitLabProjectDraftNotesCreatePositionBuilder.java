package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDraftNotesCreatePositionBuilder {

    private String baseSha;
    private String startSha;
    private String headSha;
    private GitLabProjectDraftNotesCreatePositionType positionType;
    private String newPath;
    private Integer newLine;
    private String oldPath;
    private Integer oldLine;
    private Integer width;
    private Integer height;
    private Integer x;
    private Integer y;
    private GitLabProjectDraftNotesCreatePositionLineRange lineRange;

    private GitLabProjectDraftNotesCreatePositionBuilder() {}

    public static GitLabProjectDraftNotesCreatePositionBuilder builder() {
        return new GitLabProjectDraftNotesCreatePositionBuilder();
    }

    public static GitLabProjectDraftNotesCreatePositionBuilder builder(final GitLabProjectDraftNotesCreatePosition from) {
        return new GitLabProjectDraftNotesCreatePositionBuilder()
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

    public GitLabProjectDraftNotesCreatePositionBuilder baseSha(final String baseSha) {
        this.baseSha = baseSha;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionBuilder startSha(final String startSha) {
        this.startSha = startSha;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionBuilder positionType(final GitLabProjectDraftNotesCreatePositionType positionType) {
        this.positionType = positionType;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionBuilder newPath(final String newPath) {
        this.newPath = newPath;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionBuilder newLine(final Integer newLine) {
        this.newLine = newLine;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionBuilder oldPath(final String oldPath) {
        this.oldPath = oldPath;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionBuilder oldLine(final Integer oldLine) {
        this.oldLine = oldLine;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionBuilder width(final Integer width) {
        this.width = width;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionBuilder height(final Integer height) {
        this.height = height;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionBuilder x(final Integer x) {
        this.x = x;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionBuilder y(final Integer y) {
        this.y = y;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionBuilder lineRange(final GitLabProjectDraftNotesCreatePositionLineRange lineRange) {
        this.lineRange = lineRange;
        return this;
    }

    public GitLabProjectDraftNotesCreatePosition build() {
        return new GitLabProjectDraftNotesCreatePosition(baseSha, startSha, headSha, positionType, newPath, newLine, oldPath, oldLine, width, height, x, y, lineRange);
    }
}
