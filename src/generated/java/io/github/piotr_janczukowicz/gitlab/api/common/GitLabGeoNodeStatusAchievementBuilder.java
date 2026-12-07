package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusAchievementBuilder {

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

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsCount(final Integer achievementUploadsCount) {
        this.achievementUploadsCount = achievementUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsChecksumTotalCount(final Integer achievementUploadsChecksumTotalCount) {
        this.achievementUploadsChecksumTotalCount = achievementUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsChecksummedCount(final Integer achievementUploadsChecksummedCount) {
        this.achievementUploadsChecksummedCount = achievementUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsChecksumFailedCount(final Integer achievementUploadsChecksumFailedCount) {
        this.achievementUploadsChecksumFailedCount = achievementUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsSyncedCount(final Integer achievementUploadsSyncedCount) {
        this.achievementUploadsSyncedCount = achievementUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsFailedCount(final Integer achievementUploadsFailedCount) {
        this.achievementUploadsFailedCount = achievementUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsRegistryCount(final Integer achievementUploadsRegistryCount) {
        this.achievementUploadsRegistryCount = achievementUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsVerificationTotalCount(final Integer achievementUploadsVerificationTotalCount) {
        this.achievementUploadsVerificationTotalCount = achievementUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsVerifiedCount(final Integer achievementUploadsVerifiedCount) {
        this.achievementUploadsVerifiedCount = achievementUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsVerificationFailedCount(final Integer achievementUploadsVerificationFailedCount) {
        this.achievementUploadsVerificationFailedCount = achievementUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAchievementBuilder achievementUploadsOldestUnsyncedTime(final Integer achievementUploadsOldestUnsyncedTime) {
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
