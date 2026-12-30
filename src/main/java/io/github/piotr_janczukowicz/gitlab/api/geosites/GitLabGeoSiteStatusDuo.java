package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusDuo(
        @Nullable Integer duoWorkflowsSessionFilesCount,
        @Nullable Integer duoWorkflowsSessionFilesChecksumTotalCount,
        @Nullable Integer duoWorkflowsSessionFilesChecksummedCount,
        @Nullable Integer duoWorkflowsSessionFilesChecksumFailedCount,
        @Nullable Integer duoWorkflowsSessionFilesSyncedCount,
        @Nullable Integer duoWorkflowsSessionFilesFailedCount,
        @Nullable Integer duoWorkflowsSessionFilesRegistryCount,
        @Nullable Integer duoWorkflowsSessionFilesVerificationTotalCount,
        @Nullable Integer duoWorkflowsSessionFilesVerifiedCount,
        @Nullable Integer duoWorkflowsSessionFilesVerificationFailedCount,
        @Nullable Integer duoWorkflowsSessionFilesOldestUnsyncedTime,
        @Nullable String duoWorkflowsSessionFilesSyncedInPercentage,
        @Nullable String duoWorkflowsSessionFilesVerifiedInPercentage) {}
