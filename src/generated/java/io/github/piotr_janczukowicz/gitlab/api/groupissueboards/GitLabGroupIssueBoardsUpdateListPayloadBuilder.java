package io.github.piotr_janczukowicz.gitlab.api.groupissueboards;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIssueBoardsUpdateListPayloadBuilder {

    private int position;

    private GitLabGroupIssueBoardsUpdateListPayloadBuilder() {}

    public static GitLabGroupIssueBoardsUpdateListPayloadBuilder builder() {
        return new GitLabGroupIssueBoardsUpdateListPayloadBuilder();
    }

    public static GitLabGroupIssueBoardsUpdateListPayloadBuilder builder(final GitLabGroupIssueBoardsUpdateListPayload from) {
        return new GitLabGroupIssueBoardsUpdateListPayloadBuilder()
                .position(from.position());
    }

    public GitLabGroupIssueBoardsUpdateListPayloadBuilder position(final int position) {
        this.position = position;
        return this;
    }

    public GitLabGroupIssueBoardsUpdateListPayload build() {
        return new GitLabGroupIssueBoardsUpdateListPayload(position);
    }
}
