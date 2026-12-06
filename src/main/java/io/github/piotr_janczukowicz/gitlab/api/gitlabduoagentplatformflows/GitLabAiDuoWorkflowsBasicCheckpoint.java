package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAiDuoWorkflowsBasicCheckpoint(
        @Nullable Long id,
        @Nullable String threadTs,
        @Nullable String parentTs,
        @Nullable String checkpointNs) {}
