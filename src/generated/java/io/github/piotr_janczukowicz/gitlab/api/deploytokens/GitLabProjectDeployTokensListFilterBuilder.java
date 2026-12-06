package io.github.piotr_janczukowicz.gitlab.api.deploytokens;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDeployTokensListFilterBuilder {

    private Boolean active;

    private GitLabProjectDeployTokensListFilterBuilder() {}

    public static GitLabProjectDeployTokensListFilterBuilder builder() {
        return new GitLabProjectDeployTokensListFilterBuilder();
    }

    public static GitLabProjectDeployTokensListFilterBuilder builder(final GitLabProjectDeployTokensListFilter from) {
        return new GitLabProjectDeployTokensListFilterBuilder()
                .active(from.active());
    }

    public GitLabProjectDeployTokensListFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabProjectDeployTokensListFilter build() {
        return new GitLabProjectDeployTokensListFilter(active);
    }
}
