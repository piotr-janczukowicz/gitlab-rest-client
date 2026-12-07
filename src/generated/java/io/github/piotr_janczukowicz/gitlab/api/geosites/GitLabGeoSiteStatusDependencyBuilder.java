package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusDependencyBuilder {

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

    private GitLabGeoSiteStatusDependencyBuilder() {}

    public static GitLabGeoSiteStatusDependencyBuilder builder() {
        return new GitLabGeoSiteStatusDependencyBuilder();
    }

    public static GitLabGeoSiteStatusDependencyBuilder builder(final GitLabGeoSiteStatusDependency from) {
        return new GitLabGeoSiteStatusDependencyBuilder()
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

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportPartUploadsCount(final Integer dependencyListExportPartUploadsCount) {
        this.dependencyListExportPartUploadsCount = dependencyListExportPartUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportPartUploadsChecksumTotalCount(final Integer dependencyListExportPartUploadsChecksumTotalCount) {
        this.dependencyListExportPartUploadsChecksumTotalCount = dependencyListExportPartUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportPartUploadsChecksummedCount(final Integer dependencyListExportPartUploadsChecksummedCount) {
        this.dependencyListExportPartUploadsChecksummedCount = dependencyListExportPartUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportPartUploadsChecksumFailedCount(final Integer dependencyListExportPartUploadsChecksumFailedCount) {
        this.dependencyListExportPartUploadsChecksumFailedCount = dependencyListExportPartUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportPartUploadsSyncedCount(final Integer dependencyListExportPartUploadsSyncedCount) {
        this.dependencyListExportPartUploadsSyncedCount = dependencyListExportPartUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportPartUploadsFailedCount(final Integer dependencyListExportPartUploadsFailedCount) {
        this.dependencyListExportPartUploadsFailedCount = dependencyListExportPartUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportPartUploadsRegistryCount(final Integer dependencyListExportPartUploadsRegistryCount) {
        this.dependencyListExportPartUploadsRegistryCount = dependencyListExportPartUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportPartUploadsVerificationTotalCount(final Integer dependencyListExportPartUploadsVerificationTotalCount) {
        this.dependencyListExportPartUploadsVerificationTotalCount = dependencyListExportPartUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportPartUploadsVerifiedCount(final Integer dependencyListExportPartUploadsVerifiedCount) {
        this.dependencyListExportPartUploadsVerifiedCount = dependencyListExportPartUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportPartUploadsVerificationFailedCount(final Integer dependencyListExportPartUploadsVerificationFailedCount) {
        this.dependencyListExportPartUploadsVerificationFailedCount = dependencyListExportPartUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportPartUploadsOldestUnsyncedTime(final Integer dependencyListExportPartUploadsOldestUnsyncedTime) {
        this.dependencyListExportPartUploadsOldestUnsyncedTime = dependencyListExportPartUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportUploadsCount(final Integer dependencyListExportUploadsCount) {
        this.dependencyListExportUploadsCount = dependencyListExportUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportUploadsChecksumTotalCount(final Integer dependencyListExportUploadsChecksumTotalCount) {
        this.dependencyListExportUploadsChecksumTotalCount = dependencyListExportUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportUploadsChecksummedCount(final Integer dependencyListExportUploadsChecksummedCount) {
        this.dependencyListExportUploadsChecksummedCount = dependencyListExportUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportUploadsChecksumFailedCount(final Integer dependencyListExportUploadsChecksumFailedCount) {
        this.dependencyListExportUploadsChecksumFailedCount = dependencyListExportUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportUploadsSyncedCount(final Integer dependencyListExportUploadsSyncedCount) {
        this.dependencyListExportUploadsSyncedCount = dependencyListExportUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportUploadsFailedCount(final Integer dependencyListExportUploadsFailedCount) {
        this.dependencyListExportUploadsFailedCount = dependencyListExportUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportUploadsRegistryCount(final Integer dependencyListExportUploadsRegistryCount) {
        this.dependencyListExportUploadsRegistryCount = dependencyListExportUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportUploadsVerificationTotalCount(final Integer dependencyListExportUploadsVerificationTotalCount) {
        this.dependencyListExportUploadsVerificationTotalCount = dependencyListExportUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportUploadsVerifiedCount(final Integer dependencyListExportUploadsVerifiedCount) {
        this.dependencyListExportUploadsVerifiedCount = dependencyListExportUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportUploadsVerificationFailedCount(final Integer dependencyListExportUploadsVerificationFailedCount) {
        this.dependencyListExportUploadsVerificationFailedCount = dependencyListExportUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportUploadsOldestUnsyncedTime(final Integer dependencyListExportUploadsOldestUnsyncedTime) {
        this.dependencyListExportUploadsOldestUnsyncedTime = dependencyListExportUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyBlobsCount(final Integer dependencyProxyBlobsCount) {
        this.dependencyProxyBlobsCount = dependencyProxyBlobsCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyBlobsChecksumTotalCount(final Integer dependencyProxyBlobsChecksumTotalCount) {
        this.dependencyProxyBlobsChecksumTotalCount = dependencyProxyBlobsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyBlobsChecksummedCount(final Integer dependencyProxyBlobsChecksummedCount) {
        this.dependencyProxyBlobsChecksummedCount = dependencyProxyBlobsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyBlobsChecksumFailedCount(final Integer dependencyProxyBlobsChecksumFailedCount) {
        this.dependencyProxyBlobsChecksumFailedCount = dependencyProxyBlobsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyBlobsSyncedCount(final Integer dependencyProxyBlobsSyncedCount) {
        this.dependencyProxyBlobsSyncedCount = dependencyProxyBlobsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyBlobsFailedCount(final Integer dependencyProxyBlobsFailedCount) {
        this.dependencyProxyBlobsFailedCount = dependencyProxyBlobsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyBlobsRegistryCount(final Integer dependencyProxyBlobsRegistryCount) {
        this.dependencyProxyBlobsRegistryCount = dependencyProxyBlobsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyBlobsVerificationTotalCount(final Integer dependencyProxyBlobsVerificationTotalCount) {
        this.dependencyProxyBlobsVerificationTotalCount = dependencyProxyBlobsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyBlobsVerifiedCount(final Integer dependencyProxyBlobsVerifiedCount) {
        this.dependencyProxyBlobsVerifiedCount = dependencyProxyBlobsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyBlobsVerificationFailedCount(final Integer dependencyProxyBlobsVerificationFailedCount) {
        this.dependencyProxyBlobsVerificationFailedCount = dependencyProxyBlobsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyBlobsOldestUnsyncedTime(final Integer dependencyProxyBlobsOldestUnsyncedTime) {
        this.dependencyProxyBlobsOldestUnsyncedTime = dependencyProxyBlobsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyManifestsCount(final Integer dependencyProxyManifestsCount) {
        this.dependencyProxyManifestsCount = dependencyProxyManifestsCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyManifestsChecksumTotalCount(final Integer dependencyProxyManifestsChecksumTotalCount) {
        this.dependencyProxyManifestsChecksumTotalCount = dependencyProxyManifestsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyManifestsChecksummedCount(final Integer dependencyProxyManifestsChecksummedCount) {
        this.dependencyProxyManifestsChecksummedCount = dependencyProxyManifestsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyManifestsChecksumFailedCount(final Integer dependencyProxyManifestsChecksumFailedCount) {
        this.dependencyProxyManifestsChecksumFailedCount = dependencyProxyManifestsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyManifestsSyncedCount(final Integer dependencyProxyManifestsSyncedCount) {
        this.dependencyProxyManifestsSyncedCount = dependencyProxyManifestsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyManifestsFailedCount(final Integer dependencyProxyManifestsFailedCount) {
        this.dependencyProxyManifestsFailedCount = dependencyProxyManifestsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyManifestsRegistryCount(final Integer dependencyProxyManifestsRegistryCount) {
        this.dependencyProxyManifestsRegistryCount = dependencyProxyManifestsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyManifestsVerificationTotalCount(final Integer dependencyProxyManifestsVerificationTotalCount) {
        this.dependencyProxyManifestsVerificationTotalCount = dependencyProxyManifestsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyManifestsVerifiedCount(final Integer dependencyProxyManifestsVerifiedCount) {
        this.dependencyProxyManifestsVerifiedCount = dependencyProxyManifestsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyManifestsVerificationFailedCount(final Integer dependencyProxyManifestsVerificationFailedCount) {
        this.dependencyProxyManifestsVerificationFailedCount = dependencyProxyManifestsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyManifestsOldestUnsyncedTime(final Integer dependencyProxyManifestsOldestUnsyncedTime) {
        this.dependencyProxyManifestsOldestUnsyncedTime = dependencyProxyManifestsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportPartUploadsSyncedInPercentage(final String dependencyListExportPartUploadsSyncedInPercentage) {
        this.dependencyListExportPartUploadsSyncedInPercentage = dependencyListExportPartUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportPartUploadsVerifiedInPercentage(final String dependencyListExportPartUploadsVerifiedInPercentage) {
        this.dependencyListExportPartUploadsVerifiedInPercentage = dependencyListExportPartUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportUploadsSyncedInPercentage(final String dependencyListExportUploadsSyncedInPercentage) {
        this.dependencyListExportUploadsSyncedInPercentage = dependencyListExportUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyListExportUploadsVerifiedInPercentage(final String dependencyListExportUploadsVerifiedInPercentage) {
        this.dependencyListExportUploadsVerifiedInPercentage = dependencyListExportUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyBlobsSyncedInPercentage(final String dependencyProxyBlobsSyncedInPercentage) {
        this.dependencyProxyBlobsSyncedInPercentage = dependencyProxyBlobsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyBlobsVerifiedInPercentage(final String dependencyProxyBlobsVerifiedInPercentage) {
        this.dependencyProxyBlobsVerifiedInPercentage = dependencyProxyBlobsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyManifestsSyncedInPercentage(final String dependencyProxyManifestsSyncedInPercentage) {
        this.dependencyProxyManifestsSyncedInPercentage = dependencyProxyManifestsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusDependencyBuilder dependencyProxyManifestsVerifiedInPercentage(final String dependencyProxyManifestsVerifiedInPercentage) {
        this.dependencyProxyManifestsVerifiedInPercentage = dependencyProxyManifestsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusDependency build() {
        return new GitLabGeoSiteStatusDependency(dependencyListExportPartUploadsCount, dependencyListExportPartUploadsChecksumTotalCount, dependencyListExportPartUploadsChecksummedCount, dependencyListExportPartUploadsChecksumFailedCount, dependencyListExportPartUploadsSyncedCount, dependencyListExportPartUploadsFailedCount, dependencyListExportPartUploadsRegistryCount, dependencyListExportPartUploadsVerificationTotalCount, dependencyListExportPartUploadsVerifiedCount, dependencyListExportPartUploadsVerificationFailedCount, dependencyListExportPartUploadsOldestUnsyncedTime, dependencyListExportUploadsCount, dependencyListExportUploadsChecksumTotalCount, dependencyListExportUploadsChecksummedCount, dependencyListExportUploadsChecksumFailedCount, dependencyListExportUploadsSyncedCount, dependencyListExportUploadsFailedCount, dependencyListExportUploadsRegistryCount, dependencyListExportUploadsVerificationTotalCount, dependencyListExportUploadsVerifiedCount, dependencyListExportUploadsVerificationFailedCount, dependencyListExportUploadsOldestUnsyncedTime, dependencyProxyBlobsCount, dependencyProxyBlobsChecksumTotalCount, dependencyProxyBlobsChecksummedCount, dependencyProxyBlobsChecksumFailedCount, dependencyProxyBlobsSyncedCount, dependencyProxyBlobsFailedCount, dependencyProxyBlobsRegistryCount, dependencyProxyBlobsVerificationTotalCount, dependencyProxyBlobsVerifiedCount, dependencyProxyBlobsVerificationFailedCount, dependencyProxyBlobsOldestUnsyncedTime, dependencyProxyManifestsCount, dependencyProxyManifestsChecksumTotalCount, dependencyProxyManifestsChecksummedCount, dependencyProxyManifestsChecksumFailedCount, dependencyProxyManifestsSyncedCount, dependencyProxyManifestsFailedCount, dependencyProxyManifestsRegistryCount, dependencyProxyManifestsVerificationTotalCount, dependencyProxyManifestsVerifiedCount, dependencyProxyManifestsVerificationFailedCount, dependencyProxyManifestsOldestUnsyncedTime, dependencyListExportPartUploadsSyncedInPercentage, dependencyListExportPartUploadsVerifiedInPercentage, dependencyListExportUploadsSyncedInPercentage, dependencyListExportUploadsVerifiedInPercentage, dependencyProxyBlobsSyncedInPercentage, dependencyProxyBlobsVerifiedInPercentage, dependencyProxyManifestsSyncedInPercentage, dependencyProxyManifestsVerifiedInPercentage);
    }
}
