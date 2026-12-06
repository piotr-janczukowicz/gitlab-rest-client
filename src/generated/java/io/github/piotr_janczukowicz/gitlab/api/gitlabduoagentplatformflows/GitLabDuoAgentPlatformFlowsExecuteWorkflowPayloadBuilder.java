package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder {

    private String projectId;
    private String namespaceId;
    private String rootNamespaceId;
    private Long aiCatalogItemVersionId;
    private String clientType;
    private String userSelectedModelIdentifier;
    private String userSelectedEffort;
    private Boolean detached;

    private GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder() {}

    public static GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder builder(final GitLabDuoAgentPlatformFlowsExecuteWorkflowPayload from) {
        return new GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder()
                .projectId(from.projectId())
                .namespaceId(from.namespaceId())
                .rootNamespaceId(from.rootNamespaceId())
                .aiCatalogItemVersionId(from.aiCatalogItemVersionId())
                .clientType(from.clientType())
                .userSelectedModelIdentifier(from.userSelectedModelIdentifier())
                .userSelectedEffort(from.userSelectedEffort())
                .detached(from.detached());
    }

    public GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder rootNamespaceId(final String rootNamespaceId) {
        this.rootNamespaceId = rootNamespaceId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder aiCatalogItemVersionId(final Long aiCatalogItemVersionId) {
        this.aiCatalogItemVersionId = aiCatalogItemVersionId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder clientType(final String clientType) {
        this.clientType = clientType;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder userSelectedModelIdentifier(final String userSelectedModelIdentifier) {
        this.userSelectedModelIdentifier = userSelectedModelIdentifier;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder userSelectedEffort(final String userSelectedEffort) {
        this.userSelectedEffort = userSelectedEffort;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder detached(final Boolean detached) {
        this.detached = detached;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsExecuteWorkflowPayload build() {
        return new GitLabDuoAgentPlatformFlowsExecuteWorkflowPayload(projectId, namespaceId, rootNamespaceId, aiCatalogItemVersionId, clientType, userSelectedModelIdentifier, userSelectedEffort, detached);
    }
}
