package io.github.piotr_janczukowicz.gitlab.api.deploytokens;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupDeployTokensListFilterBuilder {

    private Boolean active;

    private GitLabGroupDeployTokensListFilterBuilder() {}

    public static GitLabGroupDeployTokensListFilterBuilder builder() {
        return new GitLabGroupDeployTokensListFilterBuilder();
    }

    public static GitLabGroupDeployTokensListFilterBuilder builder(final GitLabGroupDeployTokensListFilter from) {
        return new GitLabGroupDeployTokensListFilterBuilder()
                .active(from.active());
    }

    public GitLabGroupDeployTokensListFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabGroupDeployTokensListFilter build() {
        return new GitLabGroupDeployTokensListFilter(active);
    }
}
