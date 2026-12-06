package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabFeatureFlagScopeBuilder {

    private Long id;
    private String environmentScope;

    private GitLabFeatureFlagScopeBuilder() {}

    public static GitLabFeatureFlagScopeBuilder builder() {
        return new GitLabFeatureFlagScopeBuilder();
    }

    public static GitLabFeatureFlagScopeBuilder builder(final GitLabFeatureFlagScope from) {
        return new GitLabFeatureFlagScopeBuilder()
                .id(from.id())
                .environmentScope(from.environmentScope());
    }

    public GitLabFeatureFlagScopeBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabFeatureFlagScopeBuilder environmentScope(final String environmentScope) {
        this.environmentScope = environmentScope;
        return this;
    }

    public GitLabFeatureFlagScope build() {
        return new GitLabFeatureFlagScope(id, environmentScope);
    }
}
