package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusImportBuilder {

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

    private GitLabGeoNodeStatusImportBuilder() {}

    public static GitLabGeoNodeStatusImportBuilder builder() {
        return new GitLabGeoNodeStatusImportBuilder();
    }

    public static GitLabGeoNodeStatusImportBuilder builder(final GitLabGeoNodeStatusImport from) {
        return new GitLabGeoNodeStatusImportBuilder()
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

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsCount(final String importExportUploadUploadsCount) {
        this.importExportUploadUploadsCount = importExportUploadUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsChecksumTotalCount(final String importExportUploadUploadsChecksumTotalCount) {
        this.importExportUploadUploadsChecksumTotalCount = importExportUploadUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsChecksummedCount(final String importExportUploadUploadsChecksummedCount) {
        this.importExportUploadUploadsChecksummedCount = importExportUploadUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsChecksumFailedCount(final String importExportUploadUploadsChecksumFailedCount) {
        this.importExportUploadUploadsChecksumFailedCount = importExportUploadUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsSyncedCount(final String importExportUploadUploadsSyncedCount) {
        this.importExportUploadUploadsSyncedCount = importExportUploadUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsFailedCount(final String importExportUploadUploadsFailedCount) {
        this.importExportUploadUploadsFailedCount = importExportUploadUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsRegistryCount(final String importExportUploadUploadsRegistryCount) {
        this.importExportUploadUploadsRegistryCount = importExportUploadUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsVerificationTotalCount(final String importExportUploadUploadsVerificationTotalCount) {
        this.importExportUploadUploadsVerificationTotalCount = importExportUploadUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsVerifiedCount(final String importExportUploadUploadsVerifiedCount) {
        this.importExportUploadUploadsVerifiedCount = importExportUploadUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsVerificationFailedCount(final String importExportUploadUploadsVerificationFailedCount) {
        this.importExportUploadUploadsVerificationFailedCount = importExportUploadUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsOldestUnsyncedTime(final String importExportUploadUploadsOldestUnsyncedTime) {
        this.importExportUploadUploadsOldestUnsyncedTime = importExportUploadUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsSyncedInPercentage(final String importExportUploadUploadsSyncedInPercentage) {
        this.importExportUploadUploadsSyncedInPercentage = importExportUploadUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsVerifiedInPercentage(final String importExportUploadUploadsVerifiedInPercentage) {
        this.importExportUploadUploadsVerifiedInPercentage = importExportUploadUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusImport build() {
        return new GitLabGeoNodeStatusImport(importExportUploadUploadsCount, importExportUploadUploadsChecksumTotalCount, importExportUploadUploadsChecksummedCount, importExportUploadUploadsChecksumFailedCount, importExportUploadUploadsSyncedCount, importExportUploadUploadsFailedCount, importExportUploadUploadsRegistryCount, importExportUploadUploadsVerificationTotalCount, importExportUploadUploadsVerifiedCount, importExportUploadUploadsVerificationFailedCount, importExportUploadUploadsOldestUnsyncedTime, importExportUploadUploadsSyncedInPercentage, importExportUploadUploadsVerifiedInPercentage);
    }
}
