package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusPackageBuilder {

    private Integer packageFilesCount;
    private Integer packageFilesChecksumTotalCount;
    private Integer packageFilesChecksummedCount;
    private Integer packageFilesChecksumFailedCount;
    private Integer packageFilesSyncedCount;
    private Integer packageFilesFailedCount;
    private Integer packageFilesRegistryCount;
    private Integer packageFilesVerificationTotalCount;
    private Integer packageFilesVerifiedCount;
    private Integer packageFilesVerificationFailedCount;
    private Integer packageFilesOldestUnsyncedTime;
    private String packageFilesSyncedInPercentage;
    private String packageFilesVerifiedInPercentage;

    private GitLabGeoSiteStatusPackageBuilder() {}

    public static GitLabGeoSiteStatusPackageBuilder builder() {
        return new GitLabGeoSiteStatusPackageBuilder();
    }

    public static GitLabGeoSiteStatusPackageBuilder builder(final GitLabGeoSiteStatusPackage from) {
        return new GitLabGeoSiteStatusPackageBuilder()
                .packageFilesCount(from.packageFilesCount())
                .packageFilesChecksumTotalCount(from.packageFilesChecksumTotalCount())
                .packageFilesChecksummedCount(from.packageFilesChecksummedCount())
                .packageFilesChecksumFailedCount(from.packageFilesChecksumFailedCount())
                .packageFilesSyncedCount(from.packageFilesSyncedCount())
                .packageFilesFailedCount(from.packageFilesFailedCount())
                .packageFilesRegistryCount(from.packageFilesRegistryCount())
                .packageFilesVerificationTotalCount(from.packageFilesVerificationTotalCount())
                .packageFilesVerifiedCount(from.packageFilesVerifiedCount())
                .packageFilesVerificationFailedCount(from.packageFilesVerificationFailedCount())
                .packageFilesOldestUnsyncedTime(from.packageFilesOldestUnsyncedTime())
                .packageFilesSyncedInPercentage(from.packageFilesSyncedInPercentage())
                .packageFilesVerifiedInPercentage(from.packageFilesVerifiedInPercentage());
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesCount(final Integer packageFilesCount) {
        this.packageFilesCount = packageFilesCount;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesChecksumTotalCount(final Integer packageFilesChecksumTotalCount) {
        this.packageFilesChecksumTotalCount = packageFilesChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesChecksummedCount(final Integer packageFilesChecksummedCount) {
        this.packageFilesChecksummedCount = packageFilesChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesChecksumFailedCount(final Integer packageFilesChecksumFailedCount) {
        this.packageFilesChecksumFailedCount = packageFilesChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesSyncedCount(final Integer packageFilesSyncedCount) {
        this.packageFilesSyncedCount = packageFilesSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesFailedCount(final Integer packageFilesFailedCount) {
        this.packageFilesFailedCount = packageFilesFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesRegistryCount(final Integer packageFilesRegistryCount) {
        this.packageFilesRegistryCount = packageFilesRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesVerificationTotalCount(final Integer packageFilesVerificationTotalCount) {
        this.packageFilesVerificationTotalCount = packageFilesVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesVerifiedCount(final Integer packageFilesVerifiedCount) {
        this.packageFilesVerifiedCount = packageFilesVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesVerificationFailedCount(final Integer packageFilesVerificationFailedCount) {
        this.packageFilesVerificationFailedCount = packageFilesVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesOldestUnsyncedTime(final Integer packageFilesOldestUnsyncedTime) {
        this.packageFilesOldestUnsyncedTime = packageFilesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesSyncedInPercentage(final String packageFilesSyncedInPercentage) {
        this.packageFilesSyncedInPercentage = packageFilesSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesVerifiedInPercentage(final String packageFilesVerifiedInPercentage) {
        this.packageFilesVerifiedInPercentage = packageFilesVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusPackage build() {
        return new GitLabGeoSiteStatusPackage(packageFilesCount, packageFilesChecksumTotalCount, packageFilesChecksummedCount, packageFilesChecksumFailedCount, packageFilesSyncedCount, packageFilesFailedCount, packageFilesRegistryCount, packageFilesVerificationTotalCount, packageFilesVerifiedCount, packageFilesVerificationFailedCount, packageFilesOldestUnsyncedTime, packageFilesSyncedInPercentage, packageFilesVerifiedInPercentage);
    }
}
