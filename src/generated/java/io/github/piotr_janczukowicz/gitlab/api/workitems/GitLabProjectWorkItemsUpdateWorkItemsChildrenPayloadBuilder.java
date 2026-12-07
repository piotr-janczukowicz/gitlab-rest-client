package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemsChildrenPayloadBuilder {

    private Long moveBeforeId;
    private Long moveAfterId;

    private GitLabProjectWorkItemsUpdateWorkItemsChildrenPayloadBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemsChildrenPayloadBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemsChildrenPayloadBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemsChildrenPayloadBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemsChildrenPayload from) {
        return new GitLabProjectWorkItemsUpdateWorkItemsChildrenPayloadBuilder()
                .moveBeforeId(from.moveBeforeId())
                .moveAfterId(from.moveAfterId());
    }

    public GitLabProjectWorkItemsUpdateWorkItemsChildrenPayloadBuilder moveBeforeId(final Long moveBeforeId) {
        this.moveBeforeId = moveBeforeId;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemsChildrenPayloadBuilder moveAfterId(final Long moveAfterId) {
        this.moveAfterId = moveAfterId;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemsChildrenPayload build() {
        return new GitLabProjectWorkItemsUpdateWorkItemsChildrenPayload(moveBeforeId, moveAfterId);
    }
}
