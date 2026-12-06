package io.github.piotr_janczukowicz.gitlab.api.agents;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabClusterAgentTokenWithTokenBuilder {

    private Long id;
    private String name;
    private String description;
    private Long agentId;
    private String status;
    private Instant createdAt;
    private Long createdByUserId;
    private Instant lastUsedAt;
    private String token;

    private GitLabClusterAgentTokenWithTokenBuilder() {}

    public static GitLabClusterAgentTokenWithTokenBuilder builder() {
        return new GitLabClusterAgentTokenWithTokenBuilder();
    }

    public static GitLabClusterAgentTokenWithTokenBuilder builder(final GitLabClusterAgentTokenWithToken from) {
        return new GitLabClusterAgentTokenWithTokenBuilder()
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .agentId(from.agentId())
                .status(from.status())
                .createdAt(from.createdAt())
                .createdByUserId(from.createdByUserId())
                .lastUsedAt(from.lastUsedAt())
                .token(from.token());
    }

    public GitLabClusterAgentTokenWithTokenBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabClusterAgentTokenWithTokenBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabClusterAgentTokenWithTokenBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabClusterAgentTokenWithTokenBuilder agentId(final Long agentId) {
        this.agentId = agentId;
        return this;
    }

    public GitLabClusterAgentTokenWithTokenBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabClusterAgentTokenWithTokenBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabClusterAgentTokenWithTokenBuilder createdByUserId(final Long createdByUserId) {
        this.createdByUserId = createdByUserId;
        return this;
    }

    public GitLabClusterAgentTokenWithTokenBuilder lastUsedAt(final Instant lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
        return this;
    }

    public GitLabClusterAgentTokenWithTokenBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabClusterAgentTokenWithToken build() {
        return new GitLabClusterAgentTokenWithToken(id, name, description, agentId, status, createdAt, createdByUserId, lastUsedAt, token);
    }
}
