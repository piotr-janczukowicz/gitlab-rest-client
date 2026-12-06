package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabAiDuoWorkflowsWorkflowBuilder {

    private Long id;
    private String webUrl;
    private Long projectId;
    private Long namespaceId;
    private Long serviceAccountId;
    private List<Long> agentPrivileges;
    private List<String> agentPrivilegesNames;
    private List<Long> preApprovedAgentPrivileges;
    private List<String> preApprovedAgentPrivilegesNames;
    private String workflowDefinition;
    private String status;
    private String summary;
    private String title;
    private Boolean allowAgentToRequestUser;
    private String image;
    private String environment;
    private Long aiCatalogItemVersionId;
    private Map<String, Object> workload;
    private Boolean mcpEnabled;
    private Boolean incrementalCheckpointsEnabled;
    private String gitlabUrl;

    private GitLabAiDuoWorkflowsWorkflowBuilder() {}

    public static GitLabAiDuoWorkflowsWorkflowBuilder builder() {
        return new GitLabAiDuoWorkflowsWorkflowBuilder();
    }

    public static GitLabAiDuoWorkflowsWorkflowBuilder builder(final GitLabAiDuoWorkflowsWorkflow from) {
        return new GitLabAiDuoWorkflowsWorkflowBuilder()
                .id(from.id())
                .webUrl(from.webUrl())
                .projectId(from.projectId())
                .namespaceId(from.namespaceId())
                .serviceAccountId(from.serviceAccountId())
                .agentPrivileges(from.agentPrivileges())
                .agentPrivilegesNames(from.agentPrivilegesNames())
                .preApprovedAgentPrivileges(from.preApprovedAgentPrivileges())
                .preApprovedAgentPrivilegesNames(from.preApprovedAgentPrivilegesNames())
                .workflowDefinition(from.workflowDefinition())
                .status(from.status())
                .summary(from.summary())
                .title(from.title())
                .allowAgentToRequestUser(from.allowAgentToRequestUser())
                .image(from.image())
                .environment(from.environment())
                .aiCatalogItemVersionId(from.aiCatalogItemVersionId())
                .workload(from.workload())
                .mcpEnabled(from.mcpEnabled())
                .incrementalCheckpointsEnabled(from.incrementalCheckpointsEnabled())
                .gitlabUrl(from.gitlabUrl());
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder namespaceId(final Long namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder serviceAccountId(final Long serviceAccountId) {
        this.serviceAccountId = serviceAccountId;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder agentPrivileges(final List<Long> agentPrivileges) {
        this.agentPrivileges = agentPrivileges;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder agentPrivilegesNames(final List<String> agentPrivilegesNames) {
        this.agentPrivilegesNames = agentPrivilegesNames;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder preApprovedAgentPrivileges(final List<Long> preApprovedAgentPrivileges) {
        this.preApprovedAgentPrivileges = preApprovedAgentPrivileges;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder preApprovedAgentPrivilegesNames(final List<String> preApprovedAgentPrivilegesNames) {
        this.preApprovedAgentPrivilegesNames = preApprovedAgentPrivilegesNames;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder workflowDefinition(final String workflowDefinition) {
        this.workflowDefinition = workflowDefinition;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder allowAgentToRequestUser(final Boolean allowAgentToRequestUser) {
        this.allowAgentToRequestUser = allowAgentToRequestUser;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder image(final String image) {
        this.image = image;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder aiCatalogItemVersionId(final Long aiCatalogItemVersionId) {
        this.aiCatalogItemVersionId = aiCatalogItemVersionId;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder workload(final Map<String, Object> workload) {
        this.workload = workload;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder mcpEnabled(final Boolean mcpEnabled) {
        this.mcpEnabled = mcpEnabled;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder incrementalCheckpointsEnabled(final Boolean incrementalCheckpointsEnabled) {
        this.incrementalCheckpointsEnabled = incrementalCheckpointsEnabled;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowBuilder gitlabUrl(final String gitlabUrl) {
        this.gitlabUrl = gitlabUrl;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflow build() {
        return new GitLabAiDuoWorkflowsWorkflow(id, webUrl, projectId, namespaceId, serviceAccountId, agentPrivileges, agentPrivilegesNames, preApprovedAgentPrivileges, preApprovedAgentPrivilegesNames, workflowDefinition, status, summary, title, allowAgentToRequestUser, image, environment, aiCatalogItemVersionId, workload, mcpEnabled, incrementalCheckpointsEnabled, gitlabUrl);
    }
}
