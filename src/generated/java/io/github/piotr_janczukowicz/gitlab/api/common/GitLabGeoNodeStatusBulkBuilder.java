package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusBulkBuilder {

    private Integer bulkImportExportUploadUploadsCount;
    private Integer bulkImportExportUploadUploadsChecksumTotalCount;
    private Integer bulkImportExportUploadUploadsChecksummedCount;
    private Integer bulkImportExportUploadUploadsChecksumFailedCount;
    private Integer bulkImportExportUploadUploadsSyncedCount;
    private Integer bulkImportExportUploadUploadsFailedCount;
    private Integer bulkImportExportUploadUploadsRegistryCount;
    private Integer bulkImportExportUploadUploadsVerificationTotalCount;
    private Integer bulkImportExportUploadUploadsVerifiedCount;
    private Integer bulkImportExportUploadUploadsVerificationFailedCount;
    private Integer bulkImportExportUploadUploadsOldestUnsyncedTime;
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

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsCount(final Integer bulkImportExportUploadUploadsCount) {
        this.bulkImportExportUploadUploadsCount = bulkImportExportUploadUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsChecksumTotalCount(final Integer bulkImportExportUploadUploadsChecksumTotalCount) {
        this.bulkImportExportUploadUploadsChecksumTotalCount = bulkImportExportUploadUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsChecksummedCount(final Integer bulkImportExportUploadUploadsChecksummedCount) {
        this.bulkImportExportUploadUploadsChecksummedCount = bulkImportExportUploadUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsChecksumFailedCount(final Integer bulkImportExportUploadUploadsChecksumFailedCount) {
        this.bulkImportExportUploadUploadsChecksumFailedCount = bulkImportExportUploadUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsSyncedCount(final Integer bulkImportExportUploadUploadsSyncedCount) {
        this.bulkImportExportUploadUploadsSyncedCount = bulkImportExportUploadUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsFailedCount(final Integer bulkImportExportUploadUploadsFailedCount) {
        this.bulkImportExportUploadUploadsFailedCount = bulkImportExportUploadUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsRegistryCount(final Integer bulkImportExportUploadUploadsRegistryCount) {
        this.bulkImportExportUploadUploadsRegistryCount = bulkImportExportUploadUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsVerificationTotalCount(final Integer bulkImportExportUploadUploadsVerificationTotalCount) {
        this.bulkImportExportUploadUploadsVerificationTotalCount = bulkImportExportUploadUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsVerifiedCount(final Integer bulkImportExportUploadUploadsVerifiedCount) {
        this.bulkImportExportUploadUploadsVerifiedCount = bulkImportExportUploadUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsVerificationFailedCount(final Integer bulkImportExportUploadUploadsVerificationFailedCount) {
        this.bulkImportExportUploadUploadsVerificationFailedCount = bulkImportExportUploadUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusBulkBuilder bulkImportExportUploadUploadsOldestUnsyncedTime(final Integer bulkImportExportUploadUploadsOldestUnsyncedTime) {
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
