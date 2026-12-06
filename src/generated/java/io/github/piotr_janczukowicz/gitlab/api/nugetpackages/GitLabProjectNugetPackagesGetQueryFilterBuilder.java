package io.github.piotr_janczukowicz.gitlab.api.nugetpackages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectNugetPackagesGetQueryFilterBuilder {

    private String q;
    private Integer skip;
    private Integer take;
    private Boolean prerelease;

    private GitLabProjectNugetPackagesGetQueryFilterBuilder() {}

    public static GitLabProjectNugetPackagesGetQueryFilterBuilder builder() {
        return new GitLabProjectNugetPackagesGetQueryFilterBuilder();
    }

    public static GitLabProjectNugetPackagesGetQueryFilterBuilder builder(final GitLabProjectNugetPackagesGetQueryFilter from) {
        return new GitLabProjectNugetPackagesGetQueryFilterBuilder()
                .q(from.q())
                .skip(from.skip())
                .take(from.take())
                .prerelease(from.prerelease());
    }

    public GitLabProjectNugetPackagesGetQueryFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public GitLabProjectNugetPackagesGetQueryFilterBuilder skip(final Integer skip) {
        this.skip = skip;
        return this;
    }

    public GitLabProjectNugetPackagesGetQueryFilterBuilder take(final Integer take) {
        this.take = take;
        return this;
    }

    public GitLabProjectNugetPackagesGetQueryFilterBuilder prerelease(final Boolean prerelease) {
        this.prerelease = prerelease;
        return this;
    }

    public GitLabProjectNugetPackagesGetQueryFilter build() {
        return new GitLabProjectNugetPackagesGetQueryFilter(q, skip, take, prerelease);
    }
}
