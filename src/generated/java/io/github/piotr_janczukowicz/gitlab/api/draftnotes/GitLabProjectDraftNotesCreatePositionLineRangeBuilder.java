package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDraftNotesCreatePositionLineRangeBuilder {

    private GitLabProjectDraftNotesCreatePositionLineRangeStart start;
    private GitLabProjectDraftNotesCreatePositionLineRangeEnd end;

    private GitLabProjectDraftNotesCreatePositionLineRangeBuilder() {}

    public static GitLabProjectDraftNotesCreatePositionLineRangeBuilder builder() {
        return new GitLabProjectDraftNotesCreatePositionLineRangeBuilder();
    }

    public static GitLabProjectDraftNotesCreatePositionLineRangeBuilder builder(final GitLabProjectDraftNotesCreatePositionLineRange from) {
        return new GitLabProjectDraftNotesCreatePositionLineRangeBuilder()
                .start(from.start())
                .end(from.end());
    }

    public GitLabProjectDraftNotesCreatePositionLineRangeBuilder start(final GitLabProjectDraftNotesCreatePositionLineRangeStart start) {
        this.start = start;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionLineRangeBuilder end(final GitLabProjectDraftNotesCreatePositionLineRangeEnd end) {
        this.end = end;
        return this;
    }

    public GitLabProjectDraftNotesCreatePositionLineRange build() {
        return new GitLabProjectDraftNotesCreatePositionLineRange(start, end);
    }
}
