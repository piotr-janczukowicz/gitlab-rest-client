package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder {

    private String projectId;
    private String namespaceId;
    private Long aiCatalogItemConsumerId;
    private Boolean startWorkflow;
    private String goal;
    private List<Integer> agentPrivileges;
    private List<Long> preApprovedAgentPrivileges;
    private String workflowDefinition;
    private Boolean allowAgentToRequestUser;
    private String image;
    private String sourceBranch;
    private GitLabDuoAgentPlatformFlowsCreateWorkflowEnvironment environment;
    private Long aiCatalogItemVersionId;
    private List<GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContext> additionalContext;
    private Long issueId;
    private Long mergeRequestId;
    private GitLabDuoAgentPlatformFlowsCreateWorkflowSource source;

    private GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder() {}

    public static GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder builder(final GitLabDuoAgentPlatformFlowsCreateWorkflowPayload from) {
        return new GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder()
                .projectId(from.projectId())
                .namespaceId(from.namespaceId())
                .aiCatalogItemConsumerId(from.aiCatalogItemConsumerId())
                .startWorkflow(from.startWorkflow())
                .goal(from.goal())
                .agentPrivileges(from.agentPrivileges())
                .preApprovedAgentPrivileges(from.preApprovedAgentPrivileges())
                .workflowDefinition(from.workflowDefinition())
                .allowAgentToRequestUser(from.allowAgentToRequestUser())
                .image(from.image())
                .sourceBranch(from.sourceBranch())
                .environment(from.environment())
                .aiCatalogItemVersionId(from.aiCatalogItemVersionId())
                .additionalContext(from.additionalContext())
                .issueId(from.issueId())
                .mergeRequestId(from.mergeRequestId())
                .source(from.source());
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder aiCatalogItemConsumerId(final Long aiCatalogItemConsumerId) {
        this.aiCatalogItemConsumerId = aiCatalogItemConsumerId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder startWorkflow(final Boolean startWorkflow) {
        this.startWorkflow = startWorkflow;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder goal(final String goal) {
        this.goal = goal;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder agentPrivileges(final List<Integer> agentPrivileges) {
        this.agentPrivileges = agentPrivileges;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder preApprovedAgentPrivileges(final List<Long> preApprovedAgentPrivileges) {
        this.preApprovedAgentPrivileges = preApprovedAgentPrivileges;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder workflowDefinition(final String workflowDefinition) {
        this.workflowDefinition = workflowDefinition;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder allowAgentToRequestUser(final Boolean allowAgentToRequestUser) {
        this.allowAgentToRequestUser = allowAgentToRequestUser;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder image(final String image) {
        this.image = image;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder sourceBranch(final String sourceBranch) {
        this.sourceBranch = sourceBranch;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder environment(final GitLabDuoAgentPlatformFlowsCreateWorkflowEnvironment environment) {
        this.environment = environment;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder aiCatalogItemVersionId(final Long aiCatalogItemVersionId) {
        this.aiCatalogItemVersionId = aiCatalogItemVersionId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder additionalContext(final List<GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContext> additionalContext) {
        this.additionalContext = additionalContext;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder issueId(final Long issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder mergeRequestId(final Long mergeRequestId) {
        this.mergeRequestId = mergeRequestId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder source(final GitLabDuoAgentPlatformFlowsCreateWorkflowSource source) {
        this.source = source;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowPayload build() {
        return new GitLabDuoAgentPlatformFlowsCreateWorkflowPayload(projectId, namespaceId, aiCatalogItemConsumerId, startWorkflow, goal, agentPrivileges, preApprovedAgentPrivileges, workflowDefinition, allowAgentToRequestUser, image, sourceBranch, environment, aiCatalogItemVersionId, additionalContext, issueId, mergeRequestId, source);
    }
}
