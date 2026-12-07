package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemsDiscussionPayloadBuilder {

    private boolean resolved;

    private GitLabProjectWorkItemsUpdateWorkItemsDiscussionPayloadBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemsDiscussionPayloadBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemsDiscussionPayloadBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemsDiscussionPayloadBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemsDiscussionPayload from) {
        return new GitLabProjectWorkItemsUpdateWorkItemsDiscussionPayloadBuilder()
                .resolved(from.resolved());
    }

    public GitLabProjectWorkItemsUpdateWorkItemsDiscussionPayloadBuilder resolved(final boolean resolved) {
        this.resolved = resolved;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemsDiscussionPayload build() {
        return new GitLabProjectWorkItemsUpdateWorkItemsDiscussionPayload(resolved);
    }
}
