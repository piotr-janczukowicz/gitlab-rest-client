package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemsChildrenPayloadBuilder {

    private Long moveBeforeId;
    private Long moveAfterId;

    private GitLabGroupWorkItemsUpdateWorkItemsChildrenPayloadBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemsChildrenPayloadBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemsChildrenPayloadBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemsChildrenPayloadBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemsChildrenPayload from) {
        return new GitLabGroupWorkItemsUpdateWorkItemsChildrenPayloadBuilder()
                .moveBeforeId(from.moveBeforeId())
                .moveAfterId(from.moveAfterId());
    }

    public GitLabGroupWorkItemsUpdateWorkItemsChildrenPayloadBuilder moveBeforeId(final Long moveBeforeId) {
        this.moveBeforeId = moveBeforeId;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemsChildrenPayloadBuilder moveAfterId(final Long moveAfterId) {
        this.moveAfterId = moveAfterId;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemsChildrenPayload build() {
        return new GitLabGroupWorkItemsUpdateWorkItemsChildrenPayload(moveBeforeId, moveAfterId);
    }
}
