package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusPackageBuilder {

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

    private GitLabGeoNodeStatusPackageBuilder() {}

    public static GitLabGeoNodeStatusPackageBuilder builder() {
        return new GitLabGeoNodeStatusPackageBuilder();
    }

    public static GitLabGeoNodeStatusPackageBuilder builder(final GitLabGeoNodeStatusPackage from) {
        return new GitLabGeoNodeStatusPackageBuilder()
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

    public GitLabGeoNodeStatusPackageBuilder packageFilesCount(final String packageFilesCount) {
        this.packageFilesCount = packageFilesCount;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesChecksumTotalCount(final String packageFilesChecksumTotalCount) {
        this.packageFilesChecksumTotalCount = packageFilesChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesChecksummedCount(final String packageFilesChecksummedCount) {
        this.packageFilesChecksummedCount = packageFilesChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesChecksumFailedCount(final String packageFilesChecksumFailedCount) {
        this.packageFilesChecksumFailedCount = packageFilesChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesSyncedCount(final String packageFilesSyncedCount) {
        this.packageFilesSyncedCount = packageFilesSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesFailedCount(final String packageFilesFailedCount) {
        this.packageFilesFailedCount = packageFilesFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesRegistryCount(final String packageFilesRegistryCount) {
        this.packageFilesRegistryCount = packageFilesRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesVerificationTotalCount(final String packageFilesVerificationTotalCount) {
        this.packageFilesVerificationTotalCount = packageFilesVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesVerifiedCount(final String packageFilesVerifiedCount) {
        this.packageFilesVerifiedCount = packageFilesVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesVerificationFailedCount(final String packageFilesVerificationFailedCount) {
        this.packageFilesVerificationFailedCount = packageFilesVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesOldestUnsyncedTime(final String packageFilesOldestUnsyncedTime) {
        this.packageFilesOldestUnsyncedTime = packageFilesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesSyncedInPercentage(final String packageFilesSyncedInPercentage) {
        this.packageFilesSyncedInPercentage = packageFilesSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesVerifiedInPercentage(final String packageFilesVerifiedInPercentage) {
        this.packageFilesVerifiedInPercentage = packageFilesVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusPackage build() {
        return new GitLabGeoNodeStatusPackage(packageFilesCount, packageFilesChecksumTotalCount, packageFilesChecksummedCount, packageFilesChecksumFailedCount, packageFilesSyncedCount, packageFilesFailedCount, packageFilesRegistryCount, packageFilesVerificationTotalCount, packageFilesVerifiedCount, packageFilesVerificationFailedCount, packageFilesOldestUnsyncedTime, packageFilesSyncedInPercentage, packageFilesVerifiedInPercentage);
    }
}
