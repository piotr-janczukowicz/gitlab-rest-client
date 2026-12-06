package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDraftNotesCreatePositionLineRangeEndBuilder {

    private String lineCode;
    private String type;
    private Integer oldLine;
    private Integer newLine;

    private GitLabProjectDraftNotesCreatePositionLineRangeEndBuilder() {}

    public static GitLabProjectDraftNotesCreatePositionLineRangeEndBuilder builder() {
        return new GitLabProjectDraftNotesCreatePositionLineRangeEndBuilder();
    }

    public static GitLabProjectDraftNotesCreatePositionLineRangeEndBuilder builder(final GitLabProjectDraftNotesCreatePositionLineRangeEnd from) {
        return new GitLabProjectDraftNotesCreatePositionLineRangeEndBuilder()
                .lineCode(from.lineCode())
                .type(from.type())
                .oldLine(from.oldLine())
                .newLine(from.newLine());
    }

    public GitLabProjectDraftNotesCreatePositionLineRangeEndBuilder lineCode(final String lineCode) {
        this.lineCode = lineCode;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionLineRangeEndBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionLineRangeEndBuilder oldLine(final Integer oldLine) {
        this.oldLine = oldLine;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionLineRangeEndBuilder newLine(final Integer newLine) {
        this.newLine = newLine;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionLineRangeEnd build() {
        return new GitLabProjectDraftNotesCreatePositionLineRangeEnd(lineCode, type, oldLine, newLine);
    }
}
