package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAiDuoWorkflowsCheckpointWrite(
        @Nullable Long id,
        @Nullable String threadTs,
        @Nullable String task,
        @Nullable Integer idx,
        @Nullable String channel,
        @Nullable String writeType,
        @Nullable String data) {}
