package io.github.piotr_janczukowicz.gitlab.api.groupreleases;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupReleasesListFilterBuilder {

    private GitLabGroupReleasesListSort sort;
    private Boolean simple;

    private GitLabGroupReleasesListFilterBuilder() {}

    public static GitLabGroupReleasesListFilterBuilder builder() {
        return new GitLabGroupReleasesListFilterBuilder();
    }

    public static GitLabGroupReleasesListFilterBuilder builder(final GitLabGroupReleasesListFilter from) {
        return new GitLabGroupReleasesListFilterBuilder()
                .sort(from.sort())
                .simple(from.simple());
    }

    public GitLabGroupReleasesListFilterBuilder sort(final GitLabGroupReleasesListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupReleasesListFilterBuilder simple(final Boolean simple) {
        this.simple = simple;
        return this;
    }

    public GitLabGroupReleasesListFilter build() {
        return new GitLabGroupReleasesListFilter(sort, simple);
    }
}
