package io.github.piotr_janczukowicz.gitlab.api.packages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPackagesListPackageFilesFilterBuilder {

    private GitLabProjectPackagesListPackageFilesOrderBy orderBy;
    private GitLabProjectPackagesListPackageFilesSort sort;

    private GitLabProjectPackagesListPackageFilesFilterBuilder() {}

    public static GitLabProjectPackagesListPackageFilesFilterBuilder builder() {
        return new GitLabProjectPackagesListPackageFilesFilterBuilder();
    }

    public static GitLabProjectPackagesListPackageFilesFilterBuilder builder(final GitLabProjectPackagesListPackageFilesFilter from) {
        return new GitLabProjectPackagesListPackageFilesFilterBuilder()
                .orderBy(from.orderBy())
                .sort(from.sort());
    }

    public GitLabProjectPackagesListPackageFilesFilterBuilder orderBy(final GitLabProjectPackagesListPackageFilesOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectPackagesListPackageFilesFilterBuilder sort(final GitLabProjectPackagesListPackageFilesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectPackagesListPackageFilesFilter build() {
        return new GitLabProjectPackagesListPackageFilesFilter(orderBy, sort);
    }
}
