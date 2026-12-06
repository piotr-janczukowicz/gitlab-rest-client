package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCreateAiAgentIdentityPayloadBuilder {

    private GitLabProjectCreateAiAgentIdentityAgentType agentType;
    private String machineFingerprint;

    private GitLabProjectCreateAiAgentIdentityPayloadBuilder() {}

    public static GitLabProjectCreateAiAgentIdentityPayloadBuilder builder() {
        return new GitLabProjectCreateAiAgentIdentityPayloadBuilder();
    }

    public static GitLabProjectCreateAiAgentIdentityPayloadBuilder builder(final GitLabProjectCreateAiAgentIdentityPayload from) {
        return new GitLabProjectCreateAiAgentIdentityPayloadBuilder()
                .agentType(from.agentType())
                .machineFingerprint(from.machineFingerprint());
    }

    public GitLabProjectCreateAiAgentIdentityPayloadBuilder agentType(final GitLabProjectCreateAiAgentIdentityAgentType agentType) {
        this.agentType = agentType;
        return this;
    }

    public GitLabProjectCreateAiAgentIdentityPayloadBuilder machineFingerprint(final String machineFingerprint) {
        this.machineFingerprint = machineFingerprint;
        return this;
    }

    public GitLabProjectCreateAiAgentIdentityPayload build() {
        return new GitLabProjectCreateAiAgentIdentityPayload(agentType, machineFingerprint);
    }
}
