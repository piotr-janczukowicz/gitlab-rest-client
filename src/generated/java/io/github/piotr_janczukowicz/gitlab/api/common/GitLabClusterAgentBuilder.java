package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabClusterAgentBuilder {

    private Long id;
    private String name;
    private GitLabProjectIdentity configProject;
    private Instant createdAt;
    private Long createdByUserId;
    private Boolean isReceptive;

    private GitLabClusterAgentBuilder() {}

    public static GitLabClusterAgentBuilder builder() {
        return new GitLabClusterAgentBuilder();
    }

    public static GitLabClusterAgentBuilder builder(final GitLabClusterAgent from) {
        return new GitLabClusterAgentBuilder()
                .id(from.id())
                .name(from.name())
                .configProject(from.configProject())
                .createdAt(from.createdAt())
                .createdByUserId(from.createdByUserId())
                .isReceptive(from.isReceptive());
    }

    public GitLabClusterAgentBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabClusterAgentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabClusterAgentBuilder configProject(final GitLabProjectIdentity configProject) {
        this.configProject = configProject;
        return this;
    }

    public GitLabClusterAgentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabClusterAgentBuilder createdByUserId(final Long createdByUserId) {
        this.createdByUserId = createdByUserId;
        return this;
    }

    public GitLabClusterAgentBuilder isReceptive(final Boolean isReceptive) {
        this.isReceptive = isReceptive;
        return this;
    }

    public GitLabClusterAgent build() {
        return new GitLabClusterAgent(id, name, configProject, createdAt, createdByUserId, isReceptive);
    }
}
