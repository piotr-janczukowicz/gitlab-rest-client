package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusAchievement(
        @Nullable Integer achievementUploadsCount,
        @Nullable Integer achievementUploadsChecksumTotalCount,
        @Nullable Integer achievementUploadsChecksummedCount,
        @Nullable Integer achievementUploadsChecksumFailedCount,
        @Nullable Integer achievementUploadsSyncedCount,
        @Nullable Integer achievementUploadsFailedCount,
        @Nullable Integer achievementUploadsRegistryCount,
        @Nullable Integer achievementUploadsVerificationTotalCount,
        @Nullable Integer achievementUploadsVerifiedCount,
        @Nullable Integer achievementUploadsVerificationFailedCount,
        @Nullable Integer achievementUploadsOldestUnsyncedTime,
        @Nullable String achievementUploadsSyncedInPercentage,
        @Nullable String achievementUploadsVerifiedInPercentage) {}
