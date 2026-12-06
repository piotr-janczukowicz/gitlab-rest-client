package io.github.piotr_janczukowicz.gitlab.api.issueboards;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIssueBoardsUpdateListPayloadBuilder {

    private int position;

    private GitLabProjectIssueBoardsUpdateListPayloadBuilder() {}

    public static GitLabProjectIssueBoardsUpdateListPayloadBuilder builder() {
        return new GitLabProjectIssueBoardsUpdateListPayloadBuilder();
    }

    public static GitLabProjectIssueBoardsUpdateListPayloadBuilder builder(final GitLabProjectIssueBoardsUpdateListPayload from) {
        return new GitLabProjectIssueBoardsUpdateListPayloadBuilder()
                .position(from.position());
    }

    public GitLabProjectIssueBoardsUpdateListPayloadBuilder position(final int position) {
        this.position = position;
        return this;
    }

    public GitLabProjectIssueBoardsUpdateListPayload build() {
        return new GitLabProjectIssueBoardsUpdateListPayload(position);
    }
}
