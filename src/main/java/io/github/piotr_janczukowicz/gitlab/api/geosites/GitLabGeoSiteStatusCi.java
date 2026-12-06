package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusCi(
        @Nullable String ciSecureFilesCount,
        @Nullable String ciSecureFilesChecksumTotalCount,
        @Nullable String ciSecureFilesChecksummedCount,
        @Nullable String ciSecureFilesChecksumFailedCount,
        @Nullable String ciSecureFilesSyncedCount,
        @Nullable String ciSecureFilesFailedCount,
        @Nullable String ciSecureFilesRegistryCount,
        @Nullable String ciSecureFilesVerificationTotalCount,
        @Nullable String ciSecureFilesVerifiedCount,
        @Nullable String ciSecureFilesVerificationFailedCount,
        @Nullable String ciSecureFilesOldestUnsyncedTime,
        @Nullable String ciSecureFilesSyncedInPercentage,
        @Nullable String ciSecureFilesVerifiedInPercentage) {}
