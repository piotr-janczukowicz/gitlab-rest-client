package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusCi(
        @Nullable Integer ciSecureFilesCount,
        @Nullable Integer ciSecureFilesChecksumTotalCount,
        @Nullable Integer ciSecureFilesChecksummedCount,
        @Nullable Integer ciSecureFilesChecksumFailedCount,
        @Nullable Integer ciSecureFilesSyncedCount,
        @Nullable Integer ciSecureFilesFailedCount,
        @Nullable Integer ciSecureFilesRegistryCount,
        @Nullable Integer ciSecureFilesVerificationTotalCount,
        @Nullable Integer ciSecureFilesVerifiedCount,
        @Nullable Integer ciSecureFilesVerificationFailedCount,
        @Nullable Integer ciSecureFilesOldestUnsyncedTime,
        @Nullable String ciSecureFilesSyncedInPercentage,
        @Nullable String ciSecureFilesVerifiedInPercentage) {}
