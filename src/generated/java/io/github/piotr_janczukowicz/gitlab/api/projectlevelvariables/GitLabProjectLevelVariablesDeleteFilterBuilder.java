package io.github.piotr_janczukowicz.gitlab.api.projectlevelvariables;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectLevelVariablesDeleteFilterBuilder {

    private String filterEnvironmentScope;

    private GitLabProjectLevelVariablesDeleteFilterBuilder() {}

    public static GitLabProjectLevelVariablesDeleteFilterBuilder builder() {
        return new GitLabProjectLevelVariablesDeleteFilterBuilder();
    }

    public static GitLabProjectLevelVariablesDeleteFilterBuilder builder(final GitLabProjectLevelVariablesDeleteFilter from) {
        return new GitLabProjectLevelVariablesDeleteFilterBuilder()
                .filterEnvironmentScope(from.filterEnvironmentScope());
    }

    public GitLabProjectLevelVariablesDeleteFilterBuilder filterEnvironmentScope(final String filterEnvironmentScope) {
        this.filterEnvironmentScope = filterEnvironmentScope;
        return this;
    }

    public GitLabProjectLevelVariablesDeleteFilter build() {
        return new GitLabProjectLevelVariablesDeleteFilter(filterEnvironmentScope);
    }
}
