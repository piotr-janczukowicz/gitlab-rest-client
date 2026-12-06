package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIssuesReorderPayloadBuilder {

    private Long moveAfterId;
    private Long moveBeforeId;

    private GitLabProjectIssuesReorderPayloadBuilder() {}

    public static GitLabProjectIssuesReorderPayloadBuilder builder() {
        return new GitLabProjectIssuesReorderPayloadBuilder();
    }

    public static GitLabProjectIssuesReorderPayloadBuilder builder(final GitLabProjectIssuesReorderPayload from) {
        return new GitLabProjectIssuesReorderPayloadBuilder()
                .moveAfterId(from.moveAfterId())
                .moveBeforeId(from.moveBeforeId());
    }

    public GitLabProjectIssuesReorderPayloadBuilder moveAfterId(final Long moveAfterId) {
        this.moveAfterId = moveAfterId;
        return this;
    }

    public GitLabProjectIssuesReorderPayloadBuilder moveBeforeId(final Long moveBeforeId) {
        this.moveBeforeId = moveBeforeId;
        return this;
    }

    public GitLabProjectIssuesReorderPayload build() {
        return new GitLabProjectIssuesReorderPayload(moveAfterId, moveBeforeId);
    }
}
