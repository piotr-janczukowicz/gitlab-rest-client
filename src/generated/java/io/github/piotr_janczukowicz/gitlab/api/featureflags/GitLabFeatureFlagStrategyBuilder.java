package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabFeatureFlagStrategyBuilder {

    private Long id;
    private String name;
    private Map<String, String> parameters;
    private List<GitLabFeatureFlagScope> scopes;
    private GitLabFeatureFlagBasicUserList userList;

    private GitLabFeatureFlagStrategyBuilder() {}

    public static GitLabFeatureFlagStrategyBuilder builder() {
        return new GitLabFeatureFlagStrategyBuilder();
    }

    public static GitLabFeatureFlagStrategyBuilder builder(final GitLabFeatureFlagStrategy from) {
        return new GitLabFeatureFlagStrategyBuilder()
                .id(from.id())
                .name(from.name())
                .parameters(from.parameters())
                .scopes(from.scopes())
                .userList(from.userList());
    }

    public GitLabFeatureFlagStrategyBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabFeatureFlagStrategyBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabFeatureFlagStrategyBuilder parameters(final Map<String, String> parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitLabFeatureFlagStrategyBuilder scopes(final List<GitLabFeatureFlagScope> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabFeatureFlagStrategyBuilder userList(final GitLabFeatureFlagBasicUserList userList) {
        this.userList = userList;
        return this;
    }

    public GitLabFeatureFlagStrategy build() {
        return new GitLabFeatureFlagStrategy(id, name, parameters, scopes, userList);
    }
}
