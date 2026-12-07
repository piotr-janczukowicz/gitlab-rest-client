package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusPackage(
        @Nullable Integer packageFilesCount,
        @Nullable Integer packageFilesChecksumTotalCount,
        @Nullable Integer packageFilesChecksummedCount,
        @Nullable Integer packageFilesChecksumFailedCount,
        @Nullable Integer packageFilesSyncedCount,
        @Nullable Integer packageFilesFailedCount,
        @Nullable Integer packageFilesRegistryCount,
        @Nullable Integer packageFilesVerificationTotalCount,
        @Nullable Integer packageFilesVerifiedCount,
        @Nullable Integer packageFilesVerificationFailedCount,
        @Nullable Integer packageFilesOldestUnsyncedTime,
        @Nullable String packageFilesSyncedInPercentage,
        @Nullable String packageFilesVerifiedInPercentage) {}
