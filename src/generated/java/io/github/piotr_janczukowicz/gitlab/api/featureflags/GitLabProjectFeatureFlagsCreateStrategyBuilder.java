package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabProjectFeatureFlagsCreateStrategyBuilder {

    private String name;
    private Map<String, Object> parameters;
    private Long userListId;
    private List<GitLabProjectFeatureFlagsCreateStrategyScope> scopes;

    private GitLabProjectFeatureFlagsCreateStrategyBuilder() {}

    public static GitLabProjectFeatureFlagsCreateStrategyBuilder builder() {
        return new GitLabProjectFeatureFlagsCreateStrategyBuilder();
    }

    public static GitLabProjectFeatureFlagsCreateStrategyBuilder builder(final GitLabProjectFeatureFlagsCreateStrategy from) {
        return new GitLabProjectFeatureFlagsCreateStrategyBuilder()
                .name(from.name())
                .parameters(from.parameters())
                .userListId(from.userListId())
                .scopes(from.scopes());
    }

    public GitLabProjectFeatureFlagsCreateStrategyBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectFeatureFlagsCreateStrategyBuilder parameters(final Map<String, Object> parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitLabProjectFeatureFlagsCreateStrategyBuilder userListId(final Long userListId) {
        this.userListId = userListId;
        return this;
    }

    public GitLabProjectFeatureFlagsCreateStrategyBuilder scopes(final List<GitLabProjectFeatureFlagsCreateStrategyScope> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabProjectFeatureFlagsCreateStrategy build() {
        return new GitLabProjectFeatureFlagsCreateStrategy(name, parameters, userListId, scopes);
    }
}
