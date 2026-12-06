package io.github.piotr_janczukowicz.gitlab.api.agents;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabClusterAgentTokenBuilder {

    private Long id;
    private String name;
    private String description;
    private Long agentId;
    private String status;
    private Instant createdAt;
    private Long createdByUserId;
    private Instant lastUsedAt;

    private GitLabClusterAgentTokenBuilder() {}

    public static GitLabClusterAgentTokenBuilder builder() {
        return new GitLabClusterAgentTokenBuilder();
    }

    public static GitLabClusterAgentTokenBuilder builder(final GitLabClusterAgentToken from) {
        return new GitLabClusterAgentTokenBuilder()
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .agentId(from.agentId())
                .status(from.status())
                .createdAt(from.createdAt())
                .createdByUserId(from.createdByUserId())
                .lastUsedAt(from.lastUsedAt());
    }

    public GitLabClusterAgentTokenBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabClusterAgentTokenBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabClusterAgentTokenBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabClusterAgentTokenBuilder agentId(final Long agentId) {
        this.agentId = agentId;
        return this;
    }

    public GitLabClusterAgentTokenBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabClusterAgentTokenBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabClusterAgentTokenBuilder createdByUserId(final Long createdByUserId) {
        this.createdByUserId = createdByUserId;
        return this;
    }

    public GitLabClusterAgentTokenBuilder lastUsedAt(final Instant lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
        return this;
    }

    public GitLabClusterAgentToken build() {
        return new GitLabClusterAgentToken(id, name, description, agentId, status, createdAt, createdByUserId, lastUsedAt);
    }
}
