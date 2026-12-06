package io.github.piotr_janczukowicz.gitlab.api.groupissueboards;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIssueBoardsCreatePayloadBuilder {

    private String name;

    private GitLabGroupIssueBoardsCreatePayloadBuilder() {}

    public static GitLabGroupIssueBoardsCreatePayloadBuilder builder() {
        return new GitLabGroupIssueBoardsCreatePayloadBuilder();
    }

    public static GitLabGroupIssueBoardsCreatePayloadBuilder builder(final GitLabGroupIssueBoardsCreatePayload from) {
        return new GitLabGroupIssueBoardsCreatePayloadBuilder()
                .name(from.name());
    }

    public GitLabGroupIssueBoardsCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupIssueBoardsCreatePayload build() {
        return new GitLabGroupIssueBoardsCreatePayload(name);
    }
}
