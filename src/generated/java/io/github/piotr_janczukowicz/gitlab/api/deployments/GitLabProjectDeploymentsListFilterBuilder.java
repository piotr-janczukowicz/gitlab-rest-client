package io.github.piotr_janczukowicz.gitlab.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDeploymentStatus;
import java.time.Instant;

@Generated
public final class GitLabProjectDeploymentsListFilterBuilder {

    private GitLabProjectDeploymentsListOrderBy orderBy;
    private GitLabProjectDeploymentsListSort sort;
    private Instant updatedAfter;
    private Instant updatedBefore;
    private Instant finishedAfter;
    private Instant finishedBefore;
    private String environment;
    private GitLabDeploymentStatus status;

    private GitLabProjectDeploymentsListFilterBuilder() {}

    public static GitLabProjectDeploymentsListFilterBuilder builder() {
        return new GitLabProjectDeploymentsListFilterBuilder();
    }

    public static GitLabProjectDeploymentsListFilterBuilder builder(final GitLabProjectDeploymentsListFilter from) {
        return new GitLabProjectDeploymentsListFilterBuilder()
                .orderBy(from.orderBy())
                .sort(from.sort())
                .updatedAfter(from.updatedAfter())
                .updatedBefore(from.updatedBefore())
                .finishedAfter(from.finishedAfter())
                .finishedBefore(from.finishedBefore())
                .environment(from.environment())
                .status(from.status());
    }

    public GitLabProjectDeploymentsListFilterBuilder orderBy(final GitLabProjectDeploymentsListOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectDeploymentsListFilterBuilder sort(final GitLabProjectDeploymentsListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectDeploymentsListFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabProjectDeploymentsListFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabProjectDeploymentsListFilterBuilder finishedAfter(final Instant finishedAfter) {
        this.finishedAfter = finishedAfter;
        return this;
    }

    public GitLabProjectDeploymentsListFilterBuilder finishedBefore(final Instant finishedBefore) {
        this.finishedBefore = finishedBefore;
        return this;
    }

    public GitLabProjectDeploymentsListFilterBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitLabProjectDeploymentsListFilterBuilder status(final GitLabDeploymentStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectDeploymentsListFilter build() {
        return new GitLabProjectDeploymentsListFilter(orderBy, sort, updatedAfter, updatedBefore, finishedAfter, finishedBefore, environment, status);
    }
}
