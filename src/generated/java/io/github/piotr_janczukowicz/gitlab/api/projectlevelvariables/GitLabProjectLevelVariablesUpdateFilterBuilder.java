package io.github.piotr_janczukowicz.gitlab.api.projectlevelvariables;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectLevelVariablesUpdateFilterBuilder {

    private String environmentScope;

    private GitLabProjectLevelVariablesUpdateFilterBuilder() {}

    public static GitLabProjectLevelVariablesUpdateFilterBuilder builder() {
        return new GitLabProjectLevelVariablesUpdateFilterBuilder();
    }

    public static GitLabProjectLevelVariablesUpdateFilterBuilder builder(final GitLabProjectLevelVariablesUpdateFilter from) {
        return new GitLabProjectLevelVariablesUpdateFilterBuilder()
                .environmentScope(from.environmentScope());
    }

    public GitLabProjectLevelVariablesUpdateFilterBuilder environmentScope(final String environmentScope) {
        this.environmentScope = environmentScope;
        return this;
    }

    public GitLabProjectLevelVariablesUpdateFilter build() {
        return new GitLabProjectLevelVariablesUpdateFilter(environmentScope);
    }
}
