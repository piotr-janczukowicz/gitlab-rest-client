package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusPersonal(
        @Nullable String personalSnippetUploadsCount,
        @Nullable String personalSnippetUploadsChecksumTotalCount,
        @Nullable String personalSnippetUploadsChecksummedCount,
        @Nullable String personalSnippetUploadsChecksumFailedCount,
        @Nullable String personalSnippetUploadsSyncedCount,
        @Nullable String personalSnippetUploadsFailedCount,
        @Nullable String personalSnippetUploadsRegistryCount,
        @Nullable String personalSnippetUploadsVerificationTotalCount,
        @Nullable String personalSnippetUploadsVerifiedCount,
        @Nullable String personalSnippetUploadsVerificationFailedCount,
        @Nullable String personalSnippetUploadsOldestUnsyncedTime,
        @Nullable String personalSnippetUploadsSyncedInPercentage,
        @Nullable String personalSnippetUploadsVerifiedInPercentage) {}
