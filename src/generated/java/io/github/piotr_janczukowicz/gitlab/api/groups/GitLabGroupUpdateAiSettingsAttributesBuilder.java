package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupUpdateAiSettingsAttributesBuilder {

    private Boolean duoAgentPlatformEnabled;
    private Boolean duoProjectMemoryEnabled;
    private Boolean duoWorkflowMcpEnabled;
    private Boolean aiUsageDataCollectionEnabled;
    private Boolean aiCatalogRestrictedToGroupHierarchy;
    private Boolean webSearchEnabled;
    private Boolean duoWorkflowFileAttachmentsEnabled;
    private Boolean externalAgentAuditEventContentEnabled;
    private Boolean foundationalAgentsDefaultEnabled;
    private GitLabGroupUpdateAiSettingsAttributesPromptInjectionProtectionLevel promptInjectionProtectionLevel;
    private Boolean includeRecommendedAllowed;
    private Boolean allowAllUnixSockets;
    private Boolean allowProjectExtension;
    private Boolean requireSandbox;
    private Boolean autoModelRoutingEnabled;
    private Boolean autoModeClassifierEnabled;
    private GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecute minimumAccessLevelExecute;
    private GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecuteAsync minimumAccessLevelExecuteAsync;
    private GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelManage minimumAccessLevelManage;
    private GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelEnableOnProjects minimumAccessLevelEnableOnProjects;

    private GitLabGroupUpdateAiSettingsAttributesBuilder() {}

    public static GitLabGroupUpdateAiSettingsAttributesBuilder builder() {
        return new GitLabGroupUpdateAiSettingsAttributesBuilder();
    }

    public static GitLabGroupUpdateAiSettingsAttributesBuilder builder(final GitLabGroupUpdateAiSettingsAttributes from) {
        return new GitLabGroupUpdateAiSettingsAttributesBuilder()
                .duoAgentPlatformEnabled(from.duoAgentPlatformEnabled())
                .duoProjectMemoryEnabled(from.duoProjectMemoryEnabled())
                .duoWorkflowMcpEnabled(from.duoWorkflowMcpEnabled())
                .aiUsageDataCollectionEnabled(from.aiUsageDataCollectionEnabled())
                .aiCatalogRestrictedToGroupHierarchy(from.aiCatalogRestrictedToGroupHierarchy())
                .webSearchEnabled(from.webSearchEnabled())
                .duoWorkflowFileAttachmentsEnabled(from.duoWorkflowFileAttachmentsEnabled())
                .externalAgentAuditEventContentEnabled(from.externalAgentAuditEventContentEnabled())
                .foundationalAgentsDefaultEnabled(from.foundationalAgentsDefaultEnabled())
                .promptInjectionProtectionLevel(from.promptInjectionProtectionLevel())
                .includeRecommendedAllowed(from.includeRecommendedAllowed())
                .allowAllUnixSockets(from.allowAllUnixSockets())
                .allowProjectExtension(from.allowProjectExtension())
                .requireSandbox(from.requireSandbox())
                .autoModelRoutingEnabled(from.autoModelRoutingEnabled())
                .autoModeClassifierEnabled(from.autoModeClassifierEnabled())
                .minimumAccessLevelExecute(from.minimumAccessLevelExecute())
                .minimumAccessLevelExecuteAsync(from.minimumAccessLevelExecuteAsync())
                .minimumAccessLevelManage(from.minimumAccessLevelManage())
                .minimumAccessLevelEnableOnProjects(from.minimumAccessLevelEnableOnProjects());
    }

    public GitLabGroupUpdateAiSettingsAttributesBuilder duoAgentPlatformEnabled(final Boolean duoAgentPlatformEnabled) {
        this.duoAgentPlatformEnabled = duoAgentPlatformEnabled;
        return this;
    }

    public GitLabGroupUpdateAiSettingsAttributesBuilder duoProjectMemoryEnabled(final Boolean duoProjectMemoryEnabled) {
        this.duoProjectMemoryEnabled = duoProjectMemoryEnabled;
        return this;
    }

    public GitLabGroupUpdateAiSettingsAttributesBuilder duoWorkflowMcpEnabled(final Boolean duoWorkflowMcpEnabled) {
        this.duoWorkflowMcpEnabled = duoWorkflowMcpEnabled;
        return this;
    }

    public GitLabGroupUpdateAiSettingsAttributesBuilder aiUsageDataCollectionEnabled(final Boolean aiUsageDataCollectionEnabled) {
        this.aiUsageDataCollectionEnabled = aiUsageDataCollectionEnabled;
        return this;
    }

    public GitLabGroupUpdateAiSettingsAttributesBuilder aiCatalogRestrictedToGroupHierarchy(final Boolean aiCatalogRestrictedToGroupHierarchy) {
        this.aiCatalogRestrictedToGroupHierarchy = aiCatalogRestrictedToGroupHierarchy;
        return this;
    }

    public GitLabGroupUpdateAiSettingsAttributesBuilder webSearchEnabled(final Boolean webSearchEnabled) {
        this.webSearchEnabled = webSearchEnabled;
        return this;
    }

    public GitLabGroupUpdateAiSettingsAttributesBuilder duoWorkflowFileAttachmentsEnabled(final Boolean duoWorkflowFileAttachmentsEnabled) {
        this.duoWorkflowFileAttachmentsEnabled = duoWorkflowFileAttachmentsEnabled;
        return this;
    }

    public GitLabGroupUpdateAiSettingsAttributesBuilder externalAgentAuditEventContentEnabled(final Boolean externalAgentAuditEventContentEnabled) {
        this.externalAgentAuditEventContentEnabled = externalAgentAuditEventContentEnabled;
        return this;
    }

    public GitLabGroupUpdateAiSettingsAttributesBuilder foundationalAgentsDefaultEnabled(final Boolean foundationalAgentsDefaultEnabled) {
        this.foundationalAgentsDefaultEnabled = foundationalAgentsDefaultEnabled;
        return this;
    }

    public GitLabGroupUpdateAiSettingsAttributesBuilder promptInjectionProtectionLevel(final GitLabGroupUpdateAiSettingsAttributesPromptInjectionProtectionLevel promptInjectionProtectionLevel) {
        this.promptInjectionProtectionLevel = promptInjectionProtectionLevel;
        return this;
    }

    public GitLabGroupUpdateAiSettingsAttributesBuilder includeRecommendedAllowed(final Boolean includeRecommendedAllowed) {
        this.includeRecommendedAllowed = includeRecommendedAllowed;
        return this;
    }

    public GitLabGroupUpdateAiSettingsAttributesBuilder allowAllUnixSockets(final Boolean allowAllUnixSockets) {
        this.allowAllUnixSockets = allowAllUnixSockets;
        return this;
    }

    public GitLabGroupUpdateAiSettingsAttributesBuilder allowProjectExtension(final Boolean allowProjectExtension) {
        this.allowProjectExtension = allowProjectExtension;
        return this;
    }

    public GitLabGroupUpdateAiSettingsAttributesBuilder requireSandbox(final Boolean requireSandbox) {
        this.requireSandbox = requireSandbox;
        return this;
    }

    public GitLabGroupUpdateAiSettingsAttributesBuilder autoModelRoutingEnabled(final Boolean autoModelRoutingEnabled) {
        this.autoModelRoutingEnabled = autoModelRoutingEnabled;
        return this;
    }

    public GitLabGroupUpdateAiSettingsAttributesBuilder autoModeClassifierEnabled(final Boolean autoModeClassifierEnabled) {
        this.autoModeClassifierEnabled = autoModeClassifierEnabled;
        return this;
    }

    public GitLabGroupUpdateAiSettingsAttributesBuilder minimumAccessLevelExecute(final GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecute minimumAccessLevelExecute) {
        this.minimumAccessLevelExecute = minimumAccessLevelExecute;
        return this;
    }

    public GitLabGroupUpdateAiSettingsAttributesBuilder minimumAccessLevelExecuteAsync(final GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecuteAsync minimumAccessLevelExecuteAsync) {
        this.minimumAccessLevelExecuteAsync = minimumAccessLevelExecuteAsync;
        return this;
    }

    public GitLabGroupUpdateAiSettingsAttributesBuilder minimumAccessLevelManage(final GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelManage minimumAccessLevelManage) {
        this.minimumAccessLevelManage = minimumAccessLevelManage;
        return this;
    }

    public GitLabGroupUpdateAiSettingsAttributesBuilder minimumAccessLevelEnableOnProjects(final GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelEnableOnProjects minimumAccessLevelEnableOnProjects) {
        this.minimumAccessLevelEnableOnProjects = minimumAccessLevelEnableOnProjects;
        return this;
    }

    public GitLabGroupUpdateAiSettingsAttributes build() {
        return new GitLabGroupUpdateAiSettingsAttributes(duoAgentPlatformEnabled, duoProjectMemoryEnabled, duoWorkflowMcpEnabled, aiUsageDataCollectionEnabled, aiCatalogRestrictedToGroupHierarchy, webSearchEnabled, duoWorkflowFileAttachmentsEnabled, externalAgentAuditEventContentEnabled, foundationalAgentsDefaultEnabled, promptInjectionProtectionLevel, includeRecommendedAllowed, allowAllUnixSockets, allowProjectExtension, requireSandbox, autoModelRoutingEnabled, autoModeClassifierEnabled, minimumAccessLevelExecute, minimumAccessLevelExecuteAsync, minimumAccessLevelManage, minimumAccessLevelEnableOnProjects);
    }
}
