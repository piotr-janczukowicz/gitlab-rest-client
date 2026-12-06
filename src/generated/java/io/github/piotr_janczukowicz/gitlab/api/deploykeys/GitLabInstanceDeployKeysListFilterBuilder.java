package io.github.piotr_janczukowicz.gitlab.api.deploykeys;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceDeployKeysListFilterBuilder {

    private Boolean isPublic;

    private GitLabInstanceDeployKeysListFilterBuilder() {}

    public static GitLabInstanceDeployKeysListFilterBuilder builder() {
        return new GitLabInstanceDeployKeysListFilterBuilder();
    }

    public static GitLabInstanceDeployKeysListFilterBuilder builder(final GitLabInstanceDeployKeysListFilter from) {
        return new GitLabInstanceDeployKeysListFilterBuilder()
                .isPublic(from.isPublic());
    }

    public GitLabInstanceDeployKeysListFilterBuilder isPublic(final Boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitLabInstanceDeployKeysListFilter build() {
        return new GitLabInstanceDeployKeysListFilter(isPublic);
    }
}
