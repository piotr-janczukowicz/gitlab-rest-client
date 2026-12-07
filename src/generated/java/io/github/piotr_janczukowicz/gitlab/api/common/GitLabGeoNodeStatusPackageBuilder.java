package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusPackageBuilder {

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

    public GitLabGeoNodeStatusPackageBuilder packageFilesCount(final Integer packageFilesCount) {
        this.packageFilesCount = packageFilesCount;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesChecksumTotalCount(final Integer packageFilesChecksumTotalCount) {
        this.packageFilesChecksumTotalCount = packageFilesChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesChecksummedCount(final Integer packageFilesChecksummedCount) {
        this.packageFilesChecksummedCount = packageFilesChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesChecksumFailedCount(final Integer packageFilesChecksumFailedCount) {
        this.packageFilesChecksumFailedCount = packageFilesChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesSyncedCount(final Integer packageFilesSyncedCount) {
        this.packageFilesSyncedCount = packageFilesSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesFailedCount(final Integer packageFilesFailedCount) {
        this.packageFilesFailedCount = packageFilesFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesRegistryCount(final Integer packageFilesRegistryCount) {
        this.packageFilesRegistryCount = packageFilesRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesVerificationTotalCount(final Integer packageFilesVerificationTotalCount) {
        this.packageFilesVerificationTotalCount = packageFilesVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesVerifiedCount(final Integer packageFilesVerifiedCount) {
        this.packageFilesVerifiedCount = packageFilesVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesVerificationFailedCount(final Integer packageFilesVerificationFailedCount) {
        this.packageFilesVerificationFailedCount = packageFilesVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackageBuilder packageFilesOldestUnsyncedTime(final Integer packageFilesOldestUnsyncedTime) {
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
