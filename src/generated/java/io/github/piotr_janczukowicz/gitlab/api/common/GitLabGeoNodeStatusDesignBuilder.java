package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusDesignBuilder {

    private Integer designManagementActionUploadsCount;
    private Integer designManagementActionUploadsChecksumTotalCount;
    private Integer designManagementActionUploadsChecksummedCount;
    private Integer designManagementActionUploadsChecksumFailedCount;
    private Integer designManagementActionUploadsSyncedCount;
    private Integer designManagementActionUploadsFailedCount;
    private Integer designManagementActionUploadsRegistryCount;
    private Integer designManagementActionUploadsVerificationTotalCount;
    private Integer designManagementActionUploadsVerifiedCount;
    private Integer designManagementActionUploadsVerificationFailedCount;
    private Integer designManagementActionUploadsOldestUnsyncedTime;
    private Integer designManagementRepositoriesCount;
    private Integer designManagementRepositoriesChecksumTotalCount;
    private Integer designManagementRepositoriesChecksummedCount;
    private Integer designManagementRepositoriesChecksumFailedCount;
    private Integer designManagementRepositoriesSyncedCount;
    private Integer designManagementRepositoriesFailedCount;
    private Integer designManagementRepositoriesRegistryCount;
    private Integer designManagementRepositoriesVerificationTotalCount;
    private Integer designManagementRepositoriesVerifiedCount;
    private Integer designManagementRepositoriesVerificationFailedCount;
    private Integer designManagementRepositoriesOldestUnsyncedTime;
    private String designManagementActionUploadsSyncedInPercentage;
    private String designManagementActionUploadsVerifiedInPercentage;
    private String designManagementRepositoriesSyncedInPercentage;
    private String designManagementRepositoriesVerifiedInPercentage;

    private GitLabGeoNodeStatusDesignBuilder() {}

    public static GitLabGeoNodeStatusDesignBuilder builder() {
        return new GitLabGeoNodeStatusDesignBuilder();
    }

    public static GitLabGeoNodeStatusDesignBuilder builder(final GitLabGeoNodeStatusDesign from) {
        return new GitLabGeoNodeStatusDesignBuilder()
                .designManagementActionUploadsCount(from.designManagementActionUploadsCount())
                .designManagementActionUploadsChecksumTotalCount(from.designManagementActionUploadsChecksumTotalCount())
                .designManagementActionUploadsChecksummedCount(from.designManagementActionUploadsChecksummedCount())
                .designManagementActionUploadsChecksumFailedCount(from.designManagementActionUploadsChecksumFailedCount())
                .designManagementActionUploadsSyncedCount(from.designManagementActionUploadsSyncedCount())
                .designManagementActionUploadsFailedCount(from.designManagementActionUploadsFailedCount())
                .designManagementActionUploadsRegistryCount(from.designManagementActionUploadsRegistryCount())
                .designManagementActionUploadsVerificationTotalCount(from.designManagementActionUploadsVerificationTotalCount())
                .designManagementActionUploadsVerifiedCount(from.designManagementActionUploadsVerifiedCount())
                .designManagementActionUploadsVerificationFailedCount(from.designManagementActionUploadsVerificationFailedCount())
                .designManagementActionUploadsOldestUnsyncedTime(from.designManagementActionUploadsOldestUnsyncedTime())
                .designManagementRepositoriesCount(from.designManagementRepositoriesCount())
                .designManagementRepositoriesChecksumTotalCount(from.designManagementRepositoriesChecksumTotalCount())
                .designManagementRepositoriesChecksummedCount(from.designManagementRepositoriesChecksummedCount())
                .designManagementRepositoriesChecksumFailedCount(from.designManagementRepositoriesChecksumFailedCount())
                .designManagementRepositoriesSyncedCount(from.designManagementRepositoriesSyncedCount())
                .designManagementRepositoriesFailedCount(from.designManagementRepositoriesFailedCount())
                .designManagementRepositoriesRegistryCount(from.designManagementRepositoriesRegistryCount())
                .designManagementRepositoriesVerificationTotalCount(from.designManagementRepositoriesVerificationTotalCount())
                .designManagementRepositoriesVerifiedCount(from.designManagementRepositoriesVerifiedCount())
                .designManagementRepositoriesVerificationFailedCount(from.designManagementRepositoriesVerificationFailedCount())
                .designManagementRepositoriesOldestUnsyncedTime(from.designManagementRepositoriesOldestUnsyncedTime())
                .designManagementActionUploadsSyncedInPercentage(from.designManagementActionUploadsSyncedInPercentage())
                .designManagementActionUploadsVerifiedInPercentage(from.designManagementActionUploadsVerifiedInPercentage())
                .designManagementRepositoriesSyncedInPercentage(from.designManagementRepositoriesSyncedInPercentage())
                .designManagementRepositoriesVerifiedInPercentage(from.designManagementRepositoriesVerifiedInPercentage());
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementActionUploadsCount(final Integer designManagementActionUploadsCount) {
        this.designManagementActionUploadsCount = designManagementActionUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementActionUploadsChecksumTotalCount(final Integer designManagementActionUploadsChecksumTotalCount) {
        this.designManagementActionUploadsChecksumTotalCount = designManagementActionUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementActionUploadsChecksummedCount(final Integer designManagementActionUploadsChecksummedCount) {
        this.designManagementActionUploadsChecksummedCount = designManagementActionUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementActionUploadsChecksumFailedCount(final Integer designManagementActionUploadsChecksumFailedCount) {
        this.designManagementActionUploadsChecksumFailedCount = designManagementActionUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementActionUploadsSyncedCount(final Integer designManagementActionUploadsSyncedCount) {
        this.designManagementActionUploadsSyncedCount = designManagementActionUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementActionUploadsFailedCount(final Integer designManagementActionUploadsFailedCount) {
        this.designManagementActionUploadsFailedCount = designManagementActionUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementActionUploadsRegistryCount(final Integer designManagementActionUploadsRegistryCount) {
        this.designManagementActionUploadsRegistryCount = designManagementActionUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementActionUploadsVerificationTotalCount(final Integer designManagementActionUploadsVerificationTotalCount) {
        this.designManagementActionUploadsVerificationTotalCount = designManagementActionUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementActionUploadsVerifiedCount(final Integer designManagementActionUploadsVerifiedCount) {
        this.designManagementActionUploadsVerifiedCount = designManagementActionUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementActionUploadsVerificationFailedCount(final Integer designManagementActionUploadsVerificationFailedCount) {
        this.designManagementActionUploadsVerificationFailedCount = designManagementActionUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementActionUploadsOldestUnsyncedTime(final Integer designManagementActionUploadsOldestUnsyncedTime) {
        this.designManagementActionUploadsOldestUnsyncedTime = designManagementActionUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementRepositoriesCount(final Integer designManagementRepositoriesCount) {
        this.designManagementRepositoriesCount = designManagementRepositoriesCount;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementRepositoriesChecksumTotalCount(final Integer designManagementRepositoriesChecksumTotalCount) {
        this.designManagementRepositoriesChecksumTotalCount = designManagementRepositoriesChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementRepositoriesChecksummedCount(final Integer designManagementRepositoriesChecksummedCount) {
        this.designManagementRepositoriesChecksummedCount = designManagementRepositoriesChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementRepositoriesChecksumFailedCount(final Integer designManagementRepositoriesChecksumFailedCount) {
        this.designManagementRepositoriesChecksumFailedCount = designManagementRepositoriesChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementRepositoriesSyncedCount(final Integer designManagementRepositoriesSyncedCount) {
        this.designManagementRepositoriesSyncedCount = designManagementRepositoriesSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementRepositoriesFailedCount(final Integer designManagementRepositoriesFailedCount) {
        this.designManagementRepositoriesFailedCount = designManagementRepositoriesFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementRepositoriesRegistryCount(final Integer designManagementRepositoriesRegistryCount) {
        this.designManagementRepositoriesRegistryCount = designManagementRepositoriesRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementRepositoriesVerificationTotalCount(final Integer designManagementRepositoriesVerificationTotalCount) {
        this.designManagementRepositoriesVerificationTotalCount = designManagementRepositoriesVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementRepositoriesVerifiedCount(final Integer designManagementRepositoriesVerifiedCount) {
        this.designManagementRepositoriesVerifiedCount = designManagementRepositoriesVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementRepositoriesVerificationFailedCount(final Integer designManagementRepositoriesVerificationFailedCount) {
        this.designManagementRepositoriesVerificationFailedCount = designManagementRepositoriesVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementRepositoriesOldestUnsyncedTime(final Integer designManagementRepositoriesOldestUnsyncedTime) {
        this.designManagementRepositoriesOldestUnsyncedTime = designManagementRepositoriesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementActionUploadsSyncedInPercentage(final String designManagementActionUploadsSyncedInPercentage) {
        this.designManagementActionUploadsSyncedInPercentage = designManagementActionUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementActionUploadsVerifiedInPercentage(final String designManagementActionUploadsVerifiedInPercentage) {
        this.designManagementActionUploadsVerifiedInPercentage = designManagementActionUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementRepositoriesSyncedInPercentage(final String designManagementRepositoriesSyncedInPercentage) {
        this.designManagementRepositoriesSyncedInPercentage = designManagementRepositoriesSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusDesignBuilder designManagementRepositoriesVerifiedInPercentage(final String designManagementRepositoriesVerifiedInPercentage) {
        this.designManagementRepositoriesVerifiedInPercentage = designManagementRepositoriesVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusDesign build() {
        return new GitLabGeoNodeStatusDesign(designManagementActionUploadsCount, designManagementActionUploadsChecksumTotalCount, designManagementActionUploadsChecksummedCount, designManagementActionUploadsChecksumFailedCount, designManagementActionUploadsSyncedCount, designManagementActionUploadsFailedCount, designManagementActionUploadsRegistryCount, designManagementActionUploadsVerificationTotalCount, designManagementActionUploadsVerifiedCount, designManagementActionUploadsVerificationFailedCount, designManagementActionUploadsOldestUnsyncedTime, designManagementRepositoriesCount, designManagementRepositoriesChecksumTotalCount, designManagementRepositoriesChecksummedCount, designManagementRepositoriesChecksumFailedCount, designManagementRepositoriesSyncedCount, designManagementRepositoriesFailedCount, designManagementRepositoriesRegistryCount, designManagementRepositoriesVerificationTotalCount, designManagementRepositoriesVerifiedCount, designManagementRepositoriesVerificationFailedCount, designManagementRepositoriesOldestUnsyncedTime, designManagementActionUploadsSyncedInPercentage, designManagementActionUploadsVerifiedInPercentage, designManagementRepositoriesSyncedInPercentage, designManagementRepositoriesVerifiedInPercentage);
    }
}
