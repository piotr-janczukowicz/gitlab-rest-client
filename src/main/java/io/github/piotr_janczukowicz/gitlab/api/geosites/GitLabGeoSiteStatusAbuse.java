package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusAbuse(
        @Nullable Integer abuseReportUploadsCount,
        @Nullable Integer abuseReportUploadsChecksumTotalCount,
        @Nullable Integer abuseReportUploadsChecksummedCount,
        @Nullable Integer abuseReportUploadsChecksumFailedCount,
        @Nullable Integer abuseReportUploadsSyncedCount,
        @Nullable Integer abuseReportUploadsFailedCount,
        @Nullable Integer abuseReportUploadsRegistryCount,
        @Nullable Integer abuseReportUploadsVerificationTotalCount,
        @Nullable Integer abuseReportUploadsVerifiedCount,
        @Nullable Integer abuseReportUploadsVerificationFailedCount,
        @Nullable Integer abuseReportUploadsOldestUnsyncedTime,
        @Nullable String abuseReportUploadsSyncedInPercentage,
        @Nullable String abuseReportUploadsVerifiedInPercentage) {}
