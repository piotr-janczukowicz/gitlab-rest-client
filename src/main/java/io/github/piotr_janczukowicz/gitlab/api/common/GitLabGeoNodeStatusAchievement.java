package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoNodeStatusAchievement(
        @Nullable String achievementUploadsCount,
        @Nullable String achievementUploadsChecksumTotalCount,
        @Nullable String achievementUploadsChecksummedCount,
        @Nullable String achievementUploadsChecksumFailedCount,
        @Nullable String achievementUploadsSyncedCount,
        @Nullable String achievementUploadsFailedCount,
        @Nullable String achievementUploadsRegistryCount,
        @Nullable String achievementUploadsVerificationTotalCount,
        @Nullable String achievementUploadsVerifiedCount,
        @Nullable String achievementUploadsVerificationFailedCount,
        @Nullable String achievementUploadsOldestUnsyncedTime,
        @Nullable String achievementUploadsSyncedInPercentage,
        @Nullable String achievementUploadsVerifiedInPercentage) {}
