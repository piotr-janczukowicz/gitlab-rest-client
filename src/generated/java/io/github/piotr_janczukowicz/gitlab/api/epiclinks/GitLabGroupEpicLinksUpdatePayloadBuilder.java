package io.github.piotr_janczukowicz.gitlab.api.epiclinks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupEpicLinksUpdatePayloadBuilder {

    private Long moveBeforeId;
    private Long moveAfterId;

    private GitLabGroupEpicLinksUpdatePayloadBuilder() {}

    public static GitLabGroupEpicLinksUpdatePayloadBuilder builder() {
        return new GitLabGroupEpicLinksUpdatePayloadBuilder();
    }

    public static GitLabGroupEpicLinksUpdatePayloadBuilder builder(final GitLabGroupEpicLinksUpdatePayload from) {
        return new GitLabGroupEpicLinksUpdatePayloadBuilder()
                .moveBeforeId(from.moveBeforeId())
                .moveAfterId(from.moveAfterId());
    }

    public GitLabGroupEpicLinksUpdatePayloadBuilder moveBeforeId(final Long moveBeforeId) {
        this.moveBeforeId = moveBeforeId;
        return this;
    }

    public GitLabGroupEpicLinksUpdatePayloadBuilder moveAfterId(final Long moveAfterId) {
        this.moveAfterId = moveAfterId;
        return this;
    }

    public GitLabGroupEpicLinksUpdatePayload build() {
        return new GitLabGroupEpicLinksUpdatePayload(moveBeforeId, moveAfterId);
    }
}
