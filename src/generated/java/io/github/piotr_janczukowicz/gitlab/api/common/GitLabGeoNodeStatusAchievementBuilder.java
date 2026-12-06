package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusAchievementBuilder {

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

    private GitLabGeoNodeStatusAchievementBuilder() {}

    public static GitLabGeoNodeStatusAchievementBuilder builder() {
        return new GitLabGeoNodeStatusAchievementBuilder();
    }

    public static GitLabGeoNodeStatusAchievementBuilder builder(final GitLabGeoNodeStatusAchievement from) {
        return new GitLabGeoNodeStatusAchievementBuilder()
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

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsCount(final String achievementUploadsCount) {
        this.achievementUploadsCount = achievementUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsChecksumTotalCount(final String achievementUploadsChecksumTotalCount) {
        this.achievementUploadsChecksumTotalCount = achievementUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsChecksummedCount(final String achievementUploadsChecksummedCount) {
        this.achievementUploadsChecksummedCount = achievementUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsChecksumFailedCount(final String achievementUploadsChecksumFailedCount) {
        this.achievementUploadsChecksumFailedCount = achievementUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsSyncedCount(final String achievementUploadsSyncedCount) {
        this.achievementUploadsSyncedCount = achievementUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsFailedCount(final String achievementUploadsFailedCount) {
        this.achievementUploadsFailedCount = achievementUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsRegistryCount(final String achievementUploadsRegistryCount) {
        this.achievementUploadsRegistryCount = achievementUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsVerificationTotalCount(final String achievementUploadsVerificationTotalCount) {
        this.achievementUploadsVerificationTotalCount = achievementUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsVerifiedCount(final String achievementUploadsVerifiedCount) {
        this.achievementUploadsVerifiedCount = achievementUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsVerificationFailedCount(final String achievementUploadsVerificationFailedCount) {
        this.achievementUploadsVerificationFailedCount = achievementUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsOldestUnsyncedTime(final String achievementUploadsOldestUnsyncedTime) {
        this.achievementUploadsOldestUnsyncedTime = achievementUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsSyncedInPercentage(final String achievementUploadsSyncedInPercentage) {
        this.achievementUploadsSyncedInPercentage = achievementUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsVerifiedInPercentage(final String achievementUploadsVerifiedInPercentage) {
        this.achievementUploadsVerifiedInPercentage = achievementUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusAchievement build() {
        return new GitLabGeoNodeStatusAchievement(achievementUploadsCount, achievementUploadsChecksumTotalCount, achievementUploadsChecksummedCount, achievementUploadsChecksumFailedCount, achievementUploadsSyncedCount, achievementUploadsFailedCount, achievementUploadsRegistryCount, achievementUploadsVerificationTotalCount, achievementUploadsVerifiedCount, achievementUploadsVerificationFailedCount, achievementUploadsOldestUnsyncedTime, achievementUploadsSyncedInPercentage, achievementUploadsVerifiedInPercentage);
    }
}
