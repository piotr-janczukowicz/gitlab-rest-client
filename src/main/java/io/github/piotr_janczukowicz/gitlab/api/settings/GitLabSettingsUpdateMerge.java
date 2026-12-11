package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateMerge(
        @Nullable Integer mergeRequestNotesIndexUnauthenticatedLimit,
        @Nullable Integer mergeRequestsCreateLimit,
        @Nullable Integer mergeRequestsMergeRefLimit,
        @Nullable Integer mergeRequestsRebaseLimit,
        @Nullable Integer mergeRequestsReadDiffsLimit,
        @Nullable Integer mergeTrainRemovalLimitPerUser,
        @Nullable String mergeRequestDiffDownloadRequestLimit,
        @Nullable String mergeRequestsUpdateLimit,
        @Nullable String mergeRequestDiffsPageRequestLimit,
        @Nullable String mergeRequestDiffResourcesRequestLimit,
        @Nullable Integer mergeRequestBranchesAutocompleteRequestLimit,
        @Nullable Integer mergeRequestBranchesAutocompleteUnauthenticatedRequestLimit,
        @Nullable Integer mergeRequestClosesIssuesRequestLimit) {}
