package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiBridgeProjectBuilder {

    private Boolean ciJobTokenScopeEnabled;

    private GitLabCiBridgeProjectBuilder() {}

    public static GitLabCiBridgeProjectBuilder builder() {
        return new GitLabCiBridgeProjectBuilder();
    }

    public static GitLabCiBridgeProjectBuilder builder(final GitLabCiBridgeProject from) {
        return new GitLabCiBridgeProjectBuilder()
                .ciJobTokenScopeEnabled(from.ciJobTokenScopeEnabled());
    }

    public GitLabCiBridgeProjectBuilder ciJobTokenScopeEnabled(final Boolean ciJobTokenScopeEnabled) {
        this.ciJobTokenScopeEnabled = ciJobTokenScopeEnabled;
        return this;
    }

    public GitLabCiBridgeProject build() {
        return new GitLabCiBridgeProject(ciJobTokenScopeEnabled);
    }
}
