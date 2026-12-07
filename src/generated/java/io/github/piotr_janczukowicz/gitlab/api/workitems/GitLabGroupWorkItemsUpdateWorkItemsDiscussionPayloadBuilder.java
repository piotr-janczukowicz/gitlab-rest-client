package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemsDiscussionPayloadBuilder {

    private boolean resolved;

    private GitLabGroupWorkItemsUpdateWorkItemsDiscussionPayloadBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemsDiscussionPayloadBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemsDiscussionPayloadBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemsDiscussionPayloadBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemsDiscussionPayload from) {
        return new GitLabGroupWorkItemsUpdateWorkItemsDiscussionPayloadBuilder()
                .resolved(from.resolved());
    }

    public GitLabGroupWorkItemsUpdateWorkItemsDiscussionPayloadBuilder resolved(final boolean resolved) {
        this.resolved = resolved;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemsDiscussionPayload build() {
        return new GitLabGroupWorkItemsUpdateWorkItemsDiscussionPayload(resolved);
    }
}
