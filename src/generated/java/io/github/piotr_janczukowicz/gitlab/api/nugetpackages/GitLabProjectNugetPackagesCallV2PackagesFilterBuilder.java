package io.github.piotr_janczukowicz.gitlab.api.nugetpackages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectNugetPackagesCallV2PackagesFilterBuilder {

    private String filter;

    private GitLabProjectNugetPackagesCallV2PackagesFilterBuilder() {}

    public static GitLabProjectNugetPackagesCallV2PackagesFilterBuilder builder() {
        return new GitLabProjectNugetPackagesCallV2PackagesFilterBuilder();
    }

    public static GitLabProjectNugetPackagesCallV2PackagesFilterBuilder builder(final GitLabProjectNugetPackagesCallV2PackagesFilter from) {
        return new GitLabProjectNugetPackagesCallV2PackagesFilterBuilder()
                .filter(from.filter());
    }

    public GitLabProjectNugetPackagesCallV2PackagesFilterBuilder filter(final String filter) {
        this.filter = filter;
        return this;
    }

    public GitLabProjectNugetPackagesCallV2PackagesFilter build() {
        return new GitLabProjectNugetPackagesCallV2PackagesFilter(filter);
    }
}
