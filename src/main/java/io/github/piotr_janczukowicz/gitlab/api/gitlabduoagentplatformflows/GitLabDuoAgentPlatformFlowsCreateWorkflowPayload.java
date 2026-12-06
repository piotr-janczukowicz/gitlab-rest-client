package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsCreateWorkflowPayload(
        @Nullable String projectId,
        @Nullable String namespaceId,
        @Nullable Long aiCatalogItemConsumerId,
        @Nullable Boolean startWorkflow,
        @Nullable String goal,
        @Nullable List<Integer> agentPrivileges,
        @Nullable List<Long> preApprovedAgentPrivileges,
        @Nullable String workflowDefinition,
        @Nullable Boolean allowAgentToRequestUser,
        @Nullable String image,
        @Nullable String sourceBranch,
        @Nullable GitLabDuoAgentPlatformFlowsCreateWorkflowEnvironment environment,
        @Nullable Long aiCatalogItemVersionId,
        @Nullable List<GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContext> additionalContext,
        @Nullable Long issueId,
        @Nullable Long mergeRequestId,
        @Nullable GitLabDuoAgentPlatformFlowsCreateWorkflowSource source) {
    public GitLabDuoAgentPlatformFlowsCreateWorkflowPayload {
        agentPrivileges = ListUtils.copy(agentPrivileges);
        preApprovedAgentPrivileges = ListUtils.copy(preApprovedAgentPrivileges);
        additionalContext = ListUtils.copy(additionalContext);
    }
}
