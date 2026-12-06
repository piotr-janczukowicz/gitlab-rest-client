package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDiscussionsUpdateIssuesDiscussionsPayloadBuilder {

    private boolean resolved;

    private GitLabProjectDiscussionsUpdateIssuesDiscussionsPayloadBuilder() {}

    public static GitLabProjectDiscussionsUpdateIssuesDiscussionsPayloadBuilder builder() {
        return new GitLabProjectDiscussionsUpdateIssuesDiscussionsPayloadBuilder();
    }

    public static GitLabProjectDiscussionsUpdateIssuesDiscussionsPayloadBuilder builder(final GitLabProjectDiscussionsUpdateIssuesDiscussionsPayload from) {
        return new GitLabProjectDiscussionsUpdateIssuesDiscussionsPayloadBuilder()
                .resolved(from.resolved());
    }

    public GitLabProjectDiscussionsUpdateIssuesDiscussionsPayloadBuilder resolved(final boolean resolved) {
        this.resolved = resolved;
        return this;
    }

    public GitLabProjectDiscussionsUpdateIssuesDiscussionsPayload build() {
        return new GitLabProjectDiscussionsUpdateIssuesDiscussionsPayload(resolved);
    }
}
