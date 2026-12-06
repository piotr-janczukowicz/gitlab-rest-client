package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusBulkBuilder {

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

    private GitLabGeoSiteStatusBulkBuilder() {}

    public static GitLabGeoSiteStatusBulkBuilder builder() {
        return new GitLabGeoSiteStatusBulkBuilder();
    }

    public static GitLabGeoSiteStatusBulkBuilder builder(final GitLabGeoSiteStatusBulk from) {
        return new GitLabGeoSiteStatusBulkBuilder()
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

    public GitLabGeoSiteStatusBulkBuilder bulkImportExportUploadUploadsCount(final String bulkImportExportUploadUploadsCount) {
        this.bulkImportExportUploadUploadsCount = bulkImportExportUploadUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusBulkBuilder bulkImportExportUploadUploadsChecksumTotalCount(final String bulkImportExportUploadUploadsChecksumTotalCount) {
        this.bulkImportExportUploadUploadsChecksumTotalCount = bulkImportExportUploadUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusBulkBuilder bulkImportExportUploadUploadsChecksummedCount(final String bulkImportExportUploadUploadsChecksummedCount) {
        this.bulkImportExportUploadUploadsChecksummedCount = bulkImportExportUploadUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusBulkBuilder bulkImportExportUploadUploadsChecksumFailedCount(final String bulkImportExportUploadUploadsChecksumFailedCount) {
        this.bulkImportExportUploadUploadsChecksumFailedCount = bulkImportExportUploadUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusBulkBuilder bulkImportExportUploadUploadsSyncedCount(final String bulkImportExportUploadUploadsSyncedCount) {
        this.bulkImportExportUploadUploadsSyncedCount = bulkImportExportUploadUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusBulkBuilder bulkImportExportUploadUploadsFailedCount(final String bulkImportExportUploadUploadsFailedCount) {
        this.bulkImportExportUploadUploadsFailedCount = bulkImportExportUploadUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusBulkBuilder bulkImportExportUploadUploadsRegistryCount(final String bulkImportExportUploadUploadsRegistryCount) {
        this.bulkImportExportUploadUploadsRegistryCount = bulkImportExportUploadUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusBulkBuilder bulkImportExportUploadUploadsVerificationTotalCount(final String bulkImportExportUploadUploadsVerificationTotalCount) {
        this.bulkImportExportUploadUploadsVerificationTotalCount = bulkImportExportUploadUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusBulkBuilder bulkImportExportUploadUploadsVerifiedCount(final String bulkImportExportUploadUploadsVerifiedCount) {
        this.bulkImportExportUploadUploadsVerifiedCount = bulkImportExportUploadUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusBulkBuilder bulkImportExportUploadUploadsVerificationFailedCount(final String bulkImportExportUploadUploadsVerificationFailedCount) {
        this.bulkImportExportUploadUploadsVerificationFailedCount = bulkImportExportUploadUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusBulkBuilder bulkImportExportUploadUploadsOldestUnsyncedTime(final String bulkImportExportUploadUploadsOldestUnsyncedTime) {
        this.bulkImportExportUploadUploadsOldestUnsyncedTime = bulkImportExportUploadUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusBulkBuilder bulkImportExportUploadUploadsSyncedInPercentage(final String bulkImportExportUploadUploadsSyncedInPercentage) {
        this.bulkImportExportUploadUploadsSyncedInPercentage = bulkImportExportUploadUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusBulkBuilder bulkImportExportUploadUploadsVerifiedInPercentage(final String bulkImportExportUploadUploadsVerifiedInPercentage) {
        this.bulkImportExportUploadUploadsVerifiedInPercentage = bulkImportExportUploadUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusBulk build() {
        return new GitLabGeoSiteStatusBulk(bulkImportExportUploadUploadsCount, bulkImportExportUploadUploadsChecksumTotalCount, bulkImportExportUploadUploadsChecksummedCount, bulkImportExportUploadUploadsChecksumFailedCount, bulkImportExportUploadUploadsSyncedCount, bulkImportExportUploadUploadsFailedCount, bulkImportExportUploadUploadsRegistryCount, bulkImportExportUploadUploadsVerificationTotalCount, bulkImportExportUploadUploadsVerifiedCount, bulkImportExportUploadUploadsVerificationFailedCount, bulkImportExportUploadUploadsOldestUnsyncedTime, bulkImportExportUploadUploadsSyncedInPercentage, bulkImportExportUploadUploadsVerifiedInPercentage);
    }
}
