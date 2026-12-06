package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusImportBuilder {

    private String importExportUploadUploadsCount;
    private String importExportUploadUploadsChecksumTotalCount;
    private String importExportUploadUploadsChecksummedCount;
    private String importExportUploadUploadsChecksumFailedCount;
    private String importExportUploadUploadsSyncedCount;
    private String importExportUploadUploadsFailedCount;
    private String importExportUploadUploadsRegistryCount;
    private String importExportUploadUploadsVerificationTotalCount;
    private String importExportUploadUploadsVerifiedCount;
    private String importExportUploadUploadsVerificationFailedCount;
    private String importExportUploadUploadsOldestUnsyncedTime;
    private String importExportUploadUploadsSyncedInPercentage;
    private String importExportUploadUploadsVerifiedInPercentage;

    private GitLabGeoSiteStatusImportBuilder() {}

    public static GitLabGeoSiteStatusImportBuilder builder() {
        return new GitLabGeoSiteStatusImportBuilder();
    }

    public static GitLabGeoSiteStatusImportBuilder builder(final GitLabGeoSiteStatusImport from) {
        return new GitLabGeoSiteStatusImportBuilder()
                .importExportUploadUploadsCount(from.importExportUploadUploadsCount())
                .importExportUploadUploadsChecksumTotalCount(from.importExportUploadUploadsChecksumTotalCount())
                .importExportUploadUploadsChecksummedCount(from.importExportUploadUploadsChecksummedCount())
                .importExportUploadUploadsChecksumFailedCount(from.importExportUploadUploadsChecksumFailedCount())
                .importExportUploadUploadsSyncedCount(from.importExportUploadUploadsSyncedCount())
                .importExportUploadUploadsFailedCount(from.importExportUploadUploadsFailedCount())
                .importExportUploadUploadsRegistryCount(from.importExportUploadUploadsRegistryCount())
                .importExportUploadUploadsVerificationTotalCount(from.importExportUploadUploadsVerificationTotalCount())
                .importExportUploadUploadsVerifiedCount(from.importExportUploadUploadsVerifiedCount())
                .importExportUploadUploadsVerificationFailedCount(from.importExportUploadUploadsVerificationFailedCount())
                .importExportUploadUploadsOldestUnsyncedTime(from.importExportUploadUploadsOldestUnsyncedTime())
                .importExportUploadUploadsSyncedInPercentage(from.importExportUploadUploadsSyncedInPercentage())
                .importExportUploadUploadsVerifiedInPercentage(from.importExportUploadUploadsVerifiedInPercentage());
    }

    public GitLabGeoSiteStatusImportBuilder importExportUploadUploadsCount(final String importExportUploadUploadsCount) {
        this.importExportUploadUploadsCount = importExportUploadUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusImportBuilder importExportUploadUploadsChecksumTotalCount(final String importExportUploadUploadsChecksumTotalCount) {
        this.importExportUploadUploadsChecksumTotalCount = importExportUploadUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusImportBuilder importExportUploadUploadsChecksummedCount(final String importExportUploadUploadsChecksummedCount) {
        this.importExportUploadUploadsChecksummedCount = importExportUploadUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusImportBuilder importExportUploadUploadsChecksumFailedCount(final String importExportUploadUploadsChecksumFailedCount) {
        this.importExportUploadUploadsChecksumFailedCount = importExportUploadUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusImportBuilder importExportUploadUploadsSyncedCount(final String importExportUploadUploadsSyncedCount) {
        this.importExportUploadUploadsSyncedCount = importExportUploadUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusImportBuilder importExportUploadUploadsFailedCount(final String importExportUploadUploadsFailedCount) {
        this.importExportUploadUploadsFailedCount = importExportUploadUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusImportBuilder importExportUploadUploadsRegistryCount(final String importExportUploadUploadsRegistryCount) {
        this.importExportUploadUploadsRegistryCount = importExportUploadUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusImportBuilder importExportUploadUploadsVerificationTotalCount(final String importExportUploadUploadsVerificationTotalCount) {
        this.importExportUploadUploadsVerificationTotalCount = importExportUploadUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusImportBuilder importExportUploadUploadsVerifiedCount(final String importExportUploadUploadsVerifiedCount) {
        this.importExportUploadUploadsVerifiedCount = importExportUploadUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusImportBuilder importExportUploadUploadsVerificationFailedCount(final String importExportUploadUploadsVerificationFailedCount) {
        this.importExportUploadUploadsVerificationFailedCount = importExportUploadUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusImportBuilder importExportUploadUploadsOldestUnsyncedTime(final String importExportUploadUploadsOldestUnsyncedTime) {
        this.importExportUploadUploadsOldestUnsyncedTime = importExportUploadUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusImportBuilder importExportUploadUploadsSyncedInPercentage(final String importExportUploadUploadsSyncedInPercentage) {
        this.importExportUploadUploadsSyncedInPercentage = importExportUploadUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusImportBuilder importExportUploadUploadsVerifiedInPercentage(final String importExportUploadUploadsVerifiedInPercentage) {
        this.importExportUploadUploadsVerifiedInPercentage = importExportUploadUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusImport build() {
        return new GitLabGeoSiteStatusImport(importExportUploadUploadsCount, importExportUploadUploadsChecksumTotalCount, importExportUploadUploadsChecksummedCount, importExportUploadUploadsChecksumFailedCount, importExportUploadUploadsSyncedCount, importExportUploadUploadsFailedCount, importExportUploadUploadsRegistryCount, importExportUploadUploadsVerificationTotalCount, importExportUploadUploadsVerifiedCount, importExportUploadUploadsVerificationFailedCount, importExportUploadUploadsOldestUnsyncedTime, importExportUploadUploadsSyncedInPercentage, importExportUploadUploadsVerifiedInPercentage);
    }
}
