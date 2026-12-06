package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectUpdateAiAgentSessionPayloadBuilder {

    private GitLabProjectUpdateAiAgentSessionStatus status;
    private String jsonlSha256;

    private GitLabProjectUpdateAiAgentSessionPayloadBuilder() {}

    public static GitLabProjectUpdateAiAgentSessionPayloadBuilder builder() {
        return new GitLabProjectUpdateAiAgentSessionPayloadBuilder();
    }

    public static GitLabProjectUpdateAiAgentSessionPayloadBuilder builder(final GitLabProjectUpdateAiAgentSessionPayload from) {
        return new GitLabProjectUpdateAiAgentSessionPayloadBuilder()
                .status(from.status())
                .jsonlSha256(from.jsonlSha256());
    }

    public GitLabProjectUpdateAiAgentSessionPayloadBuilder status(final GitLabProjectUpdateAiAgentSessionStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectUpdateAiAgentSessionPayloadBuilder jsonlSha256(final String jsonlSha256) {
        this.jsonlSha256 = jsonlSha256;
        return this;
    }

    public GitLabProjectUpdateAiAgentSessionPayload build() {
        return new GitLabProjectUpdateAiAgentSessionPayload(status, jsonlSha256);
    }
}
