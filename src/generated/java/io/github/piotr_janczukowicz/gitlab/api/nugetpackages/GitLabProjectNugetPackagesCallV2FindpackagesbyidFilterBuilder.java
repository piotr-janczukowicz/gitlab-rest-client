package io.github.piotr_janczukowicz.gitlab.api.nugetpackages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder {

    private String id;

    private GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder() {}

    public static GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder builder() {
        return new GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder();
    }

    public static GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder builder(final GitLabProjectNugetPackagesCallV2FindpackagesbyidFilter from) {
        return new GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder()
                .id(from.id());
    }

    public GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabProjectNugetPackagesCallV2FindpackagesbyidFilter build() {
        return new GitLabProjectNugetPackagesCallV2FindpackagesbyidFilter(id);
    }
}
