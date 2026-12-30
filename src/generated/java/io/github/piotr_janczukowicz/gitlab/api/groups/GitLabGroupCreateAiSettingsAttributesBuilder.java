package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupCreateAiSettingsAttributesBuilder {

    private Boolean duoAgentPlatformEnabled;
    private Boolean duoProjectMemoryEnabled;
    private Boolean duoWorkflowMcpEnabled;
    private Boolean aiUsageDataCollectionEnabled;
    private Boolean aiCatalogRestrictedToGroupHierarchy;
    private Boolean webSearchEnabled;
    private Boolean duoWorkflowFileAttachmentsEnabled;
    private Boolean externalAgentAuditEventContentEnabled;
    private Boolean foundationalAgentsDefaultEnabled;
    private GitLabGroupCreateAiSettingsAttributesPromptInjectionProtectionLevel promptInjectionProtectionLevel;
    private Boolean includeRecommendedAllowed;
    private Boolean allowAllUnixSockets;
    private Boolean allowProjectExtension;
    private Boolean requireSandbox;
    private Boolean autoModelRoutingEnabled;
    private Boolean autoModeClassifierEnabled;
    private GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelExecute minimumAccessLevelExecute;
    private GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelExecuteAsync minimumAccessLevelExecuteAsync;
    private GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelManage minimumAccessLevelManage;
    private GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelEnableOnProjects minimumAccessLevelEnableOnProjects;

    private GitLabGroupCreateAiSettingsAttributesBuilder() {}

    public static GitLabGroupCreateAiSettingsAttributesBuilder builder() {
        return new GitLabGroupCreateAiSettingsAttributesBuilder();
    }

    public static GitLabGroupCreateAiSettingsAttributesBuilder builder(final GitLabGroupCreateAiSettingsAttributes from) {
        return new GitLabGroupCreateAiSettingsAttributesBuilder()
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

    public GitLabGroupCreateAiSettingsAttributesBuilder duoAgentPlatformEnabled(final Boolean duoAgentPlatformEnabled) {
        this.duoAgentPlatformEnabled = duoAgentPlatformEnabled;
        return this;
    }

    public GitLabGroupCreateAiSettingsAttributesBuilder duoProjectMemoryEnabled(final Boolean duoProjectMemoryEnabled) {
        this.duoProjectMemoryEnabled = duoProjectMemoryEnabled;
        return this;
    }

    public GitLabGroupCreateAiSettingsAttributesBuilder duoWorkflowMcpEnabled(final Boolean duoWorkflowMcpEnabled) {
        this.duoWorkflowMcpEnabled = duoWorkflowMcpEnabled;
        return this;
    }

    public GitLabGroupCreateAiSettingsAttributesBuilder aiUsageDataCollectionEnabled(final Boolean aiUsageDataCollectionEnabled) {
        this.aiUsageDataCollectionEnabled = aiUsageDataCollectionEnabled;
        return this;
    }

    public GitLabGroupCreateAiSettingsAttributesBuilder aiCatalogRestrictedToGroupHierarchy(final Boolean aiCatalogRestrictedToGroupHierarchy) {
        this.aiCatalogRestrictedToGroupHierarchy = aiCatalogRestrictedToGroupHierarchy;
        return this;
    }

    public GitLabGroupCreateAiSettingsAttributesBuilder webSearchEnabled(final Boolean webSearchEnabled) {
        this.webSearchEnabled = webSearchEnabled;
        return this;
    }

    public GitLabGroupCreateAiSettingsAttributesBuilder duoWorkflowFileAttachmentsEnabled(final Boolean duoWorkflowFileAttachmentsEnabled) {
        this.duoWorkflowFileAttachmentsEnabled = duoWorkflowFileAttachmentsEnabled;
        return this;
    }

    public GitLabGroupCreateAiSettingsAttributesBuilder externalAgentAuditEventContentEnabled(final Boolean externalAgentAuditEventContentEnabled) {
        this.externalAgentAuditEventContentEnabled = externalAgentAuditEventContentEnabled;
        return this;
    }

    public GitLabGroupCreateAiSettingsAttributesBuilder foundationalAgentsDefaultEnabled(final Boolean foundationalAgentsDefaultEnabled) {
        this.foundationalAgentsDefaultEnabled = foundationalAgentsDefaultEnabled;
        return this;
    }

    public GitLabGroupCreateAiSettingsAttributesBuilder promptInjectionProtectionLevel(final GitLabGroupCreateAiSettingsAttributesPromptInjectionProtectionLevel promptInjectionProtectionLevel) {
        this.promptInjectionProtectionLevel = promptInjectionProtectionLevel;
        return this;
    }

    public GitLabGroupCreateAiSettingsAttributesBuilder includeRecommendedAllowed(final Boolean includeRecommendedAllowed) {
        this.includeRecommendedAllowed = includeRecommendedAllowed;
        return this;
    }

    public GitLabGroupCreateAiSettingsAttributesBuilder allowAllUnixSockets(final Boolean allowAllUnixSockets) {
        this.allowAllUnixSockets = allowAllUnixSockets;
        return this;
    }

    public GitLabGroupCreateAiSettingsAttributesBuilder allowProjectExtension(final Boolean allowProjectExtension) {
        this.allowProjectExtension = allowProjectExtension;
        return this;
    }

    public GitLabGroupCreateAiSettingsAttributesBuilder requireSandbox(final Boolean requireSandbox) {
        this.requireSandbox = requireSandbox;
        return this;
    }

    public GitLabGroupCreateAiSettingsAttributesBuilder autoModelRoutingEnabled(final Boolean autoModelRoutingEnabled) {
        this.autoModelRoutingEnabled = autoModelRoutingEnabled;
        return this;
    }

    public GitLabGroupCreateAiSettingsAttributesBuilder autoModeClassifierEnabled(final Boolean autoModeClassifierEnabled) {
        this.autoModeClassifierEnabled = autoModeClassifierEnabled;
        return this;
    }

    public GitLabGroupCreateAiSettingsAttributesBuilder minimumAccessLevelExecute(final GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelExecute minimumAccessLevelExecute) {
        this.minimumAccessLevelExecute = minimumAccessLevelExecute;
        return this;
    }

    public GitLabGroupCreateAiSettingsAttributesBuilder minimumAccessLevelExecuteAsync(final GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelExecuteAsync minimumAccessLevelExecuteAsync) {
        this.minimumAccessLevelExecuteAsync = minimumAccessLevelExecuteAsync;
        return this;
    }

    public GitLabGroupCreateAiSettingsAttributesBuilder minimumAccessLevelManage(final GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelManage minimumAccessLevelManage) {
        this.minimumAccessLevelManage = minimumAccessLevelManage;
        return this;
    }

    public GitLabGroupCreateAiSettingsAttributesBuilder minimumAccessLevelEnableOnProjects(final GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelEnableOnProjects minimumAccessLevelEnableOnProjects) {
        this.minimumAccessLevelEnableOnProjects = minimumAccessLevelEnableOnProjects;
        return this;
    }

    public GitLabGroupCreateAiSettingsAttributes build() {
        return new GitLabGroupCreateAiSettingsAttributes(duoAgentPlatformEnabled, duoProjectMemoryEnabled, duoWorkflowMcpEnabled, aiUsageDataCollectionEnabled, aiCatalogRestrictedToGroupHierarchy, webSearchEnabled, duoWorkflowFileAttachmentsEnabled, externalAgentAuditEventContentEnabled, foundationalAgentsDefaultEnabled, promptInjectionProtectionLevel, includeRecommendedAllowed, allowAllUnixSockets, allowProjectExtension, requireSandbox, autoModelRoutingEnabled, autoModeClassifierEnabled, minimumAccessLevelExecute, minimumAccessLevelExecuteAsync, minimumAccessLevelManage, minimumAccessLevelEnableOnProjects);
    }
}
