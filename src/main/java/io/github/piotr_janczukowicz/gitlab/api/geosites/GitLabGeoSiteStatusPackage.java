package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusPackage(
        @Nullable String packageFilesCount,
        @Nullable String packageFilesChecksumTotalCount,
        @Nullable String packageFilesChecksummedCount,
        @Nullable String packageFilesChecksumFailedCount,
        @Nullable String packageFilesSyncedCount,
        @Nullable String packageFilesFailedCount,
        @Nullable String packageFilesRegistryCount,
        @Nullable String packageFilesVerificationTotalCount,
        @Nullable String packageFilesVerifiedCount,
        @Nullable String packageFilesVerificationFailedCount,
        @Nullable String packageFilesOldestUnsyncedTime,
        @Nullable String packageFilesSyncedInPercentage,
        @Nullable String packageFilesVerifiedInPercentage) {}
