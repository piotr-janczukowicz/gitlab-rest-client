package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingMerge(
        @Nullable String mergeRequestDiffDownloadRequestLimit,
        @Nullable String mergeRequestNotesIndexUnauthenticatedLimit,
        @Nullable String mergeRequestsCreateLimit,
        @Nullable String mergeRequestsMergeRefLimit,
        @Nullable String mergeRequestsRebaseLimit,
        @Nullable String mergeRequestsReadDiffsLimit,
        @Nullable String mergeRequestsUpdateLimit,
        @Nullable String mergeRequestDiffsPageRequestLimit,
        @Nullable String mergeRequestDiffResourcesRequestLimit,
        @Nullable String mergeTrainRemovalLimitPerUser,
        @Nullable String mergeRequestBranchesAutocompleteRequestLimit,
        @Nullable String mergeRequestBranchesAutocompleteUnauthenticatedRequestLimit,
        @Nullable String mergeRequestClosesIssuesRequestLimit) {}
