package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusBulkBuilder {

    private String bulkImportExportUploadUploadsCount;
    private String bulkImportExportUploadUploadsChecksumTotalCount;
    private String bulkImportExportUploadUploadsChecksummedCount;
    private String bulkImportExportUploadUploadsChecksumFailedCount;
    private String bulkImportExportUploadUploadsSyncedCount;
    private String bulkImportExportUploadUploadsFailedCount;
    private String bulkImportExportUploadUploadsRegistryCount;
    private String bulkImportExportUploadUploadsVerificationTotalCount;
    private String bulkImportExportUploadUploadsVerifiedCount;
    private String bulkImportExportUploadUploadsVerificationFailedCount;
    private String bulkImportExportUploadUploadsOldestUnsyncedTime;
    private String bulkImportExportUploadUploadsSyncedInPercentage;
    private String bulkImportExportUploadUploadsVerifiedInPercentage;

    private GitLabGeoNodeStatusBulkBuilder() {}

    public static GitLabGeoNodeStatusBulkBuilder builder() {
        return new GitLabGeoNodeStatusBulkBuilder();
    }

    public static GitLabGeoNodeStatusBulkBuilder builder(final GitLabGeoNodeStatusBulk from) {
        return new GitLabGeoNodeStatusBulkBuilder()
                .bulkImportExportUploadUploadsCount(from.bulkImportExportUploadUploadsCount())
                .bulkImportExportUploadUploadsChecksumTotalCount(from.bulkImportExportUploadUploadsChecksumTotalCount())
                .bulkImportExportUploadUploadsChecksummedCount(from.bulkImportExportUploadUploadsChecksummedCount())
                .bulkImportExportUploadUploadsChecksumFailedCount(from.bulkImportExportUploadUploadsChecksumFailedCount())
                .bulkImportExportUploadUploadsSyncedCount(from.bulkImportExportUploadUploadsSyncedCount())
                .bulkImportExportUploadUploadsFailedCount(from.bulkImportExportUploadUploadsFailedCount())
                .bulkImportExportUploadUploadsRegistryCount(from.bulkImportExportUploadUploadsRegistryCount())
                .bulkImportExportUploadUploadsVerificationTotalCount(from.bulkImportExportUploadUploadsVerificationTotalCount())
                .bulkImportExportUploadUploadsVerifiedCount(from.bulkImportExportUploadUploadsVerifiedCount())
                .bulkImportExportUploadUploadsVerificationFailedCount(from.bulkImportExportUploadUploadsVerificationFailedCount())
                .bulkImportExportUploadUploadsOldestUnsyncedTime(from.bulkImportExportUploadUploadsOldestUnsyncedTime())
                .bulkImportExportUploadUploadsSyncedInPercentage(from.bulkImportExportUploadUploadsSyncedInPercentage())
                .bulkImportExportUploadUploadsVerifiedInPercentage(from.bulkImportExportUploadUploadsVerifiedInPercentage());
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsCount(final String bulkImportExportUploadUploadsCount) {
        this.bulkImportExportUploadUploadsCount = bulkImportExportUploadUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsChecksumTotalCount(final String bulkImportExportUploadUploadsChecksumTotalCount) {
        this.bulkImportExportUploadUploadsChecksumTotalCount = bulkImportExportUploadUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsChecksummedCount(final String bulkImportExportUploadUploadsChecksummedCount) {
        this.bulkImportExportUploadUploadsChecksummedCount = bulkImportExportUploadUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsChecksumFailedCount(final String bulkImportExportUploadUploadsChecksumFailedCount) {
        this.bulkImportExportUploadUploadsChecksumFailedCount = bulkImportExportUploadUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsSyncedCount(final String bulkImportExportUploadUploadsSyncedCount) {
        this.bulkImportExportUploadUploadsSyncedCount = bulkImportExportUploadUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsFailedCount(final String bulkImportExportUploadUploadsFailedCount) {
        this.bulkImportExportUploadUploadsFailedCount = bulkImportExportUploadUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsRegistryCount(final String bulkImportExportUploadUploadsRegistryCount) {
        this.bulkImportExportUploadUploadsRegistryCount = bulkImportExportUploadUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsVerificationTotalCount(final String bulkImportExportUploadUploadsVerificationTotalCount) {
        this.bulkImportExportUploadUploadsVerificationTotalCount = bulkImportExportUploadUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsVerifiedCount(final String bulkImportExportUploadUploadsVerifiedCount) {
        this.bulkImportExportUploadUploadsVerifiedCount = bulkImportExportUploadUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsVerificationFailedCount(final String bulkImportExportUploadUploadsVerificationFailedCount) {
        this.bulkImportExportUploadUploadsVerificationFailedCount = bulkImportExportUploadUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsOldestUnsyncedTime(final String bulkImportExportUploadUploadsOldestUnsyncedTime) {
        this.bulkImportExportUploadUploadsOldestUnsyncedTime = bulkImportExportUploadUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsSyncedInPercentage(final String bulkImportExportUploadUploadsSyncedInPercentage) {
        this.bulkImportExportUploadUploadsSyncedInPercentage = bulkImportExportUploadUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsVerifiedInPercentage(final String bulkImportExportUploadUploadsVerifiedInPercentage) {
        this.bulkImportExportUploadUploadsVerifiedInPercentage = bulkImportExportUploadUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusBulk build() {
        return new GitLabGeoNodeStatusBulk(bulkImportExportUploadUploadsCount, bulkImportExportUploadUploadsChecksumTotalCount, bulkImportExportUploadUploadsChecksummedCount, bulkImportExportUploadUploadsChecksumFailedCount, bulkImportExportUploadUploadsSyncedCount, bulkImportExportUploadUploadsFailedCount, bulkImportExportUploadUploadsRegistryCount, bulkImportExportUploadUploadsVerificationTotalCount, bulkImportExportUploadUploadsVerifiedCount, bulkImportExportUploadUploadsVerificationFailedCount, bulkImportExportUploadUploadsOldestUnsyncedTime, bulkImportExportUploadUploadsSyncedInPercentage, bulkImportExportUploadUploadsVerifiedInPercentage);
    }
}
