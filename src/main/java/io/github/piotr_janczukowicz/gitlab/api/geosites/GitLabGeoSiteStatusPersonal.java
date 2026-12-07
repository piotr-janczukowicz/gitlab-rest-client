package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusPersonal(
        @Nullable Integer personalSnippetUploadsCount,
        @Nullable Integer personalSnippetUploadsChecksumTotalCount,
        @Nullable Integer personalSnippetUploadsChecksummedCount,
        @Nullable Integer personalSnippetUploadsChecksumFailedCount,
        @Nullable Integer personalSnippetUploadsSyncedCount,
        @Nullable Integer personalSnippetUploadsFailedCount,
        @Nullable Integer personalSnippetUploadsRegistryCount,
        @Nullable Integer personalSnippetUploadsVerificationTotalCount,
        @Nullable Integer personalSnippetUploadsVerifiedCount,
        @Nullable Integer personalSnippetUploadsVerificationFailedCount,
        @Nullable Integer personalSnippetUploadsOldestUnsyncedTime,
        @Nullable String personalSnippetUploadsSyncedInPercentage,
        @Nullable String personalSnippetUploadsVerifiedInPercentage) {}
