package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayload(
        @Nullable String projectId,
        @Nullable String namespaceId,
        @Nullable Long aiCatalogItemConsumerId,
        @Nullable Boolean startWorkflow,
        @Nullable String goal,
        @Nullable String workflowDefinition,
        @Nullable Boolean allowAgentToRequestUser,
        @Nullable String image,
        @Nullable String sourceBranch,
        @Nullable GitLabDuoAgentPlatformFlowsCreateAgentWorkflowEnvironment environment,
        @Nullable Long aiCatalogItemVersionId,
        @Nullable List<GitLabDuoAgentPlatformFlowsCreateAgentWorkflowAdditionalContext> additionalContext,
        @Nullable Long issueId,
        @Nullable Long mergeRequestId) {
    public GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayload {
        additionalContext = ListUtils.copy(additionalContext);
    }
}
