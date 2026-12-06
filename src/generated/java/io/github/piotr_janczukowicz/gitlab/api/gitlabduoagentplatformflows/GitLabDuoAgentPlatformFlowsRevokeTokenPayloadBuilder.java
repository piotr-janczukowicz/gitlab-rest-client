package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoAgentPlatformFlowsRevokeTokenPayloadBuilder {

    private String token;

    private GitLabDuoAgentPlatformFlowsRevokeTokenPayloadBuilder() {}

    public static GitLabDuoAgentPlatformFlowsRevokeTokenPayloadBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsRevokeTokenPayloadBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsRevokeTokenPayloadBuilder builder(final GitLabDuoAgentPlatformFlowsRevokeTokenPayload from) {
        return new GitLabDuoAgentPlatformFlowsRevokeTokenPayloadBuilder()
                .token(from.token());
    }

    public GitLabDuoAgentPlatformFlowsRevokeTokenPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsRevokeTokenPayload build() {
        return new GitLabDuoAgentPlatformFlowsRevokeTokenPayload(token);
    }
}
