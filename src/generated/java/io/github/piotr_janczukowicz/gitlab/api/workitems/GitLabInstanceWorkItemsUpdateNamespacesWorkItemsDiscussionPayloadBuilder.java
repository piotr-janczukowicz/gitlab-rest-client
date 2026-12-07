package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayloadBuilder {

    private boolean resolved;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayloadBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayloadBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayloadBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayloadBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayload from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayloadBuilder()
                .resolved(from.resolved());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayloadBuilder resolved(final boolean resolved) {
        this.resolved = resolved;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayload build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayload(resolved);
    }
}
