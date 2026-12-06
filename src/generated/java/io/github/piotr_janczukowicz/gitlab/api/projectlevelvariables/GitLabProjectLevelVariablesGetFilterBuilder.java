package io.github.piotr_janczukowicz.gitlab.api.projectlevelvariables;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectLevelVariablesGetFilterBuilder {

    private String filterEnvironmentScope;

    private GitLabProjectLevelVariablesGetFilterBuilder() {}

    public static GitLabProjectLevelVariablesGetFilterBuilder builder() {
        return new GitLabProjectLevelVariablesGetFilterBuilder();
    }

    public static GitLabProjectLevelVariablesGetFilterBuilder builder(final GitLabProjectLevelVariablesGetFilter from) {
        return new GitLabProjectLevelVariablesGetFilterBuilder()
                .filterEnvironmentScope(from.filterEnvironmentScope());
    }

    public GitLabProjectLevelVariablesGetFilterBuilder filterEnvironmentScope(final String filterEnvironmentScope) {
        this.filterEnvironmentScope = filterEnvironmentScope;
        return this;
    }

    public GitLabProjectLevelVariablesGetFilter build() {
        return new GitLabProjectLevelVariablesGetFilter(filterEnvironmentScope);
    }
}
