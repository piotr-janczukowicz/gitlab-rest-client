package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabProjectFeatureFlagsUpdateStrategyBuilder {

    private Long id;
    private String name;
    private Map<String, Object> parameters;
    private Long userListId;
    private Boolean destroy;
    private List<GitLabProjectFeatureFlagsUpdateStrategyScope> scopes;

    private GitLabProjectFeatureFlagsUpdateStrategyBuilder() {}

    public static GitLabProjectFeatureFlagsUpdateStrategyBuilder builder() {
        return new GitLabProjectFeatureFlagsUpdateStrategyBuilder();
    }

    public static GitLabProjectFeatureFlagsUpdateStrategyBuilder builder(final GitLabProjectFeatureFlagsUpdateStrategy from) {
        return new GitLabProjectFeatureFlagsUpdateStrategyBuilder()
                .id(from.id())
                .name(from.name())
                .parameters(from.parameters())
                .userListId(from.userListId())
                .destroy(from.destroy())
                .scopes(from.scopes());
    }

    public GitLabProjectFeatureFlagsUpdateStrategyBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectFeatureFlagsUpdateStrategyBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectFeatureFlagsUpdateStrategyBuilder parameters(final Map<String, Object> parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitLabProjectFeatureFlagsUpdateStrategyBuilder userListId(final Long userListId) {
        this.userListId = userListId;
        return this;
    }

    public GitLabProjectFeatureFlagsUpdateStrategyBuilder destroy(final Boolean destroy) {
        this.destroy = destroy;
        return this;
    }

    public GitLabProjectFeatureFlagsUpdateStrategyBuilder scopes(final List<GitLabProjectFeatureFlagsUpdateStrategyScope> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabProjectFeatureFlagsUpdateStrategy build() {
        return new GitLabProjectFeatureFlagsUpdateStrategy(id, name, parameters, userListId, destroy, scopes);
    }
}
