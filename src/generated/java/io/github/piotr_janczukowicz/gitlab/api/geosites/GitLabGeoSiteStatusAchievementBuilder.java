package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusAchievementBuilder {

    private String achievementUploadsCount;
    private String achievementUploadsChecksumTotalCount;
    private String achievementUploadsChecksummedCount;
    private String achievementUploadsChecksumFailedCount;
    private String achievementUploadsSyncedCount;
    private String achievementUploadsFailedCount;
    private String achievementUploadsRegistryCount;
    private String achievementUploadsVerificationTotalCount;
    private String achievementUploadsVerifiedCount;
    private String achievementUploadsVerificationFailedCount;
    private String achievementUploadsOldestUnsyncedTime;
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

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsCount(final String achievementUploadsCount) {
        this.achievementUploadsCount = achievementUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsChecksumTotalCount(final String achievementUploadsChecksumTotalCount) {
        this.achievementUploadsChecksumTotalCount = achievementUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsChecksummedCount(final String achievementUploadsChecksummedCount) {
        this.achievementUploadsChecksummedCount = achievementUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsChecksumFailedCount(final String achievementUploadsChecksumFailedCount) {
        this.achievementUploadsChecksumFailedCount = achievementUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsSyncedCount(final String achievementUploadsSyncedCount) {
        this.achievementUploadsSyncedCount = achievementUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsFailedCount(final String achievementUploadsFailedCount) {
        this.achievementUploadsFailedCount = achievementUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsRegistryCount(final String achievementUploadsRegistryCount) {
        this.achievementUploadsRegistryCount = achievementUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsVerificationTotalCount(final String achievementUploadsVerificationTotalCount) {
        this.achievementUploadsVerificationTotalCount = achievementUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsVerifiedCount(final String achievementUploadsVerifiedCount) {
        this.achievementUploadsVerifiedCount = achievementUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsVerificationFailedCount(final String achievementUploadsVerificationFailedCount) {
        this.achievementUploadsVerificationFailedCount = achievementUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAchievementBuilder achievementUploadsOldestUnsyncedTime(final String achievementUploadsOldestUnsyncedTime) {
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
