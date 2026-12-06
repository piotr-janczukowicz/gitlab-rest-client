package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupDiscussionsUpdatePayloadBuilder {

    private boolean resolved;

    private GitLabGroupDiscussionsUpdatePayloadBuilder() {}

    public static GitLabGroupDiscussionsUpdatePayloadBuilder builder() {
        return new GitLabGroupDiscussionsUpdatePayloadBuilder();
    }

    public static GitLabGroupDiscussionsUpdatePayloadBuilder builder(final GitLabGroupDiscussionsUpdatePayload from) {
        return new GitLabGroupDiscussionsUpdatePayloadBuilder()
                .resolved(from.resolved());
    }

    public GitLabGroupDiscussionsUpdatePayloadBuilder resolved(final boolean resolved) {
        this.resolved = resolved;
        return this;
    }

    public GitLabGroupDiscussionsUpdatePayload build() {
        return new GitLabGroupDiscussionsUpdatePayload(resolved);
    }
}
