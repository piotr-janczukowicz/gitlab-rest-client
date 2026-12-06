package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDiscussionsUpdateRequestsDiscussionsPayloadBuilder {

    private boolean resolved;

    private GitLabProjectDiscussionsUpdateRequestsDiscussionsPayloadBuilder() {}

    public static GitLabProjectDiscussionsUpdateRequestsDiscussionsPayloadBuilder builder() {
        return new GitLabProjectDiscussionsUpdateRequestsDiscussionsPayloadBuilder();
    }

    public static GitLabProjectDiscussionsUpdateRequestsDiscussionsPayloadBuilder builder(final GitLabProjectDiscussionsUpdateRequestsDiscussionsPayload from) {
        return new GitLabProjectDiscussionsUpdateRequestsDiscussionsPayloadBuilder()
                .resolved(from.resolved());
    }

    public GitLabProjectDiscussionsUpdateRequestsDiscussionsPayloadBuilder resolved(final boolean resolved) {
        this.resolved = resolved;
        return this;
    }

    public GitLabProjectDiscussionsUpdateRequestsDiscussionsPayload build() {
        return new GitLabProjectDiscussionsUpdateRequestsDiscussionsPayload(resolved);
    }
}
