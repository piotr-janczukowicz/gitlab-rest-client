package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectFeatureFlagsCreateStrategyScopeBuilder {

    private String environmentScope;

    private GitLabProjectFeatureFlagsCreateStrategyScopeBuilder() {}

    public static GitLabProjectFeatureFlagsCreateStrategyScopeBuilder builder() {
        return new GitLabProjectFeatureFlagsCreateStrategyScopeBuilder();
    }

    public static GitLabProjectFeatureFlagsCreateStrategyScopeBuilder builder(final GitLabProjectFeatureFlagsCreateStrategyScope from) {
        return new GitLabProjectFeatureFlagsCreateStrategyScopeBuilder()
                .environmentScope(from.environmentScope());
    }

    public GitLabProjectFeatureFlagsCreateStrategyScopeBuilder environmentScope(final String environmentScope) {
        this.environmentScope = environmentScope;
        return this;
    }

    public GitLabProjectFeatureFlagsCreateStrategyScope build() {
        return new GitLabProjectFeatureFlagsCreateStrategyScope(environmentScope);
    }
}
