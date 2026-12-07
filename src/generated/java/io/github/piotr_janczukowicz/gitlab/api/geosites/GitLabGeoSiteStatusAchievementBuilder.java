package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusAchievementBuilder {

    private Integer achievementUploadsCount;
    private Integer achievementUploadsChecksumTotalCount;
    private Integer achievementUploadsChecksummedCount;
    private Integer achievementUploadsChecksumFailedCount;
    private Integer achievementUploadsSyncedCount;
    private Integer achievementUploadsFailedCount;
    private Integer achievementUploadsRegistryCount;
    private Integer achievementUploadsVerificationTotalCount;
    private Integer achievementUploadsVerifiedCount;
    private Integer achievementUploadsVerificationFailedCount;
    private Integer achievementUploadsOldestUnsyncedTime;
    private String achievementUploadsSyncedInPercentage;
    private String achievementUploadsVerifiedInPercentage;

    private GitLabGeoSiteStatusAchievementBuilder() {}

    public static GitLabGeoSiteStatusAchievementBuilder builder() {
        return new GitLabGeoSiteStatusAchievementBuilder();
    }

    public static GitLabGeoSiteStatusAchievementBuilder builder(final GitLabGeoSiteStatusAchievement from) {
        return new GitLabGeoSiteStatusAchievementBuilder()
                .achievementUploadsCount(from.achievementUploadsCount())
                .achievementUploadsChecksumTotalCount(from.achievementUploadsChecksumTotalCount())
                .achievementUploadsChecksummedCount(from.achievementUploadsChecksummedCount())
                .achievementUploadsChecksumFailedCount(from.achievementUploadsChecksumFailedCount())
                .achievementUploadsSyncedCount(from.achievementUploadsSyncedCount())
                .achievementUploadsFailedCount(from.achievementUploadsFailedCount())
                .achievementUploadsRegistryCount(from.achievementUploadsRegistryCount())
                .achievementUploadsVerificationTotalCount(from.achievementUploadsVerificationTotalCount())
                .achievementUploadsVerifiedCount(from.achievementUploadsVerifiedCount())
                .achievementUploadsVerificationFailedCount(from.achievementUploadsVerificationFailedCount())
                .achievementUploadsOldestUnsyncedTime(from.achievementUploadsOldestUnsyncedTime())
                .achievementUploadsSyncedInPercentage(from.achievementUploadsSyncedInPercentage())
                .achievementUploadsVerifiedInPercentage(from.achievementUploadsVerifiedInPercentage());
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsCount(final Integer achievementUploadsCount) {
        this.achievementUploadsCount = achievementUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsChecksumTotalCount(final Integer achievementUploadsChecksumTotalCount) {
        this.achievementUploadsChecksumTotalCount = achievementUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsChecksummedCount(final Integer achievementUploadsChecksummedCount) {
        this.achievementUploadsChecksummedCount = achievementUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsChecksumFailedCount(final Integer achievementUploadsChecksumFailedCount) {
        this.achievementUploadsChecksumFailedCount = achievementUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsSyncedCount(final Integer achievementUploadsSyncedCount) {
        this.achievementUploadsSyncedCount = achievementUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsFailedCount(final Integer achievementUploadsFailedCount) {
        this.achievementUploadsFailedCount = achievementUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsRegistryCount(final Integer achievementUploadsRegistryCount) {
        this.achievementUploadsRegistryCount = achievementUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsVerificationTotalCount(final Integer achievementUploadsVerificationTotalCount) {
        this.achievementUploadsVerificationTotalCount = achievementUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsVerifiedCount(final Integer achievementUploadsVerifiedCount) {
        this.achievementUploadsVerifiedCount = achievementUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsVerificationFailedCount(final Integer achievementUploadsVerificationFailedCount) {
        this.achievementUploadsVerificationFailedCount = achievementUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsOldestUnsyncedTime(final Integer achievementUploadsOldestUnsyncedTime) {
        this.achievementUploadsOldestUnsyncedTime = achievementUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsSyncedInPercentage(final String achievementUploadsSyncedInPercentage) {
        this.achievementUploadsSyncedInPercentage = achievementUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsVerifiedInPercentage(final String achievementUploadsVerifiedInPercentage) {
        this.achievementUploadsVerifiedInPercentage = achievementUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusAchievement build() {
        return new GitLabGeoSiteStatusAchievement(achievementUploadsCount, achievementUploadsChecksumTotalCount, achievementUploadsChecksummedCount, achievementUploadsChecksumFailedCount, achievementUploadsSyncedCount, achievementUploadsFailedCount, achievementUploadsRegistryCount, achievementUploadsVerificationTotalCount, achievementUploadsVerifiedCount, achievementUploadsVerificationFailedCount, achievementUploadsOldestUnsyncedTime, achievementUploadsSyncedInPercentage, achievementUploadsVerifiedInPercentage);
    }
}
