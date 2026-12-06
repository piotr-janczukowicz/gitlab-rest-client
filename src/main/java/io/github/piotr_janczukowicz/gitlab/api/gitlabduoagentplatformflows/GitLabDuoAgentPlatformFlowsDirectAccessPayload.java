package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsDirectAccessPayload(
        @Nullable String workflowDefinition,
        @Nullable String rootNamespaceId,
        @Nullable String projectId) {}
