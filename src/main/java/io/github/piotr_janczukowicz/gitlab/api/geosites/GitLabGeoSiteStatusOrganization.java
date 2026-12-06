package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusOrganization(
        @Nullable String organizationDetailUploadsCount,
        @Nullable String organizationDetailUploadsChecksumTotalCount,
        @Nullable String organizationDetailUploadsChecksummedCount,
        @Nullable String organizationDetailUploadsChecksumFailedCount,
        @Nullable String organizationDetailUploadsSyncedCount,
        @Nullable String organizationDetailUploadsFailedCount,
        @Nullable String organizationDetailUploadsRegistryCount,
        @Nullable String organizationDetailUploadsVerificationTotalCount,
        @Nullable String organizationDetailUploadsVerifiedCount,
        @Nullable String organizationDetailUploadsVerificationFailedCount,
        @Nullable String organizationDetailUploadsOldestUnsyncedTime,
        @Nullable String organizationDetailUploadsSyncedInPercentage,
        @Nullable String organizationDetailUploadsVerifiedInPercentage) {}
