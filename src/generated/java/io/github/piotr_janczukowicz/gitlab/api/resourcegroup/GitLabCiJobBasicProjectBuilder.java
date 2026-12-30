package io.github.piotr_janczukowicz.gitlab.api.resourcegroup;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiJobBasicProjectBuilder {

    private String ciJobTokenScopeEnabled;

    private GitLabCiJobBasicProjectBuilder() {}

    public static GitLabCiJobBasicProjectBuilder builder() {
        return new GitLabCiJobBasicProjectBuilder();
    }

    public static GitLabCiJobBasicProjectBuilder builder(final GitLabCiJobBasicProject from) {
        return new GitLabCiJobBasicProjectBuilder()
                .ciJobTokenScopeEnabled(from.ciJobTokenScopeEnabled());
    }

    public GitLabCiJobBasicProjectBuilder ciJobTokenScopeEnabled(final String ciJobTokenScopeEnabled) {
        this.ciJobTokenScopeEnabled = ciJobTokenScopeEnabled;
        return this;
    }

    public GitLabCiJobBasicProject build() {
        return new GitLabCiJobBasicProject(ciJobTokenScopeEnabled);
    }
}
