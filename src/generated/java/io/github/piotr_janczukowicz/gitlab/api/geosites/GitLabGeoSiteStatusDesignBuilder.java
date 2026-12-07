package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusDesignBuilder {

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

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsCount(final Integer designManagementActionUploadsCount) {
        this.designManagementActionUploadsCount = designManagementActionUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsChecksumTotalCount(final Integer designManagementActionUploadsChecksumTotalCount) {
        this.designManagementActionUploadsChecksumTotalCount = designManagementActionUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsChecksummedCount(final Integer designManagementActionUploadsChecksummedCount) {
        this.designManagementActionUploadsChecksummedCount = designManagementActionUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsChecksumFailedCount(final Integer designManagementActionUploadsChecksumFailedCount) {
        this.designManagementActionUploadsChecksumFailedCount = designManagementActionUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsSyncedCount(final Integer designManagementActionUploadsSyncedCount) {
        this.designManagementActionUploadsSyncedCount = designManagementActionUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsFailedCount(final Integer designManagementActionUploadsFailedCount) {
        this.designManagementActionUploadsFailedCount = designManagementActionUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsRegistryCount(final Integer designManagementActionUploadsRegistryCount) {
        this.designManagementActionUploadsRegistryCount = designManagementActionUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsVerificationTotalCount(final Integer designManagementActionUploadsVerificationTotalCount) {
        this.designManagementActionUploadsVerificationTotalCount = designManagementActionUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsVerifiedCount(final Integer designManagementActionUploadsVerifiedCount) {
        this.designManagementActionUploadsVerifiedCount = designManagementActionUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsVerificationFailedCount(final Integer designManagementActionUploadsVerificationFailedCount) {
        this.designManagementActionUploadsVerificationFailedCount = designManagementActionUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementActionUploadsOldestUnsyncedTime(final Integer designManagementActionUploadsOldestUnsyncedTime) {
        this.designManagementActionUploadsOldestUnsyncedTime = designManagementActionUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesCount(final Integer designManagementRepositoriesCount) {
        this.designManagementRepositoriesCount = designManagementRepositoriesCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesChecksumTotalCount(final Integer designManagementRepositoriesChecksumTotalCount) {
        this.designManagementRepositoriesChecksumTotalCount = designManagementRepositoriesChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesChecksummedCount(final Integer designManagementRepositoriesChecksummedCount) {
        this.designManagementRepositoriesChecksummedCount = designManagementRepositoriesChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesChecksumFailedCount(final Integer designManagementRepositoriesChecksumFailedCount) {
        this.designManagementRepositoriesChecksumFailedCount = designManagementRepositoriesChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesSyncedCount(final Integer designManagementRepositoriesSyncedCount) {
        this.designManagementRepositoriesSyncedCount = designManagementRepositoriesSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesFailedCount(final Integer designManagementRepositoriesFailedCount) {
        this.designManagementRepositoriesFailedCount = designManagementRepositoriesFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesRegistryCount(final Integer designManagementRepositoriesRegistryCount) {
        this.designManagementRepositoriesRegistryCount = designManagementRepositoriesRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesVerificationTotalCount(final Integer designManagementRepositoriesVerificationTotalCount) {
        this.designManagementRepositoriesVerificationTotalCount = designManagementRepositoriesVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesVerifiedCount(final Integer designManagementRepositoriesVerifiedCount) {
        this.designManagementRepositoriesVerifiedCount = designManagementRepositoriesVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesVerificationFailedCount(final Integer designManagementRepositoriesVerificationFailedCount) {
        this.designManagementRepositoriesVerificationFailedCount = designManagementRepositoriesVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDesignBuilder designManagementRepositoriesOldestUnsyncedTime(final Integer designManagementRepositoriesOldestUnsyncedTime) {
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
