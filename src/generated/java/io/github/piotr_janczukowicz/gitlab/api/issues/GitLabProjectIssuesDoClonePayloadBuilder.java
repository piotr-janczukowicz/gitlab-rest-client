package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIssuesDoClonePayloadBuilder {

    private long toProjectId;
    private Boolean withNotes;

    private GitLabProjectIssuesDoClonePayloadBuilder() {}

    public static GitLabProjectIssuesDoClonePayloadBuilder builder() {
        return new GitLabProjectIssuesDoClonePayloadBuilder();
    }

    public static GitLabProjectIssuesDoClonePayloadBuilder builder(final GitLabProjectIssuesDoClonePayload from) {
        return new GitLabProjectIssuesDoClonePayloadBuilder()
                .toProjectId(from.toProjectId())
                .withNotes(from.withNotes());
    }

    public GitLabProjectIssuesDoClonePayloadBuilder toProjectId(final long toProjectId) {
        this.toProjectId = toProjectId;
        return this;
    }

    public GitLabProjectIssuesDoClonePayloadBuilder withNotes(final Boolean withNotes) {
        this.withNotes = withNotes;
        return this;
    }

    public GitLabProjectIssuesDoClonePayload build() {
        return new GitLabProjectIssuesDoClonePayload(toProjectId, withNotes);
    }
}
