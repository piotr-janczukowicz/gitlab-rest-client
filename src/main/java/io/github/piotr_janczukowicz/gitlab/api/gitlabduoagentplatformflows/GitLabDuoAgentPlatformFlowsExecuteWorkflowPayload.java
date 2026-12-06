package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsExecuteWorkflowPayload(
        @Nullable String projectId,
        @Nullable String namespaceId,
        @Nullable String rootNamespaceId,
        @Nullable Long aiCatalogItemVersionId,
        @Nullable String clientType,
        @Nullable String userSelectedModelIdentifier,
        @Nullable String userSelectedEffort,
        @Nullable Boolean detached) {
    public GitLabDuoAgentPlatformFlowsExecuteWorkflowPayload {
        requireMaxLength(projectId, 255, "projectId");
        requireMaxLength(namespaceId, 255, "namespaceId");
        requireMaxLength(rootNamespaceId, 255, "rootNamespaceId");
        requireMaxLength(clientType, 255, "clientType");
        requireMaxLength(userSelectedModelIdentifier, 255, "userSelectedModelIdentifier");
        requireMaxLength(userSelectedEffort, 255, "userSelectedEffort");
    }
}
