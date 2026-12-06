package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIssuesMovePayloadBuilder {

    private long toProjectId;

    private GitLabProjectIssuesMovePayloadBuilder() {}

    public static GitLabProjectIssuesMovePayloadBuilder builder() {
        return new GitLabProjectIssuesMovePayloadBuilder();
    }

    public static GitLabProjectIssuesMovePayloadBuilder builder(final GitLabProjectIssuesMovePayload from) {
        return new GitLabProjectIssuesMovePayloadBuilder()
                .toProjectId(from.toProjectId());
    }

    public GitLabProjectIssuesMovePayloadBuilder toProjectId(final long toProjectId) {
        this.toProjectId = toProjectId;
        return this;
    }

    public GitLabProjectIssuesMovePayload build() {
        return new GitLabProjectIssuesMovePayload(toProjectId);
    }
}
