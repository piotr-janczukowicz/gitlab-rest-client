package io.github.piotr_janczukowicz.gitlab.api.packages;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPackageType;

@Generated
public final class GitLabProjectPackagesListFilterBuilder {

    private GitLabProjectPackagesListOrderBy orderBy;
    private GitLabProjectPackagesListSort sort;
    private GitLabPackageType packageType;
    private String packageName;
    private String packageVersion;
    private Boolean includeVersionless;
    private GitLabProjectPackagesListStatus status;

    private GitLabProjectPackagesListFilterBuilder() {}

    public static GitLabProjectPackagesListFilterBuilder builder() {
        return new GitLabProjectPackagesListFilterBuilder();
    }

    public static GitLabProjectPackagesListFilterBuilder builder(final GitLabProjectPackagesListFilter from) {
        return new GitLabProjectPackagesListFilterBuilder()
                .orderBy(from.orderBy())
                .sort(from.sort())
                .packageType(from.packageType())
                .packageName(from.packageName())
                .packageVersion(from.packageVersion())
                .includeVersionless(from.includeVersionless())
                .status(from.status());
    }

    public GitLabProjectPackagesListFilterBuilder orderBy(final GitLabProjectPackagesListOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectPackagesListFilterBuilder sort(final GitLabProjectPackagesListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectPackagesListFilterBuilder packageType(final GitLabPackageType packageType) {
        this.packageType = packageType;
        return this;
    }

    public GitLabProjectPackagesListFilterBuilder packageName(final String packageName) {
        this.packageName = packageName;
        return this;
    }

    public GitLabProjectPackagesListFilterBuilder packageVersion(final String packageVersion) {
        this.packageVersion = packageVersion;
        return this;
    }

    public GitLabProjectPackagesListFilterBuilder includeVersionless(final Boolean includeVersionless) {
        this.includeVersionless = includeVersionless;
        return this;
    }

    public GitLabProjectPackagesListFilterBuilder status(final GitLabProjectPackagesListStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectPackagesListFilter build() {
        return new GitLabProjectPackagesListFilter(orderBy, sort, packageType, packageName, packageVersion, includeVersionless, status);
    }
}
