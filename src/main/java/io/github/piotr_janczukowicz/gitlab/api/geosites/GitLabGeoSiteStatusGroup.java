package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusGroup(
        @Nullable String groupUploadsCount,
        @Nullable String groupUploadsChecksumTotalCount,
        @Nullable String groupUploadsChecksummedCount,
        @Nullable String groupUploadsChecksumFailedCount,
        @Nullable String groupUploadsSyncedCount,
        @Nullable String groupUploadsFailedCount,
        @Nullable String groupUploadsRegistryCount,
        @Nullable String groupUploadsVerificationTotalCount,
        @Nullable String groupUploadsVerifiedCount,
        @Nullable String groupUploadsVerificationFailedCount,
        @Nullable String groupUploadsOldestUnsyncedTime,
        @Nullable String groupWikiRepositoriesCount,
        @Nullable String groupWikiRepositoriesChecksumTotalCount,
        @Nullable String groupWikiRepositoriesChecksummedCount,
        @Nullable String groupWikiRepositoriesChecksumFailedCount,
        @Nullable String groupWikiRepositoriesSyncedCount,
        @Nullable String groupWikiRepositoriesFailedCount,
        @Nullable String groupWikiRepositoriesRegistryCount,
        @Nullable String groupWikiRepositoriesVerificationTotalCount,
        @Nullable String groupWikiRepositoriesVerifiedCount,
        @Nullable String groupWikiRepositoriesVerificationFailedCount,
        @Nullable String groupWikiRepositoriesOldestUnsyncedTime,
        @Nullable String groupUploadsSyncedInPercentage,
        @Nullable String groupUploadsVerifiedInPercentage,
        @Nullable String groupWikiRepositoriesSyncedInPercentage,
        @Nullable String groupWikiRepositoriesVerifiedInPercentage) {}
