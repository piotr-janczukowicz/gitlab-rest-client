package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabDeploymentBuilder {

    private Long id;
    private Long iid;
    private String ref;
    private String sha;
    private Instant createdAt;
    private Instant updatedAt;
    private GitLabUserBasic user;
    private GitLabEnvironmentBasic environment;
    private GitLabCiJob deployable;
    private GitLabDeploymentStatus status;

    private GitLabDeploymentBuilder() {}

    public static GitLabDeploymentBuilder builder() {
        return new GitLabDeploymentBuilder();
    }

    public static GitLabDeploymentBuilder builder(final GitLabDeployment from) {
        return new GitLabDeploymentBuilder()
                .id(from.id())
                .iid(from.iid())
                .ref(from.ref())
                .sha(from.sha())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .user(from.user())
                .environment(from.environment())
                .deployable(from.deployable())
                .status(from.status());
    }

    public GitLabDeploymentBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabDeploymentBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabDeploymentBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabDeploymentBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabDeploymentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabDeploymentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabDeploymentBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabDeploymentBuilder environment(final GitLabEnvironmentBasic environment) {
        this.environment = environment;
        return this;
    }

    public GitLabDeploymentBuilder deployable(final GitLabCiJob deployable) {
        this.deployable = deployable;
        return this;
    }

    public GitLabDeploymentBuilder status(final GitLabDeploymentStatus status) {
        this.status = status;
        return this;
    }

    public GitLabDeployment build() {
        return new GitLabDeployment(id, iid, ref, sha, createdAt, updatedAt, user, environment, deployable, status);
    }
}
