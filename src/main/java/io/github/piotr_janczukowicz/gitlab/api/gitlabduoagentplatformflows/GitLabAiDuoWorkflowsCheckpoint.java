package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAiDuoWorkflowsCheckpoint(
        @Nullable Long id,
        @Nullable String threadTs,
        @Nullable String parentTs,
        @Nullable String checkpointNs,

        @Nullable Map<String, Object> checkpoint,
        @Nullable String compressedCheckpoint,
        @Nullable List<GitLabAiDuoWorkflowsCheckpointWrite> checkpointWrites,
        @Nullable Integer currentThread,

        @Nullable Map<String, Object> metadata) {}
