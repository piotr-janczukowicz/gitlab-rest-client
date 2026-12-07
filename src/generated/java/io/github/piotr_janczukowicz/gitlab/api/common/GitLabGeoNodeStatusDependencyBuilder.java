package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusDependencyBuilder {

    private Integer dependencyListExportPartUploadsCount;
    private Integer dependencyListExportPartUploadsChecksumTotalCount;
    private Integer dependencyListExportPartUploadsChecksummedCount;
    private Integer dependencyListExportPartUploadsChecksumFailedCount;
    private Integer dependencyListExportPartUploadsSyncedCount;
    private Integer dependencyListExportPartUploadsFailedCount;
    private Integer dependencyListExportPartUploadsRegistryCount;
    private Integer dependencyListExportPartUploadsVerificationTotalCount;
    private Integer dependencyListExportPartUploadsVerifiedCount;
    private Integer dependencyListExportPartUploadsVerificationFailedCount;
    private Integer dependencyListExportPartUploadsOldestUnsyncedTime;
    private Integer dependencyListExportUploadsCount;
    private Integer dependencyListExportUploadsChecksumTotalCount;
    private Integer dependencyListExportUploadsChecksummedCount;
    private Integer dependencyListExportUploadsChecksumFailedCount;
    private Integer dependencyListExportUploadsSyncedCount;
    private Integer dependencyListExportUploadsFailedCount;
    private Integer dependencyListExportUploadsRegistryCount;
    private Integer dependencyListExportUploadsVerificationTotalCount;
    private Integer dependencyListExportUploadsVerifiedCount;
    private Integer dependencyListExportUploadsVerificationFailedCount;
    private Integer dependencyListExportUploadsOldestUnsyncedTime;
    private Integer dependencyProxyBlobsCount;
    private Integer dependencyProxyBlobsChecksumTotalCount;
    private Integer dependencyProxyBlobsChecksummedCount;
    private Integer dependencyProxyBlobsChecksumFailedCount;
    private Integer dependencyProxyBlobsSyncedCount;
    private Integer dependencyProxyBlobsFailedCount;
    private Integer dependencyProxyBlobsRegistryCount;
    private Integer dependencyProxyBlobsVerificationTotalCount;
    private Integer dependencyProxyBlobsVerifiedCount;
    private Integer dependencyProxyBlobsVerificationFailedCount;
    private Integer dependencyProxyBlobsOldestUnsyncedTime;
    private Integer dependencyProxyManifestsCount;
    private Integer dependencyProxyManifestsChecksumTotalCount;
    private Integer dependencyProxyManifestsChecksummedCount;
    private Integer dependencyProxyManifestsChecksumFailedCount;
    private Integer dependencyProxyManifestsSyncedCount;
    private Integer dependencyProxyManifestsFailedCount;
    private Integer dependencyProxyManifestsRegistryCount;
    private Integer dependencyProxyManifestsVerificationTotalCount;
    private Integer dependencyProxyManifestsVerifiedCount;
    private Integer dependencyProxyManifestsVerificationFailedCount;
    private Integer dependencyProxyManifestsOldestUnsyncedTime;
    private String dependencyListExportPartUploadsSyncedInPercentage;
    private String dependencyListExportPartUploadsVerifiedInPercentage;
    private String dependencyListExportUploadsSyncedInPercentage;
    private String dependencyListExportUploadsVerifiedInPercentage;
    private String dependencyProxyBlobsSyncedInPercentage;
    private String dependencyProxyBlobsVerifiedInPercentage;
    private String dependencyProxyManifestsSyncedInPercentage;
    private String dependencyProxyManifestsVerifiedInPercentage;

    private GitLabGeoNodeStatusDependencyBuilder() {}

    public static GitLabGeoNodeStatusDependencyBuilder builder() {
        return new GitLabGeoNodeStatusDependencyBuilder();
    }

    public static GitLabGeoNodeStatusDependencyBuilder builder(final GitLabGeoNodeStatusDependency from) {
        return new GitLabGeoNodeStatusDependencyBuilder()
                .dependencyListExportPartUploadsCount(from.dependencyListExportPartUploadsCount())
                .dependencyListExportPartUploadsChecksumTotalCount(from.dependencyListExportPartUploadsChecksumTotalCount())
                .dependencyListExportPartUploadsChecksummedCount(from.dependencyListExportPartUploadsChecksummedCount())
                .dependencyListExportPartUploadsChecksumFailedCount(from.dependencyListExportPartUploadsChecksumFailedCount())
                .dependencyListExportPartUploadsSyncedCount(from.dependencyListExportPartUploadsSyncedCount())
                .dependencyListExportPartUploadsFailedCount(from.dependencyListExportPartUploadsFailedCount())
                .dependencyListExportPartUploadsRegistryCount(from.dependencyListExportPartUploadsRegistryCount())
                .dependencyListExportPartUploadsVerificationTotalCount(from.dependencyListExportPartUploadsVerificationTotalCount())
                .dependencyListExportPartUploadsVerifiedCount(from.dependencyListExportPartUploadsVerifiedCount())
                .dependencyListExportPartUploadsVerificationFailedCount(from.dependencyListExportPartUploadsVerificationFailedCount())
                .dependencyListExportPartUploadsOldestUnsyncedTime(from.dependencyListExportPartUploadsOldestUnsyncedTime())
                .dependencyListExportUploadsCount(from.dependencyListExportUploadsCount())
                .dependencyListExportUploadsChecksumTotalCount(from.dependencyListExportUploadsChecksumTotalCount())
                .dependencyListExportUploadsChecksummedCount(from.dependencyListExportUploadsChecksummedCount())
                .dependencyListExportUploadsChecksumFailedCount(from.dependencyListExportUploadsChecksumFailedCount())
                .dependencyListExportUploadsSyncedCount(from.dependencyListExportUploadsSyncedCount())
                .dependencyListExportUploadsFailedCount(from.dependencyListExportUploadsFailedCount())
                .dependencyListExportUploadsRegistryCount(from.dependencyListExportUploadsRegistryCount())
                .dependencyListExportUploadsVerificationTotalCount(from.dependencyListExportUploadsVerificationTotalCount())
                .dependencyListExportUploadsVerifiedCount(from.dependencyListExportUploadsVerifiedCount())
                .dependencyListExportUploadsVerificationFailedCount(from.dependencyListExportUploadsVerificationFailedCount())
                .dependencyListExportUploadsOldestUnsyncedTime(from.dependencyListExportUploadsOldestUnsyncedTime())
                .dependencyProxyBlobsCount(from.dependencyProxyBlobsCount())
                .dependencyProxyBlobsChecksumTotalCount(from.dependencyProxyBlobsChecksumTotalCount())
                .dependencyProxyBlobsChecksummedCount(from.dependencyProxyBlobsChecksummedCount())
                .dependencyProxyBlobsChecksumFailedCount(from.dependencyProxyBlobsChecksumFailedCount())
                .dependencyProxyBlobsSyncedCount(from.dependencyProxyBlobsSyncedCount())
                .dependencyProxyBlobsFailedCount(from.dependencyProxyBlobsFailedCount())
                .dependencyProxyBlobsRegistryCount(from.dependencyProxyBlobsRegistryCount())
                .dependencyProxyBlobsVerificationTotalCount(from.dependencyProxyBlobsVerificationTotalCount())
                .dependencyProxyBlobsVerifiedCount(from.dependencyProxyBlobsVerifiedCount())
                .dependencyProxyBlobsVerificationFailedCount(from.dependencyProxyBlobsVerificationFailedCount())
                .dependencyProxyBlobsOldestUnsyncedTime(from.dependencyProxyBlobsOldestUnsyncedTime())
                .dependencyProxyManifestsCount(from.dependencyProxyManifestsCount())
                .dependencyProxyManifestsChecksumTotalCount(from.dependencyProxyManifestsChecksumTotalCount())
                .dependencyProxyManifestsChecksummedCount(from.dependencyProxyManifestsChecksummedCount())
                .dependencyProxyManifestsChecksumFailedCount(from.dependencyProxyManifestsChecksumFailedCount())
                .dependencyProxyManifestsSyncedCount(from.dependencyProxyManifestsSyncedCount())
                .dependencyProxyManifestsFailedCount(from.dependencyProxyManifestsFailedCount())
                .dependencyProxyManifestsRegistryCount(from.dependencyProxyManifestsRegistryCount())
                .dependencyProxyManifestsVerificationTotalCount(from.dependencyProxyManifestsVerificationTotalCount())
                .dependencyProxyManifestsVerifiedCount(from.dependencyProxyManifestsVerifiedCount())
                .dependencyProxyManifestsVerificationFailedCount(from.dependencyProxyManifestsVerificationFailedCount())
                .dependencyProxyManifestsOldestUnsyncedTime(from.dependencyProxyManifestsOldestUnsyncedTime())
                .dependencyListExportPartUploadsSyncedInPercentage(from.dependencyListExportPartUploadsSyncedInPercentage())
                .dependencyListExportPartUploadsVerifiedInPercentage(from.dependencyListExportPartUploadsVerifiedInPercentage())
                .dependencyListExportUploadsSyncedInPercentage(from.dependencyListExportUploadsSyncedInPercentage())
                .dependencyListExportUploadsVerifiedInPercentage(from.dependencyListExportUploadsVerifiedInPercentage())
                .dependencyProxyBlobsSyncedInPercentage(from.dependencyProxyBlobsSyncedInPercentage())
                .dependencyProxyBlobsVerifiedInPercentage(from.dependencyProxyBlobsVerifiedInPercentage())
                .dependencyProxyManifestsSyncedInPercentage(from.dependencyProxyManifestsSyncedInPercentage())
                .dependencyProxyManifestsVerifiedInPercentage(from.dependencyProxyManifestsVerifiedInPercentage());
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportPartUploadsCount(final Integer dependencyListExportPartUploadsCount) {
        this.dependencyListExportPartUploadsCount = dependencyListExportPartUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportPartUploadsChecksumTotalCount(final Integer dependencyListExportPartUploadsChecksumTotalCount) {
        this.dependencyListExportPartUploadsChecksumTotalCount = dependencyListExportPartUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportPartUploadsChecksummedCount(final Integer dependencyListExportPartUploadsChecksummedCount) {
        this.dependencyListExportPartUploadsChecksummedCount = dependencyListExportPartUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportPartUploadsChecksumFailedCount(final Integer dependencyListExportPartUploadsChecksumFailedCount) {
        this.dependencyListExportPartUploadsChecksumFailedCount = dependencyListExportPartUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportPartUploadsSyncedCount(final Integer dependencyListExportPartUploadsSyncedCount) {
        this.dependencyListExportPartUploadsSyncedCount = dependencyListExportPartUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportPartUploadsFailedCount(final Integer dependencyListExportPartUploadsFailedCount) {
        this.dependencyListExportPartUploadsFailedCount = dependencyListExportPartUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportPartUploadsRegistryCount(final Integer dependencyListExportPartUploadsRegistryCount) {
        this.dependencyListExportPartUploadsRegistryCount = dependencyListExportPartUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportPartUploadsVerificationTotalCount(final Integer dependencyListExportPartUploadsVerificationTotalCount) {
        this.dependencyListExportPartUploadsVerificationTotalCount = dependencyListExportPartUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportPartUploadsVerifiedCount(final Integer dependencyListExportPartUploadsVerifiedCount) {
        this.dependencyListExportPartUploadsVerifiedCount = dependencyListExportPartUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportPartUploadsVerificationFailedCount(final Integer dependencyListExportPartUploadsVerificationFailedCount) {
        this.dependencyListExportPartUploadsVerificationFailedCount = dependencyListExportPartUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportPartUploadsOldestUnsyncedTime(final Integer dependencyListExportPartUploadsOldestUnsyncedTime) {
        this.dependencyListExportPartUploadsOldestUnsyncedTime = dependencyListExportPartUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportUploadsCount(final Integer dependencyListExportUploadsCount) {
        this.dependencyListExportUploadsCount = dependencyListExportUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportUploadsChecksumTotalCount(final Integer dependencyListExportUploadsChecksumTotalCount) {
        this.dependencyListExportUploadsChecksumTotalCount = dependencyListExportUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportUploadsChecksummedCount(final Integer dependencyListExportUploadsChecksummedCount) {
        this.dependencyListExportUploadsChecksummedCount = dependencyListExportUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportUploadsChecksumFailedCount(final Integer dependencyListExportUploadsChecksumFailedCount) {
        this.dependencyListExportUploadsChecksumFailedCount = dependencyListExportUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportUploadsSyncedCount(final Integer dependencyListExportUploadsSyncedCount) {
        this.dependencyListExportUploadsSyncedCount = dependencyListExportUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportUploadsFailedCount(final Integer dependencyListExportUploadsFailedCount) {
        this.dependencyListExportUploadsFailedCount = dependencyListExportUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportUploadsRegistryCount(final Integer dependencyListExportUploadsRegistryCount) {
        this.dependencyListExportUploadsRegistryCount = dependencyListExportUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportUploadsVerificationTotalCount(final Integer dependencyListExportUploadsVerificationTotalCount) {
        this.dependencyListExportUploadsVerificationTotalCount = dependencyListExportUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportUploadsVerifiedCount(final Integer dependencyListExportUploadsVerifiedCount) {
        this.dependencyListExportUploadsVerifiedCount = dependencyListExportUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportUploadsVerificationFailedCount(final Integer dependencyListExportUploadsVerificationFailedCount) {
        this.dependencyListExportUploadsVerificationFailedCount = dependencyListExportUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportUploadsOldestUnsyncedTime(final Integer dependencyListExportUploadsOldestUnsyncedTime) {
        this.dependencyListExportUploadsOldestUnsyncedTime = dependencyListExportUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyBlobsCount(final Integer dependencyProxyBlobsCount) {
        this.dependencyProxyBlobsCount = dependencyProxyBlobsCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyBlobsChecksumTotalCount(final Integer dependencyProxyBlobsChecksumTotalCount) {
        this.dependencyProxyBlobsChecksumTotalCount = dependencyProxyBlobsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyBlobsChecksummedCount(final Integer dependencyProxyBlobsChecksummedCount) {
        this.dependencyProxyBlobsChecksummedCount = dependencyProxyBlobsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyBlobsChecksumFailedCount(final Integer dependencyProxyBlobsChecksumFailedCount) {
        this.dependencyProxyBlobsChecksumFailedCount = dependencyProxyBlobsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyBlobsSyncedCount(final Integer dependencyProxyBlobsSyncedCount) {
        this.dependencyProxyBlobsSyncedCount = dependencyProxyBlobsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyBlobsFailedCount(final Integer dependencyProxyBlobsFailedCount) {
        this.dependencyProxyBlobsFailedCount = dependencyProxyBlobsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyBlobsRegistryCount(final Integer dependencyProxyBlobsRegistryCount) {
        this.dependencyProxyBlobsRegistryCount = dependencyProxyBlobsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyBlobsVerificationTotalCount(final Integer dependencyProxyBlobsVerificationTotalCount) {
        this.dependencyProxyBlobsVerificationTotalCount = dependencyProxyBlobsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyBlobsVerifiedCount(final Integer dependencyProxyBlobsVerifiedCount) {
        this.dependencyProxyBlobsVerifiedCount = dependencyProxyBlobsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyBlobsVerificationFailedCount(final Integer dependencyProxyBlobsVerificationFailedCount) {
        this.dependencyProxyBlobsVerificationFailedCount = dependencyProxyBlobsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyBlobsOldestUnsyncedTime(final Integer dependencyProxyBlobsOldestUnsyncedTime) {
        this.dependencyProxyBlobsOldestUnsyncedTime = dependencyProxyBlobsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyManifestsCount(final Integer dependencyProxyManifestsCount) {
        this.dependencyProxyManifestsCount = dependencyProxyManifestsCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyManifestsChecksumTotalCount(final Integer dependencyProxyManifestsChecksumTotalCount) {
        this.dependencyProxyManifestsChecksumTotalCount = dependencyProxyManifestsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyManifestsChecksummedCount(final Integer dependencyProxyManifestsChecksummedCount) {
        this.dependencyProxyManifestsChecksummedCount = dependencyProxyManifestsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyManifestsChecksumFailedCount(final Integer dependencyProxyManifestsChecksumFailedCount) {
        this.dependencyProxyManifestsChecksumFailedCount = dependencyProxyManifestsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyManifestsSyncedCount(final Integer dependencyProxyManifestsSyncedCount) {
        this.dependencyProxyManifestsSyncedCount = dependencyProxyManifestsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyManifestsFailedCount(final Integer dependencyProxyManifestsFailedCount) {
        this.dependencyProxyManifestsFailedCount = dependencyProxyManifestsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyManifestsRegistryCount(final Integer dependencyProxyManifestsRegistryCount) {
        this.dependencyProxyManifestsRegistryCount = dependencyProxyManifestsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyManifestsVerificationTotalCount(final Integer dependencyProxyManifestsVerificationTotalCount) {
        this.dependencyProxyManifestsVerificationTotalCount = dependencyProxyManifestsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyManifestsVerifiedCount(final Integer dependencyProxyManifestsVerifiedCount) {
        this.dependencyProxyManifestsVerifiedCount = dependencyProxyManifestsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyManifestsVerificationFailedCount(final Integer dependencyProxyManifestsVerificationFailedCount) {
        this.dependencyProxyManifestsVerificationFailedCount = dependencyProxyManifestsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyManifestsOldestUnsyncedTime(final Integer dependencyProxyManifestsOldestUnsyncedTime) {
        this.dependencyProxyManifestsOldestUnsyncedTime = dependencyProxyManifestsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportPartUploadsSyncedInPercentage(final String dependencyListExportPartUploadsSyncedInPercentage) {
        this.dependencyListExportPartUploadsSyncedInPercentage = dependencyListExportPartUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportPartUploadsVerifiedInPercentage(final String dependencyListExportPartUploadsVerifiedInPercentage) {
        this.dependencyListExportPartUploadsVerifiedInPercentage = dependencyListExportPartUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportUploadsSyncedInPercentage(final String dependencyListExportUploadsSyncedInPercentage) {
        this.dependencyListExportUploadsSyncedInPercentage = dependencyListExportUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyListExportUploadsVerifiedInPercentage(final String dependencyListExportUploadsVerifiedInPercentage) {
        this.dependencyListExportUploadsVerifiedInPercentage = dependencyListExportUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyBlobsSyncedInPercentage(final String dependencyProxyBlobsSyncedInPercentage) {
        this.dependencyProxyBlobsSyncedInPercentage = dependencyProxyBlobsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyBlobsVerifiedInPercentage(final String dependencyProxyBlobsVerifiedInPercentage) {
        this.dependencyProxyBlobsVerifiedInPercentage = dependencyProxyBlobsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyManifestsSyncedInPercentage(final String dependencyProxyManifestsSyncedInPercentage) {
        this.dependencyProxyManifestsSyncedInPercentage = dependencyProxyManifestsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusDependencyBuilder dependencyProxyManifestsVerifiedInPercentage(final String dependencyProxyManifestsVerifiedInPercentage) {
        this.dependencyProxyManifestsVerifiedInPercentage = dependencyProxyManifestsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusDependency build() {
        return new GitLabGeoNodeStatusDependency(dependencyListExportPartUploadsCount, dependencyListExportPartUploadsChecksumTotalCount, dependencyListExportPartUploadsChecksummedCount, dependencyListExportPartUploadsChecksumFailedCount, dependencyListExportPartUploadsSyncedCount, dependencyListExportPartUploadsFailedCount, dependencyListExportPartUploadsRegistryCount, dependencyListExportPartUploadsVerificationTotalCount, dependencyListExportPartUploadsVerifiedCount, dependencyListExportPartUploadsVerificationFailedCount, dependencyListExportPartUploadsOldestUnsyncedTime, dependencyListExportUploadsCount, dependencyListExportUploadsChecksumTotalCount, dependencyListExportUploadsChecksummedCount, dependencyListExportUploadsChecksumFailedCount, dependencyListExportUploadsSyncedCount, dependencyListExportUploadsFailedCount, dependencyListExportUploadsRegistryCount, dependencyListExportUploadsVerificationTotalCount, dependencyListExportUploadsVerifiedCount, dependencyListExportUploadsVerificationFailedCount, dependencyListExportUploadsOldestUnsyncedTime, dependencyProxyBlobsCount, dependencyProxyBlobsChecksumTotalCount, dependencyProxyBlobsChecksummedCount, dependencyProxyBlobsChecksumFailedCount, dependencyProxyBlobsSyncedCount, dependencyProxyBlobsFailedCount, dependencyProxyBlobsRegistryCount, dependencyProxyBlobsVerificationTotalCount, dependencyProxyBlobsVerifiedCount, dependencyProxyBlobsVerificationFailedCount, dependencyProxyBlobsOldestUnsyncedTime, dependencyProxyManifestsCount, dependencyProxyManifestsChecksumTotalCount, dependencyProxyManifestsChecksummedCount, dependencyProxyManifestsChecksumFailedCount, dependencyProxyManifestsSyncedCount, dependencyProxyManifestsFailedCount, dependencyProxyManifestsRegistryCount, dependencyProxyManifestsVerificationTotalCount, dependencyProxyManifestsVerifiedCount, dependencyProxyManifestsVerificationFailedCount, dependencyProxyManifestsOldestUnsyncedTime, dependencyListExportPartUploadsSyncedInPercentage, dependencyListExportPartUploadsVerifiedInPercentage, dependencyListExportUploadsSyncedInPercentage, dependencyListExportUploadsVerifiedInPercentage, dependencyProxyBlobsSyncedInPercentage, dependencyProxyBlobsVerifiedInPercentage, dependencyProxyManifestsSyncedInPercentage, dependencyProxyManifestsVerifiedInPercentage);
    }
}
