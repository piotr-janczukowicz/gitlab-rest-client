package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAiDuoWorkflowsEvent(
        @Nullable Long id,
        @Nullable String correlationId,
        @Nullable String eventType,
        @Nullable String eventStatus,
        @Nullable String message) {}
