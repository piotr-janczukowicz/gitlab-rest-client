package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusAiBuilder {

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

    private GitLabGeoNodeStatusAiBuilder() {}

    public static GitLabGeoNodeStatusAiBuilder builder() {
        return new GitLabGeoNodeStatusAiBuilder();
    }

    public static GitLabGeoNodeStatusAiBuilder builder(final GitLabGeoNodeStatusAi from) {
        return new GitLabGeoNodeStatusAiBuilder()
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

    public GitLabGeoNodeStatusAiBuilder aiVectorizableFileUploadsCount(final Integer aiVectorizableFileUploadsCount) {
        this.aiVectorizableFileUploadsCount = aiVectorizableFileUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusAiBuilder aiVectorizableFileUploadsChecksumTotalCount(final Integer aiVectorizableFileUploadsChecksumTotalCount) {
        this.aiVectorizableFileUploadsChecksumTotalCount = aiVectorizableFileUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusAiBuilder aiVectorizableFileUploadsChecksummedCount(final Integer aiVectorizableFileUploadsChecksummedCount) {
        this.aiVectorizableFileUploadsChecksummedCount = aiVectorizableFileUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusAiBuilder aiVectorizableFileUploadsChecksumFailedCount(final Integer aiVectorizableFileUploadsChecksumFailedCount) {
        this.aiVectorizableFileUploadsChecksumFailedCount = aiVectorizableFileUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAiBuilder aiVectorizableFileUploadsSyncedCount(final Integer aiVectorizableFileUploadsSyncedCount) {
        this.aiVectorizableFileUploadsSyncedCount = aiVectorizableFileUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusAiBuilder aiVectorizableFileUploadsFailedCount(final Integer aiVectorizableFileUploadsFailedCount) {
        this.aiVectorizableFileUploadsFailedCount = aiVectorizableFileUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAiBuilder aiVectorizableFileUploadsRegistryCount(final Integer aiVectorizableFileUploadsRegistryCount) {
        this.aiVectorizableFileUploadsRegistryCount = aiVectorizableFileUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusAiBuilder aiVectorizableFileUploadsVerificationTotalCount(final Integer aiVectorizableFileUploadsVerificationTotalCount) {
        this.aiVectorizableFileUploadsVerificationTotalCount = aiVectorizableFileUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusAiBuilder aiVectorizableFileUploadsVerifiedCount(final Integer aiVectorizableFileUploadsVerifiedCount) {
        this.aiVectorizableFileUploadsVerifiedCount = aiVectorizableFileUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusAiBuilder aiVectorizableFileUploadsVerificationFailedCount(final Integer aiVectorizableFileUploadsVerificationFailedCount) {
        this.aiVectorizableFileUploadsVerificationFailedCount = aiVectorizableFileUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAiBuilder aiVectorizableFileUploadsOldestUnsyncedTime(final Integer aiVectorizableFileUploadsOldestUnsyncedTime) {
        this.aiVectorizableFileUploadsOldestUnsyncedTime = aiVectorizableFileUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusAiBuilder aiVectorizableFileUploadsSyncedInPercentage(final String aiVectorizableFileUploadsSyncedInPercentage) {
        this.aiVectorizableFileUploadsSyncedInPercentage = aiVectorizableFileUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusAiBuilder aiVectorizableFileUploadsVerifiedInPercentage(final String aiVectorizableFileUploadsVerifiedInPercentage) {
        this.aiVectorizableFileUploadsVerifiedInPercentage = aiVectorizableFileUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusAi build() {
        return new GitLabGeoNodeStatusAi(aiVectorizableFileUploadsCount, aiVectorizableFileUploadsChecksumTotalCount, aiVectorizableFileUploadsChecksummedCount, aiVectorizableFileUploadsChecksumFailedCount, aiVectorizableFileUploadsSyncedCount, aiVectorizableFileUploadsFailedCount, aiVectorizableFileUploadsRegistryCount, aiVectorizableFileUploadsVerificationTotalCount, aiVectorizableFileUploadsVerifiedCount, aiVectorizableFileUploadsVerificationFailedCount, aiVectorizableFileUploadsOldestUnsyncedTime, aiVectorizableFileUploadsSyncedInPercentage, aiVectorizableFileUploadsVerifiedInPercentage);
    }
}
