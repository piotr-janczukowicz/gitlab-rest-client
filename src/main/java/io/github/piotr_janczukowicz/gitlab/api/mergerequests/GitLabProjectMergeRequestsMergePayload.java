package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMergeRequestsMergePayload(
        @Nullable String mergeCommitMessage,
        @Nullable String squashCommitMessage,
        @Nullable Boolean shouldRemoveSourceBranch,
        @Deprecated @Nullable Boolean mergeWhenPipelineSucceeds,
        @Nullable Boolean autoMerge,
        @Nullable String sha,
        @Nullable Boolean squash,
        @Nullable Boolean skipMergeTrain) {}
