package io.github.piotr_janczukowicz.gitlab.api.issueboards;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIssueBoardsCreatePayloadBuilder {

    private String name;

    private GitLabProjectIssueBoardsCreatePayloadBuilder() {}

    public static GitLabProjectIssueBoardsCreatePayloadBuilder builder() {
        return new GitLabProjectIssueBoardsCreatePayloadBuilder();
    }

    public static GitLabProjectIssueBoardsCreatePayloadBuilder builder(final GitLabProjectIssueBoardsCreatePayload from) {
        return new GitLabProjectIssueBoardsCreatePayloadBuilder()
                .name(from.name());
    }

    public GitLabProjectIssueBoardsCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectIssueBoardsCreatePayload build() {
        return new GitLabProjectIssueBoardsCreatePayload(name);
    }
}
