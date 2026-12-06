package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectFeatureFlagsUpdateStrategyScopeBuilder {

    private Long id;
    private String environmentScope;
    private Boolean destroy;

    private GitLabProjectFeatureFlagsUpdateStrategyScopeBuilder() {}

    public static GitLabProjectFeatureFlagsUpdateStrategyScopeBuilder builder() {
        return new GitLabProjectFeatureFlagsUpdateStrategyScopeBuilder();
    }

    public static GitLabProjectFeatureFlagsUpdateStrategyScopeBuilder builder(final GitLabProjectFeatureFlagsUpdateStrategyScope from) {
        return new GitLabProjectFeatureFlagsUpdateStrategyScopeBuilder()
                .id(from.id())
                .environmentScope(from.environmentScope())
                .destroy(from.destroy());
    }

    public GitLabProjectFeatureFlagsUpdateStrategyScopeBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectFeatureFlagsUpdateStrategyScopeBuilder environmentScope(final String environmentScope) {
        this.environmentScope = environmentScope;
        return this;
    }

    public GitLabProjectFeatureFlagsUpdateStrategyScopeBuilder destroy(final Boolean destroy) {
        this.destroy = destroy;
        return this;
    }

    public GitLabProjectFeatureFlagsUpdateStrategyScope build() {
        return new GitLabProjectFeatureFlagsUpdateStrategyScope(id, environmentScope, destroy);
    }
}
