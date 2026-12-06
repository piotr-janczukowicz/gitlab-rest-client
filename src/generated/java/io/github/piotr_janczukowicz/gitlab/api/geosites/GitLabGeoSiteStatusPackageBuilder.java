package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusPackageBuilder {

    private String packageFilesCount;
    private String packageFilesChecksumTotalCount;
    private String packageFilesChecksummedCount;
    private String packageFilesChecksumFailedCount;
    private String packageFilesSyncedCount;
    private String packageFilesFailedCount;
    private String packageFilesRegistryCount;
    private String packageFilesVerificationTotalCount;
    private String packageFilesVerifiedCount;
    private String packageFilesVerificationFailedCount;
    private String packageFilesOldestUnsyncedTime;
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

    public GitLabGeoSiteStatusPackageBuilder packageFilesCount(final String packageFilesCount) {
        this.packageFilesCount = packageFilesCount;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesChecksumTotalCount(final String packageFilesChecksumTotalCount) {
        this.packageFilesChecksumTotalCount = packageFilesChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesChecksummedCount(final String packageFilesChecksummedCount) {
        this.packageFilesChecksummedCount = packageFilesChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesChecksumFailedCount(final String packageFilesChecksumFailedCount) {
        this.packageFilesChecksumFailedCount = packageFilesChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesSyncedCount(final String packageFilesSyncedCount) {
        this.packageFilesSyncedCount = packageFilesSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesFailedCount(final String packageFilesFailedCount) {
        this.packageFilesFailedCount = packageFilesFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesRegistryCount(final String packageFilesRegistryCount) {
        this.packageFilesRegistryCount = packageFilesRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesVerificationTotalCount(final String packageFilesVerificationTotalCount) {
        this.packageFilesVerificationTotalCount = packageFilesVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesVerifiedCount(final String packageFilesVerifiedCount) {
        this.packageFilesVerifiedCount = packageFilesVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesVerificationFailedCount(final String packageFilesVerificationFailedCount) {
        this.packageFilesVerificationFailedCount = packageFilesVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackageBuilder packageFilesOldestUnsyncedTime(final String packageFilesOldestUnsyncedTime) {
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
