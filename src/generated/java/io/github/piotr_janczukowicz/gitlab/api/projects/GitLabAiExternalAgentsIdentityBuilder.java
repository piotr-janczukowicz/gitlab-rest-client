package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabAiExternalAgentsIdentityBuilder {

    private Long id;
    private String agentType;
    private String revokedAt;
    private Instant createdAt;

    private GitLabAiExternalAgentsIdentityBuilder() {}

    public static GitLabAiExternalAgentsIdentityBuilder builder() {
        return new GitLabAiExternalAgentsIdentityBuilder();
    }

    public static GitLabAiExternalAgentsIdentityBuilder builder(final GitLabAiExternalAgentsIdentity from) {
        return new GitLabAiExternalAgentsIdentityBuilder()
                .id(from.id())
                .agentType(from.agentType())
                .revokedAt(from.revokedAt())
                .createdAt(from.createdAt());
    }

    public GitLabAiExternalAgentsIdentityBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabAiExternalAgentsIdentityBuilder agentType(final String agentType) {
        this.agentType = agentType;
        return this;
    }

    public GitLabAiExternalAgentsIdentityBuilder revokedAt(final String revokedAt) {
        this.revokedAt = revokedAt;
        return this;
    }

    public GitLabAiExternalAgentsIdentityBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabAiExternalAgentsIdentity build() {
        return new GitLabAiExternalAgentsIdentity(id, agentType, revokedAt, createdAt);
    }
}
