package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPackageType;

@Generated
public final class GitLabGroupListPackagesFilterBuilder {

    private Boolean excludeSubgroups;
    private GitLabGroupListPackagesOrderBy orderBy;
    private GitLabGroupListPackagesSort sort;
    private GitLabPackageType packageType;
    private String packageName;
    private String packageVersion;
    private Boolean includeVersionless;
    private GitLabGroupListPackagesStatus status;

    private GitLabGroupListPackagesFilterBuilder() {}

    public static GitLabGroupListPackagesFilterBuilder builder() {
        return new GitLabGroupListPackagesFilterBuilder();
    }

    public static GitLabGroupListPackagesFilterBuilder builder(final GitLabGroupListPackagesFilter from) {
        return new GitLabGroupListPackagesFilterBuilder()
                .excludeSubgroups(from.excludeSubgroups())
                .orderBy(from.orderBy())
                .sort(from.sort())
                .packageType(from.packageType())
                .packageName(from.packageName())
                .packageVersion(from.packageVersion())
                .includeVersionless(from.includeVersionless())
                .status(from.status());
    }

    public GitLabGroupListPackagesFilterBuilder excludeSubgroups(final Boolean excludeSubgroups) {
        this.excludeSubgroups = excludeSubgroups;
        return this;
    }

    public GitLabGroupListPackagesFilterBuilder orderBy(final GitLabGroupListPackagesOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabGroupListPackagesFilterBuilder sort(final GitLabGroupListPackagesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupListPackagesFilterBuilder packageType(final GitLabPackageType packageType) {
        this.packageType = packageType;
        return this;
    }

    public GitLabGroupListPackagesFilterBuilder packageName(final String packageName) {
        this.packageName = packageName;
        return this;
    }

    public GitLabGroupListPackagesFilterBuilder packageVersion(final String packageVersion) {
        this.packageVersion = packageVersion;
        return this;
    }

    public GitLabGroupListPackagesFilterBuilder includeVersionless(final Boolean includeVersionless) {
        this.includeVersionless = includeVersionless;
        return this;
    }

    public GitLabGroupListPackagesFilterBuilder status(final GitLabGroupListPackagesStatus status) {
        this.status = status;
        return this;
    }

    public GitLabGroupListPackagesFilter build() {
        return new GitLabGroupListPackagesFilter(excludeSubgroups, orderBy, sort, packageType, packageName, packageVersion, includeVersionless, status);
    }
}
