package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusImportBuilder {

    private Integer importExportUploadUploadsCount;
    private Integer importExportUploadUploadsChecksumTotalCount;
    private Integer importExportUploadUploadsChecksummedCount;
    private Integer importExportUploadUploadsChecksumFailedCount;
    private Integer importExportUploadUploadsSyncedCount;
    private Integer importExportUploadUploadsFailedCount;
    private Integer importExportUploadUploadsRegistryCount;
    private Integer importExportUploadUploadsVerificationTotalCount;
    private Integer importExportUploadUploadsVerifiedCount;
    private Integer importExportUploadUploadsVerificationFailedCount;
    private Integer importExportUploadUploadsOldestUnsyncedTime;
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

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsCount(final Integer importExportUploadUploadsCount) {
        this.importExportUploadUploadsCount = importExportUploadUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsChecksumTotalCount(final Integer importExportUploadUploadsChecksumTotalCount) {
        this.importExportUploadUploadsChecksumTotalCount = importExportUploadUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsChecksummedCount(final Integer importExportUploadUploadsChecksummedCount) {
        this.importExportUploadUploadsChecksummedCount = importExportUploadUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsChecksumFailedCount(final Integer importExportUploadUploadsChecksumFailedCount) {
        this.importExportUploadUploadsChecksumFailedCount = importExportUploadUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsSyncedCount(final Integer importExportUploadUploadsSyncedCount) {
        this.importExportUploadUploadsSyncedCount = importExportUploadUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsFailedCount(final Integer importExportUploadUploadsFailedCount) {
        this.importExportUploadUploadsFailedCount = importExportUploadUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsRegistryCount(final Integer importExportUploadUploadsRegistryCount) {
        this.importExportUploadUploadsRegistryCount = importExportUploadUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsVerificationTotalCount(final Integer importExportUploadUploadsVerificationTotalCount) {
        this.importExportUploadUploadsVerificationTotalCount = importExportUploadUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsVerifiedCount(final Integer importExportUploadUploadsVerifiedCount) {
        this.importExportUploadUploadsVerifiedCount = importExportUploadUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsVerificationFailedCount(final Integer importExportUploadUploadsVerificationFailedCount) {
        this.importExportUploadUploadsVerificationFailedCount = importExportUploadUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusImportBuilder importExportUploadUploadsOldestUnsyncedTime(final Integer importExportUploadUploadsOldestUnsyncedTime) {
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
