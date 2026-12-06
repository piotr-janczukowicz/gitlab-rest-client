package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDraftNotesUpdatePositionLineRangeStartBuilder {

    private String lineCode;
    private String type;
    private Integer oldLine;
    private Integer newLine;

    private GitLabProjectDraftNotesUpdatePositionLineRangeStartBuilder() {}

    public static GitLabProjectDraftNotesUpdatePositionLineRangeStartBuilder builder() {
        return new GitLabProjectDraftNotesUpdatePositionLineRangeStartBuilder();
    }

    public static GitLabProjectDraftNotesUpdatePositionLineRangeStartBuilder builder(final GitLabProjectDraftNotesUpdatePositionLineRangeStart from) {
        return new GitLabProjectDraftNotesUpdatePositionLineRangeStartBuilder()
                .lineCode(from.lineCode())
                .type(from.type())
                .oldLine(from.oldLine())
                .newLine(from.newLine());
    }

    public GitLabProjectDraftNotesUpdatePositionLineRangeStartBuilder lineCode(final String lineCode) {
        this.lineCode = lineCode;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionLineRangeStartBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionLineRangeStartBuilder oldLine(final Integer oldLine) {
        this.oldLine = oldLine;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionLineRangeStartBuilder newLine(final Integer newLine) {
        this.newLine = newLine;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionLineRangeStart build() {
        return new GitLabProjectDraftNotesUpdatePositionLineRangeStart(lineCode, type, oldLine, newLine);
    }
}
