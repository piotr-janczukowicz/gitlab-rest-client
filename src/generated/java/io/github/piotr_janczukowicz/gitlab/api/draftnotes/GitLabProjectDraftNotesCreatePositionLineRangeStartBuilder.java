package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDraftNotesCreatePositionLineRangeStartBuilder {

    private String lineCode;
    private String type;
    private Integer oldLine;
    private Integer newLine;

    private GitLabProjectDraftNotesCreatePositionLineRangeStartBuilder() {}

    public static GitLabProjectDraftNotesCreatePositionLineRangeStartBuilder builder() {
        return new GitLabProjectDraftNotesCreatePositionLineRangeStartBuilder();
    }

    public static GitLabProjectDraftNotesCreatePositionLineRangeStartBuilder builder(final GitLabProjectDraftNotesCreatePositionLineRangeStart from) {
        return new GitLabProjectDraftNotesCreatePositionLineRangeStartBuilder()
                .lineCode(from.lineCode())
                .type(from.type())
                .oldLine(from.oldLine())
                .newLine(from.newLine());
    }

    public GitLabProjectDraftNotesCreatePositionLineRangeStartBuilder lineCode(final String lineCode) {
        this.lineCode = lineCode;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionLineRangeStartBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionLineRangeStartBuilder oldLine(final Integer oldLine) {
        this.oldLine = oldLine;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionLineRangeStartBuilder newLine(final Integer newLine) {
        this.newLine = newLine;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionLineRangeStart build() {
        return new GitLabProjectDraftNotesCreatePositionLineRangeStart(lineCode, type, oldLine, newLine);
    }
}
