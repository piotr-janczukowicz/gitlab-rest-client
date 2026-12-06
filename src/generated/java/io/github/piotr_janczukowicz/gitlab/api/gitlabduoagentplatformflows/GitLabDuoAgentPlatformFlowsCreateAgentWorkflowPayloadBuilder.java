package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder {

    private String projectId;
    private String namespaceId;
    private Long aiCatalogItemConsumerId;
    private Boolean startWorkflow;
    private String goal;
    private String workflowDefinition;
    private Boolean allowAgentToRequestUser;
    private String image;
    private String sourceBranch;
    private GitLabDuoAgentPlatformFlowsCreateAgentWorkflowEnvironment environment;
    private Long aiCatalogItemVersionId;
    private List<GitLabDuoAgentPlatformFlowsCreateAgentWorkflowAdditionalContext> additionalContext;
    private Long issueId;
    private Long mergeRequestId;

    private GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder() {}

    public static GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder builder(final GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayload from) {
        return new GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder()
                .projectId(from.projectId())
                .namespaceId(from.namespaceId())
                .aiCatalogItemConsumerId(from.aiCatalogItemConsumerId())
                .startWorkflow(from.startWorkflow())
                .goal(from.goal())
                .workflowDefinition(from.workflowDefinition())
                .allowAgentToRequestUser(from.allowAgentToRequestUser())
                .image(from.image())
                .sourceBranch(from.sourceBranch())
                .environment(from.environment())
                .aiCatalogItemVersionId(from.aiCatalogItemVersionId())
                .additionalContext(from.additionalContext())
                .issueId(from.issueId())
                .mergeRequestId(from.mergeRequestId());
    }

    public GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder aiCatalogItemConsumerId(final Long aiCatalogItemConsumerId) {
        this.aiCatalogItemConsumerId = aiCatalogItemConsumerId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder startWorkflow(final Boolean startWorkflow) {
        this.startWorkflow = startWorkflow;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder goal(final String goal) {
        this.goal = goal;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder workflowDefinition(final String workflowDefinition) {
        this.workflowDefinition = workflowDefinition;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder allowAgentToRequestUser(final Boolean allowAgentToRequestUser) {
        this.allowAgentToRequestUser = allowAgentToRequestUser;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder image(final String image) {
        this.image = image;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder sourceBranch(final String sourceBranch) {
        this.sourceBranch = sourceBranch;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder environment(final GitLabDuoAgentPlatformFlowsCreateAgentWorkflowEnvironment environment) {
        this.environment = environment;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder aiCatalogItemVersionId(final Long aiCatalogItemVersionId) {
        this.aiCatalogItemVersionId = aiCatalogItemVersionId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder additionalContext(final List<GitLabDuoAgentPlatformFlowsCreateAgentWorkflowAdditionalContext> additionalContext) {
        this.additionalContext = additionalContext;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder issueId(final Long issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder mergeRequestId(final Long mergeRequestId) {
        this.mergeRequestId = mergeRequestId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayload build() {
        return new GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayload(projectId, namespaceId, aiCatalogItemConsumerId, startWorkflow, goal, workflowDefinition, allowAgentToRequestUser, image, sourceBranch, environment, aiCatalogItemVersionId, additionalContext, issueId, mergeRequestId);
    }
}
