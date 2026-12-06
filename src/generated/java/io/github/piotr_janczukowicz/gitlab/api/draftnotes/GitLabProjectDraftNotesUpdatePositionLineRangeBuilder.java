package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDraftNotesUpdatePositionLineRangeBuilder {

    private GitLabProjectDraftNotesUpdatePositionLineRangeStart start;
    private GitLabProjectDraftNotesUpdatePositionLineRangeEnd end;

    private GitLabProjectDraftNotesUpdatePositionLineRangeBuilder() {}

    public static GitLabProjectDraftNotesUpdatePositionLineRangeBuilder builder() {
        return new GitLabProjectDraftNotesUpdatePositionLineRangeBuilder();
    }

    public static GitLabProjectDraftNotesUpdatePositionLineRangeBuilder builder(final GitLabProjectDraftNotesUpdatePositionLineRange from) {
        return new GitLabProjectDraftNotesUpdatePositionLineRangeBuilder()
                .start(from.start())
                .end(from.end());
    }

    public GitLabProjectDraftNotesUpdatePositionLineRangeBuilder start(final GitLabProjectDraftNotesUpdatePositionLineRangeStart start) {
        this.start = start;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionLineRangeBuilder end(final GitLabProjectDraftNotesUpdatePositionLineRangeEnd end) {
        this.end = end;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePositionLineRange build() {
        return new GitLabProjectDraftNotesUpdatePositionLineRange(start, end);
    }
}
