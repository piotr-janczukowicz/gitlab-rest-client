package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayloadBuilder {

    private Long moveBeforeId;
    private Long moveAfterId;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayloadBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayloadBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayloadBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayloadBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayload from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayloadBuilder()
                .moveBeforeId(from.moveBeforeId())
                .moveAfterId(from.moveAfterId());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayloadBuilder moveBeforeId(final Long moveBeforeId) {
        this.moveBeforeId = moveBeforeId;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayloadBuilder moveAfterId(final Long moveAfterId) {
        this.moveAfterId = moveAfterId;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayload build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayload(moveBeforeId, moveAfterId);
    }
}
