package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusAiBuilder {

    private Integer aiVectorizableFileUploadsCount;
    private Integer aiVectorizableFileUploadsChecksumTotalCount;
    private Integer aiVectorizableFileUploadsChecksummedCount;
    private Integer aiVectorizableFileUploadsChecksumFailedCount;
    private Integer aiVectorizableFileUploadsSyncedCount;
    private Integer aiVectorizableFileUploadsFailedCount;
    private Integer aiVectorizableFileUploadsRegistryCount;
    private Integer aiVectorizableFileUploadsVerificationTotalCount;
    private Integer aiVectorizableFileUploadsVerifiedCount;
    private Integer aiVectorizableFileUploadsVerificationFailedCount;
    private Integer aiVectorizableFileUploadsOldestUnsyncedTime;
    private String aiVectorizableFileUploadsSyncedInPercentage;
    private String aiVectorizableFileUploadsVerifiedInPercentage;

    private GitLabGeoSiteStatusAiBuilder() {}

    public static GitLabGeoSiteStatusAiBuilder builder() {
        return new GitLabGeoSiteStatusAiBuilder();
    }

    public static GitLabGeoSiteStatusAiBuilder builder(final GitLabGeoSiteStatusAi from) {
        return new GitLabGeoSiteStatusAiBuilder()
                .aiVectorizableFileUploadsCount(from.aiVectorizableFileUploadsCount())
                .aiVectorizableFileUploadsChecksumTotalCount(from.aiVectorizableFileUploadsChecksumTotalCount())
                .aiVectorizableFileUploadsChecksummedCount(from.aiVectorizableFileUploadsChecksummedCount())
                .aiVectorizableFileUploadsChecksumFailedCount(from.aiVectorizableFileUploadsChecksumFailedCount())
                .aiVectorizableFileUploadsSyncedCount(from.aiVectorizableFileUploadsSyncedCount())
                .aiVectorizableFileUploadsFailedCount(from.aiVectorizableFileUploadsFailedCount())
                .aiVectorizableFileUploadsRegistryCount(from.aiVectorizableFileUploadsRegistryCount())
                .aiVectorizableFileUploadsVerificationTotalCount(from.aiVectorizableFileUploadsVerificationTotalCount())
                .aiVectorizableFileUploadsVerifiedCount(from.aiVectorizableFileUploadsVerifiedCount())
                .aiVectorizableFileUploadsVerificationFailedCount(from.aiVectorizableFileUploadsVerificationFailedCount())
                .aiVectorizableFileUploadsOldestUnsyncedTime(from.aiVectorizableFileUploadsOldestUnsyncedTime())
                .aiVectorizableFileUploadsSyncedInPercentage(from.aiVectorizableFileUploadsSyncedInPercentage())
                .aiVectorizableFileUploadsVerifiedInPercentage(from.aiVectorizableFileUploadsVerifiedInPercentage());
    }

    public GitLabGeoSiteStatusAiBuilder aiVectorizableFileUploadsCount(final Integer aiVectorizableFileUploadsCount) {
        this.aiVectorizableFileUploadsCount = aiVectorizableFileUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusAiBuilder aiVectorizableFileUploadsChecksumTotalCount(final Integer aiVectorizableFileUploadsChecksumTotalCount) {
        this.aiVectorizableFileUploadsChecksumTotalCount = aiVectorizableFileUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusAiBuilder aiVectorizableFileUploadsChecksummedCount(final Integer aiVectorizableFileUploadsChecksummedCount) {
        this.aiVectorizableFileUploadsChecksummedCount = aiVectorizableFileUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusAiBuilder aiVectorizableFileUploadsChecksumFailedCount(final Integer aiVectorizableFileUploadsChecksumFailedCount) {
        this.aiVectorizableFileUploadsChecksumFailedCount = aiVectorizableFileUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAiBuilder aiVectorizableFileUploadsSyncedCount(final Integer aiVectorizableFileUploadsSyncedCount) {
        this.aiVectorizableFileUploadsSyncedCount = aiVectorizableFileUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusAiBuilder aiVectorizableFileUploadsFailedCount(final Integer aiVectorizableFileUploadsFailedCount) {
        this.aiVectorizableFileUploadsFailedCount = aiVectorizableFileUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAiBuilder aiVectorizableFileUploadsRegistryCount(final Integer aiVectorizableFileUploadsRegistryCount) {
        this.aiVectorizableFileUploadsRegistryCount = aiVectorizableFileUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusAiBuilder aiVectorizableFileUploadsVerificationTotalCount(final Integer aiVectorizableFileUploadsVerificationTotalCount) {
        this.aiVectorizableFileUploadsVerificationTotalCount = aiVectorizableFileUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusAiBuilder aiVectorizableFileUploadsVerifiedCount(final Integer aiVectorizableFileUploadsVerifiedCount) {
        this.aiVectorizableFileUploadsVerifiedCount = aiVectorizableFileUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusAiBuilder aiVectorizableFileUploadsVerificationFailedCount(final Integer aiVectorizableFileUploadsVerificationFailedCount) {
        this.aiVectorizableFileUploadsVerificationFailedCount = aiVectorizableFileUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAiBuilder aiVectorizableFileUploadsOldestUnsyncedTime(final Integer aiVectorizableFileUploadsOldestUnsyncedTime) {
        this.aiVectorizableFileUploadsOldestUnsyncedTime = aiVectorizableFileUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusAiBuilder aiVectorizableFileUploadsSyncedInPercentage(final String aiVectorizableFileUploadsSyncedInPercentage) {
        this.aiVectorizableFileUploadsSyncedInPercentage = aiVectorizableFileUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusAiBuilder aiVectorizableFileUploadsVerifiedInPercentage(final String aiVectorizableFileUploadsVerifiedInPercentage) {
        this.aiVectorizableFileUploadsVerifiedInPercentage = aiVectorizableFileUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusAi build() {
        return new GitLabGeoSiteStatusAi(aiVectorizableFileUploadsCount, aiVectorizableFileUploadsChecksumTotalCount, aiVectorizableFileUploadsChecksummedCount, aiVectorizableFileUploadsChecksumFailedCount, aiVectorizableFileUploadsSyncedCount, aiVectorizableFileUploadsFailedCount, aiVectorizableFileUploadsRegistryCount, aiVectorizableFileUploadsVerificationTotalCount, aiVectorizableFileUploadsVerifiedCount, aiVectorizableFileUploadsVerificationFailedCount, aiVectorizableFileUploadsOldestUnsyncedTime, aiVectorizableFileUploadsSyncedInPercentage, aiVectorizableFileUploadsVerifiedInPercentage);
    }
}
