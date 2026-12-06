package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiJobProjectBuilder {

    private Boolean ciJobTokenScopeEnabled;

    private GitLabCiJobProjectBuilder() {}

    public static GitLabCiJobProjectBuilder builder() {
        return new GitLabCiJobProjectBuilder();
    }

    public static GitLabCiJobProjectBuilder builder(final GitLabCiJobProject from) {
        return new GitLabCiJobProjectBuilder()
                .ciJobTokenScopeEnabled(from.ciJobTokenScopeEnabled());
    }

    public GitLabCiJobProjectBuilder ciJobTokenScopeEnabled(final Boolean ciJobTokenScopeEnabled) {
        this.ciJobTokenScopeEnabled = ciJobTokenScopeEnabled;
        return this;
    }

    public GitLabCiJobProject build() {
        return new GitLabCiJobProject(ciJobTokenScopeEnabled);
    }
}
