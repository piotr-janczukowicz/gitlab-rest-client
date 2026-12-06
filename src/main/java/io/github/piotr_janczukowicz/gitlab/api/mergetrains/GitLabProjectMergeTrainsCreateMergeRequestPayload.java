package io.github.piotr_janczukowicz.gitlab.api.mergetrains;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMergeTrainsCreateMergeRequestPayload(
        @Nullable String sha,
        @Nullable Boolean squash,
        @Deprecated @Nullable Boolean whenPipelineSucceeds,
        @Nullable Boolean autoMerge) {}
