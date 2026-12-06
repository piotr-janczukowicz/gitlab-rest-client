package io.github.piotr_janczukowicz.gitlab.api.agents;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabClusterAgentTokenBasicBuilder {

    private Long id;
    private String name;
    private String description;
    private Long agentId;
    private String status;
    private Instant createdAt;
    private Long createdByUserId;

    private GitLabClusterAgentTokenBasicBuilder() {}

    public static GitLabClusterAgentTokenBasicBuilder builder() {
        return new GitLabClusterAgentTokenBasicBuilder();
    }

    public static GitLabClusterAgentTokenBasicBuilder builder(final GitLabClusterAgentTokenBasic from) {
        return new GitLabClusterAgentTokenBasicBuilder()
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .agentId(from.agentId())
                .status(from.status())
                .createdAt(from.createdAt())
                .createdByUserId(from.createdByUserId());
    }

    public GitLabClusterAgentTokenBasicBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabClusterAgentTokenBasicBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabClusterAgentTokenBasicBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabClusterAgentTokenBasicBuilder agentId(final Long agentId) {
        this.agentId = agentId;
        return this;
    }

    public GitLabClusterAgentTokenBasicBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabClusterAgentTokenBasicBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabClusterAgentTokenBasicBuilder createdByUserId(final Long createdByUserId) {
        this.createdByUserId = createdByUserId;
        return this;
    }

    public GitLabClusterAgentTokenBasic build() {
        return new GitLabClusterAgentTokenBasic(id, name, description, agentId, status, createdAt, createdByUserId);
    }
}
