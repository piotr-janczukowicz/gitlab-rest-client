package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusDesignBuilder {

    private String designManagementActionUploadsCount;
    private String designManagementActionUploadsChecksumTotalCount;
    private String designManagementActionUploadsChecksummedCount;
    private String designManagementActionUploadsChecksumFailedCount;
    private String designManagementActionUploadsSyncedCount;
    private String designManagementActionUploadsFailedCount;
    private String designManagementActionUploadsRegistryCount;
    private String designManagementActionUploadsVerificationTotalCount;
    private String designManagementActionUploadsVerifiedCount;
    private String designManagementActionUploadsVerificationFailedCount;
    private String designManagementActionUploadsOldestUnsyncedTime;
    private String designManagementRepositoriesCount;
    private String designManagementRepositoriesChecksumTotalCount;
    private String designManagementRepositoriesChecksummedCount;
    private String designManagementRepositoriesChecksumFailedCount;
    private String designManagementRepositoriesSyncedCount;
    private String designManagementRepositoriesFailedCount;
    private String designManagementRepositoriesRegistryCount;
    private String designManagementRepositoriesVerificationTotalCount;
    private String designManagementRepositoriesVerifiedCount;
    private String designManagementRepositoriesVerificationFailedCount;
    private String designManagementRepositoriesOldestUnsyncedTime;
    private String designManagementActionUploadsSyncedInPercentage;
    private String designManagementActionUploadsVerifiedInPercentage;
    private String designManagementRepositoriesSyncedInPercentage;
    private String designManagementRepositoriesVerifiedInPercentage;

    private GitLabGeoSiteStatusDesignBuilder() {}

    public static GitLabGeoSiteStatusDesignBuilder builder() {
        return new GitLabGeoSiteStatusDesignBuilder();
    }

    public static GitLabGeoSiteStatusDesignBuilder builder(final GitLabGeoSiteStatusDesign from) {
        return new GitLabGeoSiteStatusDesignBuilder()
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

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsCount(final String designManagementActionUploadsCount) {
        this.designManagementActionUploadsCount = designManagementActionUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsChecksumTotalCount(final String designManagementActionUploadsChecksumTotalCount) {
        this.designManagementActionUploadsChecksumTotalCount = designManagementActionUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsChecksummedCount(final String designManagementActionUploadsChecksummedCount) {
        this.designManagementActionUploadsChecksummedCount = designManagementActionUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsChecksumFailedCount(final String designManagementActionUploadsChecksumFailedCount) {
        this.designManagementActionUploadsChecksumFailedCount = designManagementActionUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsSyncedCount(final String designManagementActionUploadsSyncedCount) {
        this.designManagementActionUploadsSyncedCount = designManagementActionUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsFailedCount(final String designManagementActionUploadsFailedCount) {
        this.designManagementActionUploadsFailedCount = designManagementActionUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsRegistryCount(final String designManagementActionUploadsRegistryCount) {
        this.designManagementActionUploadsRegistryCount = designManagementActionUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsVerificationTotalCount(final String designManagementActionUploadsVerificationTotalCount) {
        this.designManagementActionUploadsVerificationTotalCount = designManagementActionUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsVerifiedCount(final String designManagementActionUploadsVerifiedCount) {
        this.designManagementActionUploadsVerifiedCount = designManagementActionUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsVerificationFailedCount(final String designManagementActionUploadsVerificationFailedCount) {
        this.designManagementActionUploadsVerificationFailedCount = designManagementActionUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsOldestUnsyncedTime(final String designManagementActionUploadsOldestUnsyncedTime) {
        this.designManagementActionUploadsOldestUnsyncedTime = designManagementActionUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesCount(final String designManagementRepositoriesCount) {
        this.designManagementRepositoriesCount = designManagementRepositoriesCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesChecksumTotalCount(final String designManagementRepositoriesChecksumTotalCount) {
        this.designManagementRepositoriesChecksumTotalCount = designManagementRepositoriesChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesChecksummedCount(final String designManagementRepositoriesChecksummedCount) {
        this.designManagementRepositoriesChecksummedCount = designManagementRepositoriesChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesChecksumFailedCount(final String designManagementRepositoriesChecksumFailedCount) {
        this.designManagementRepositoriesChecksumFailedCount = designManagementRepositoriesChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesSyncedCount(final String designManagementRepositoriesSyncedCount) {
        this.designManagementRepositoriesSyncedCount = designManagementRepositoriesSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesFailedCount(final String designManagementRepositoriesFailedCount) {
        this.designManagementRepositoriesFailedCount = designManagementRepositoriesFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesRegistryCount(final String designManagementRepositoriesRegistryCount) {
        this.designManagementRepositoriesRegistryCount = designManagementRepositoriesRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesVerificationTotalCount(final String designManagementRepositoriesVerificationTotalCount) {
        this.designManagementRepositoriesVerificationTotalCount = designManagementRepositoriesVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesVerifiedCount(final String designManagementRepositoriesVerifiedCount) {
        this.designManagementRepositoriesVerifiedCount = designManagementRepositoriesVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesVerificationFailedCount(final String designManagementRepositoriesVerificationFailedCount) {
        this.designManagementRepositoriesVerificationFailedCount = designManagementRepositoriesVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesOldestUnsyncedTime(final String designManagementRepositoriesOldestUnsyncedTime) {
        this.designManagementRepositoriesOldestUnsyncedTime = designManagementRepositoriesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsSyncedInPercentage(final String designManagementActionUploadsSyncedInPercentage) {
        this.designManagementActionUploadsSyncedInPercentage = designManagementActionUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsVerifiedInPercentage(final String designManagementActionUploadsVerifiedInPercentage) {
        this.designManagementActionUploadsVerifiedInPercentage = designManagementActionUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesSyncedInPercentage(final String designManagementRepositoriesSyncedInPercentage) {
        this.designManagementRepositoriesSyncedInPercentage = designManagementRepositoriesSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesVerifiedInPercentage(final String designManagementRepositoriesVerifiedInPercentage) {
        this.designManagementRepositoriesVerifiedInPercentage = designManagementRepositoriesVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusDesign build() {
        return new GitLabGeoSiteStatusDesign(designManagementActionUploadsCount, designManagementActionUploadsChecksumTotalCount, designManagementActionUploadsChecksummedCount, designManagementActionUploadsChecksumFailedCount, designManagementActionUploadsSyncedCount, designManagementActionUploadsFailedCount, designManagementActionUploadsRegistryCount, designManagementActionUploadsVerificationTotalCount, designManagementActionUploadsVerifiedCount, designManagementActionUploadsVerificationFailedCount, designManagementActionUploadsOldestUnsyncedTime, designManagementRepositoriesCount, designManagementRepositoriesChecksumTotalCount, designManagementRepositoriesChecksummedCount, designManagementRepositoriesChecksumFailedCount, designManagementRepositoriesSyncedCount, designManagementRepositoriesFailedCount, designManagementRepositoriesRegistryCount, designManagementRepositoriesVerificationTotalCount, designManagementRepositoriesVerifiedCount, designManagementRepositoriesVerificationFailedCount, designManagementRepositoriesOldestUnsyncedTime, designManagementActionUploadsSyncedInPercentage, designManagementActionUploadsVerifiedInPercentage, designManagementRepositoriesSyncedInPercentage, designManagementRepositoriesVerifiedInPercentage);
    }
}
