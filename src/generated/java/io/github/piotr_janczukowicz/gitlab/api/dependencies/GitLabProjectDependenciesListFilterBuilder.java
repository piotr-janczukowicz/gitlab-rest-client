package io.github.piotr_janczukowicz.gitlab.api.dependencies;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectDependenciesListFilterBuilder {

    private List<GitLabProjectDependenciesListPackageManager> packageManager;

    private GitLabProjectDependenciesListFilterBuilder() {}

    public static GitLabProjectDependenciesListFilterBuilder builder() {
        return new GitLabProjectDependenciesListFilterBuilder();
    }

    public static GitLabProjectDependenciesListFilterBuilder builder(final GitLabProjectDependenciesListFilter from) {
        return new GitLabProjectDependenciesListFilterBuilder()
                .packageManager(from.packageManager());
    }

    public GitLabProjectDependenciesListFilterBuilder packageManager(final List<GitLabProjectDependenciesListPackageManager> packageManager) {
        this.packageManager = packageManager;
        return this;
    }

    public GitLabProjectDependenciesListFilter build() {
        return new GitLabProjectDependenciesListFilter(packageManager);
    }
}
