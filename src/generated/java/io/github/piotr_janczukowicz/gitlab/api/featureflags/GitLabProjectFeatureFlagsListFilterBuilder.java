package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectFeatureFlagsListFilterBuilder {

    private GitLabProjectFeatureFlagsListScope scope;

    private GitLabProjectFeatureFlagsListFilterBuilder() {}

    public static GitLabProjectFeatureFlagsListFilterBuilder builder() {
        return new GitLabProjectFeatureFlagsListFilterBuilder();
    }

    public static GitLabProjectFeatureFlagsListFilterBuilder builder(final GitLabProjectFeatureFlagsListFilter from) {
        return new GitLabProjectFeatureFlagsListFilterBuilder()
                .scope(from.scope());
    }

    public GitLabProjectFeatureFlagsListFilterBuilder scope(final GitLabProjectFeatureFlagsListScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabProjectFeatureFlagsListFilter build() {
        return new GitLabProjectFeatureFlagsListFilter(scope);
    }
}
