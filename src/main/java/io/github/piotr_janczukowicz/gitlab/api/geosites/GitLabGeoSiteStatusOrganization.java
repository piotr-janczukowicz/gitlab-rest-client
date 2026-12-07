package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusOrganization(
        @Nullable Integer organizationDetailUploadsCount,
        @Nullable Integer organizationDetailUploadsChecksumTotalCount,
        @Nullable Integer organizationDetailUploadsChecksummedCount,
        @Nullable Integer organizationDetailUploadsChecksumFailedCount,
        @Nullable Integer organizationDetailUploadsSyncedCount,
        @Nullable Integer organizationDetailUploadsFailedCount,
        @Nullable Integer organizationDetailUploadsRegistryCount,
        @Nullable Integer organizationDetailUploadsVerificationTotalCount,
        @Nullable Integer organizationDetailUploadsVerifiedCount,
        @Nullable Integer organizationDetailUploadsVerificationFailedCount,
        @Nullable Integer organizationDetailUploadsOldestUnsyncedTime,
        @Nullable String organizationDetailUploadsSyncedInPercentage,
        @Nullable String organizationDetailUploadsVerifiedInPercentage) {}
