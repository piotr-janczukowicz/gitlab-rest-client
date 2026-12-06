package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectCreateAiAgentSessionPayloadBuilder {

    private GitLabProjectCreateAiAgentSessionAgentType agentType;
    private long agentIdentityId;
    private GitLabProjectCreateAiAgentSessionSyncType syncType;
    private String goal;
    private Instant startedAt;
    private String idempotencyKey;
    private String workflowDefinition;
    private String glabVersion;
    private String agentVersion;
    private String parentIdempotencyKey;

    private GitLabProjectCreateAiAgentSessionPayloadBuilder() {}

    public static GitLabProjectCreateAiAgentSessionPayloadBuilder builder() {
        return new GitLabProjectCreateAiAgentSessionPayloadBuilder();
    }

    public static GitLabProjectCreateAiAgentSessionPayloadBuilder builder(final GitLabProjectCreateAiAgentSessionPayload from) {
        return new GitLabProjectCreateAiAgentSessionPayloadBuilder()
                .agentType(from.agentType())
                .agentIdentityId(from.agentIdentityId())
                .syncType(from.syncType())
                .goal(from.goal())
                .startedAt(from.startedAt())
                .idempotencyKey(from.idempotencyKey())
                .workflowDefinition(from.workflowDefinition())
                .glabVersion(from.glabVersion())
                .agentVersion(from.agentVersion())
                .parentIdempotencyKey(from.parentIdempotencyKey());
    }

    public GitLabProjectCreateAiAgentSessionPayloadBuilder agentType(final GitLabProjectCreateAiAgentSessionAgentType agentType) {
        this.agentType = agentType;
        return this;
    }

    public GitLabProjectCreateAiAgentSessionPayloadBuilder agentIdentityId(final long agentIdentityId) {
        this.agentIdentityId = agentIdentityId;
        return this;
    }

    public GitLabProjectCreateAiAgentSessionPayloadBuilder syncType(final GitLabProjectCreateAiAgentSessionSyncType syncType) {
        this.syncType = syncType;
        return this;
    }

    public GitLabProjectCreateAiAgentSessionPayloadBuilder goal(final String goal) {
        this.goal = goal;
        return this;
    }

    public GitLabProjectCreateAiAgentSessionPayloadBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitLabProjectCreateAiAgentSessionPayloadBuilder idempotencyKey(final String idempotencyKey) {
        this.idempotencyKey = idempotencyKey;
        return this;
    }

    public GitLabProjectCreateAiAgentSessionPayloadBuilder workflowDefinition(final String workflowDefinition) {
        this.workflowDefinition = workflowDefinition;
        return this;
    }

    public GitLabProjectCreateAiAgentSessionPayloadBuilder glabVersion(final String glabVersion) {
        this.glabVersion = glabVersion;
        return this;
    }

    public GitLabProjectCreateAiAgentSessionPayloadBuilder agentVersion(final String agentVersion) {
        this.agentVersion = agentVersion;
        return this;
    }

    public GitLabProjectCreateAiAgentSessionPayloadBuilder parentIdempotencyKey(final String parentIdempotencyKey) {
        this.parentIdempotencyKey = parentIdempotencyKey;
        return this;
    }

    public GitLabProjectCreateAiAgentSessionPayload build() {
        return new GitLabProjectCreateAiAgentSessionPayload(agentType, agentIdentityId, syncType, goal, startedAt, idempotencyKey, workflowDefinition, glabVersion, agentVersion, parentIdempotencyKey);
    }
}
