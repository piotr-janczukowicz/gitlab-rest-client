package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDraftNotesUpdatePositionLineRangeEndBuilder {

    private String lineCode;
    private String type;
    private Integer oldLine;
    private Integer newLine;

    private GitLabProjectDraftNotesUpdatePositionLineRangeEndBuilder() {}

    public static GitLabProjectDraftNotesUpdatePositionLineRangeEndBuilder builder() {
        return new GitLabProjectDraftNotesUpdatePositionLineRangeEndBuilder();
    }

    public static GitLabProjectDraftNotesUpdatePositionLineRangeEndBuilder builder(final GitLabProjectDraftNotesUpdatePositionLineRangeEnd from) {
        return new GitLabProjectDraftNotesUpdatePositionLineRangeEndBuilder()
                .lineCode(from.lineCode())
                .type(from.type())
                .oldLine(from.oldLine())
                .newLine(from.newLine());
    }

    public GitLabProjectDraftNotesUpdatePositionLineRangeEndBuilder lineCode(final String lineCode) {
        this.lineCode = lineCode;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionLineRangeEndBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionLineRangeEndBuilder oldLine(final Integer oldLine) {
        this.oldLine = oldLine;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionLineRangeEndBuilder newLine(final Integer newLine) {
        this.newLine = newLine;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionLineRangeEnd build() {
        return new GitLabProjectDraftNotesUpdatePositionLineRangeEnd(lineCode, type, oldLine, newLine);
    }
}
