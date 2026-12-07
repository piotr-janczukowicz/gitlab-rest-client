package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusGroup(
        @Nullable Integer groupUploadsCount,
        @Nullable Integer groupUploadsChecksumTotalCount,
        @Nullable Integer groupUploadsChecksummedCount,
        @Nullable Integer groupUploadsChecksumFailedCount,
        @Nullable Integer groupUploadsSyncedCount,
        @Nullable Integer groupUploadsFailedCount,
        @Nullable Integer groupUploadsRegistryCount,
        @Nullable Integer groupUploadsVerificationTotalCount,
        @Nullable Integer groupUploadsVerifiedCount,
        @Nullable Integer groupUploadsVerificationFailedCount,
        @Nullable Integer groupUploadsOldestUnsyncedTime,
        @Nullable Integer groupWikiRepositoriesCount,
        @Nullable Integer groupWikiRepositoriesChecksumTotalCount,
        @Nullable Integer groupWikiRepositoriesChecksummedCount,
        @Nullable Integer groupWikiRepositoriesChecksumFailedCount,
        @Nullable Integer groupWikiRepositoriesSyncedCount,
        @Nullable Integer groupWikiRepositoriesFailedCount,
        @Nullable Integer groupWikiRepositoriesRegistryCount,
        @Nullable Integer groupWikiRepositoriesVerificationTotalCount,
        @Nullable Integer groupWikiRepositoriesVerifiedCount,
        @Nullable Integer groupWikiRepositoriesVerificationFailedCount,
        @Nullable Integer groupWikiRepositoriesOldestUnsyncedTime,
        @Nullable String groupUploadsSyncedInPercentage,
        @Nullable String groupUploadsVerifiedInPercentage,
        @Nullable String groupWikiRepositoriesSyncedInPercentage,
        @Nullable String groupWikiRepositoriesVerifiedInPercentage) {}
