package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusAbuse(
        @Nullable String abuseReportUploadsCount,
        @Nullable String abuseReportUploadsChecksumTotalCount,
        @Nullable String abuseReportUploadsChecksummedCount,
        @Nullable String abuseReportUploadsChecksumFailedCount,
        @Nullable String abuseReportUploadsSyncedCount,
        @Nullable String abuseReportUploadsFailedCount,
        @Nullable String abuseReportUploadsRegistryCount,
        @Nullable String abuseReportUploadsVerificationTotalCount,
        @Nullable String abuseReportUploadsVerifiedCount,
        @Nullable String abuseReportUploadsVerificationFailedCount,
        @Nullable String abuseReportUploadsOldestUnsyncedTime,
        @Nullable String abuseReportUploadsSyncedInPercentage,
        @Nullable String abuseReportUploadsVerifiedInPercentage) {}
