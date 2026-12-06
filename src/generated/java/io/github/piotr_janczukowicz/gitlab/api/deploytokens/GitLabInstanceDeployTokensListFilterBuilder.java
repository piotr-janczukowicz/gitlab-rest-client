package io.github.piotr_janczukowicz.gitlab.api.deploytokens;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceDeployTokensListFilterBuilder {

    private Boolean active;

    private GitLabInstanceDeployTokensListFilterBuilder() {}

    public static GitLabInstanceDeployTokensListFilterBuilder builder() {
        return new GitLabInstanceDeployTokensListFilterBuilder();
    }

    public static GitLabInstanceDeployTokensListFilterBuilder builder(final GitLabInstanceDeployTokensListFilter from) {
        return new GitLabInstanceDeployTokensListFilterBuilder()
                .active(from.active());
    }

    public GitLabInstanceDeployTokensListFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabInstanceDeployTokensListFilter build() {
        return new GitLabInstanceDeployTokensListFilter(active);
    }
}
