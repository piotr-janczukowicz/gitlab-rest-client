package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupGetPackagesNugetQueryFilterBuilder {

    private String q;
    private Integer skip;
    private Integer take;
    private Boolean prerelease;

    private GitLabGroupGetPackagesNugetQueryFilterBuilder() {}

    public static GitLabGroupGetPackagesNugetQueryFilterBuilder builder() {
        return new GitLabGroupGetPackagesNugetQueryFilterBuilder();
    }

    public static GitLabGroupGetPackagesNugetQueryFilterBuilder builder(final GitLabGroupGetPackagesNugetQueryFilter from) {
        return new GitLabGroupGetPackagesNugetQueryFilterBuilder()
                .q(from.q())
                .skip(from.skip())
                .take(from.take())
                .prerelease(from.prerelease());
    }

    public GitLabGroupGetPackagesNugetQueryFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public GitLabGroupGetPackagesNugetQueryFilterBuilder skip(final Integer skip) {
        this.skip = skip;
        return this;
    }

    public GitLabGroupGetPackagesNugetQueryFilterBuilder take(final Integer take) {
        this.take = take;
        return this;
    }

    public GitLabGroupGetPackagesNugetQueryFilterBuilder prerelease(final Boolean prerelease) {
        this.prerelease = prerelease;
        return this;
    }

    public GitLabGroupGetPackagesNugetQueryFilter build() {
        return new GitLabGroupGetPackagesNugetQueryFilter(q, skip, take, prerelease);
    }
}
