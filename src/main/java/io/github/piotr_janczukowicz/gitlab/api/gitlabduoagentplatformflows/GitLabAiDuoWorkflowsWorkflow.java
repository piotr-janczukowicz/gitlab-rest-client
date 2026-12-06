package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAiDuoWorkflowsWorkflow(
        @Nullable Long id,
        @Nullable String webUrl,
        @Nullable Long projectId,
        @Nullable Long namespaceId,
        @Nullable Long serviceAccountId,
        @Nullable List<Long> agentPrivileges,
        @Nullable List<String> agentPrivilegesNames,
        @Nullable List<Long> preApprovedAgentPrivileges,
        @Nullable List<String> preApprovedAgentPrivilegesNames,
        @Nullable String workflowDefinition,
        @Nullable String status,
        @Nullable String summary,
        @Nullable String title,
        @Nullable Boolean allowAgentToRequestUser,
        @Nullable String image,
        @Nullable String environment,
        @Nullable Long aiCatalogItemVersionId,

        @Nullable Map<String, Object> workload,
        @Nullable Boolean mcpEnabled,
        @Nullable Boolean incrementalCheckpointsEnabled,
        @Nullable String gitlabUrl) {}
