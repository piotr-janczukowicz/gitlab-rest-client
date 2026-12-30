package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiSettingsBuilder {

    private Boolean duoAgentPlatformEnabled;
    private Boolean duoWorkflowMcpEnabled;
    private Boolean foundationalAgentsDefaultEnabled;
    private Boolean aiCatalogRestrictedToGroupHierarchy;
    private Boolean aiUsageDataCollectionEnabled;
    private GitLabAiSettingsPromptInjectionProtectionLevel promptInjectionProtectionLevel;
    private Boolean webSearchEnabled;
    private Boolean duoProjectMemoryEnabled;
    private Boolean duoWorkflowFileAttachmentsEnabled;
    private Boolean externalAgentAuditEventContentEnabled;
    private Boolean includeRecommendedAllowed;
    private Boolean allowAllUnixSockets;
    private Boolean allowProjectExtension;
    private Boolean requireSandbox;
    private GitLabAiSettingsMinimumAccessLevelExecute minimumAccessLevelExecute;
    private GitLabAiSettingsMinimumAccessLevelExecuteAsync minimumAccessLevelExecuteAsync;
    private GitLabAiSettingsMinimumAccessLevelManage minimumAccessLevelManage;
    private GitLabAiSettingsMinimumAccessLevelEnableOnProjects minimumAccessLevelEnableOnProjects;

    private GitLabAiSettingsBuilder() {}

    public static GitLabAiSettingsBuilder builder() {
        return new GitLabAiSettingsBuilder();
    }

    public static GitLabAiSettingsBuilder builder(final GitLabAiSettings from) {
        return new GitLabAiSettingsBuilder()
                .duoAgentPlatformEnabled(from.duoAgentPlatformEnabled())
                .duoWorkflowMcpEnabled(from.duoWorkflowMcpEnabled())
                .foundationalAgentsDefaultEnabled(from.foundationalAgentsDefaultEnabled())
                .aiCatalogRestrictedToGroupHierarchy(from.aiCatalogRestrictedToGroupHierarchy())
                .aiUsageDataCollectionEnabled(from.aiUsageDataCollectionEnabled())
                .promptInjectionProtectionLevel(from.promptInjectionProtectionLevel())
                .webSearchEnabled(from.webSearchEnabled())
                .duoProjectMemoryEnabled(from.duoProjectMemoryEnabled())
                .duoWorkflowFileAttachmentsEnabled(from.duoWorkflowFileAttachmentsEnabled())
                .externalAgentAuditEventContentEnabled(from.externalAgentAuditEventContentEnabled())
                .includeRecommendedAllowed(from.includeRecommendedAllowed())
                .allowAllUnixSockets(from.allowAllUnixSockets())
                .allowProjectExtension(from.allowProjectExtension())
                .requireSandbox(from.requireSandbox())
                .minimumAccessLevelExecute(from.minimumAccessLevelExecute())
                .minimumAccessLevelExecuteAsync(from.minimumAccessLevelExecuteAsync())
                .minimumAccessLevelManage(from.minimumAccessLevelManage())
                .minimumAccessLevelEnableOnProjects(from.minimumAccessLevelEnableOnProjects());
    }

    public GitLabAiSettingsBuilder duoAgentPlatformEnabled(final Boolean duoAgentPlatformEnabled) {
        this.duoAgentPlatformEnabled = duoAgentPlatformEnabled;
        return this;
    }

    public GitLabAiSettingsBuilder duoWorkflowMcpEnabled(final Boolean duoWorkflowMcpEnabled) {
        this.duoWorkflowMcpEnabled = duoWorkflowMcpEnabled;
        return this;
    }

    public GitLabAiSettingsBuilder foundationalAgentsDefaultEnabled(final Boolean foundationalAgentsDefaultEnabled) {
        this.foundationalAgentsDefaultEnabled = foundationalAgentsDefaultEnabled;
        return this;
    }

    public GitLabAiSettingsBuilder aiCatalogRestrictedToGroupHierarchy(final Boolean aiCatalogRestrictedToGroupHierarchy) {
        this.aiCatalogRestrictedToGroupHierarchy = aiCatalogRestrictedToGroupHierarchy;
        return this;
    }

    public GitLabAiSettingsBuilder aiUsageDataCollectionEnabled(final Boolean aiUsageDataCollectionEnabled) {
        this.aiUsageDataCollectionEnabled = aiUsageDataCollectionEnabled;
        return this;
    }

    public GitLabAiSettingsBuilder promptInjectionProtectionLevel(final GitLabAiSettingsPromptInjectionProtectionLevel promptInjectionProtectionLevel) {
        this.promptInjectionProtectionLevel = promptInjectionProtectionLevel;
        return this;
    }

    public GitLabAiSettingsBuilder webSearchEnabled(final Boolean webSearchEnabled) {
        this.webSearchEnabled = webSearchEnabled;
        return this;
    }

    public GitLabAiSettingsBuilder duoProjectMemoryEnabled(final Boolean duoProjectMemoryEnabled) {
        this.duoProjectMemoryEnabled = duoProjectMemoryEnabled;
        return this;
    }

    public GitLabAiSettingsBuilder duoWorkflowFileAttachmentsEnabled(final Boolean duoWorkflowFileAttachmentsEnabled) {
        this.duoWorkflowFileAttachmentsEnabled = duoWorkflowFileAttachmentsEnabled;
        return this;
    }

    public GitLabAiSettingsBuilder externalAgentAuditEventContentEnabled(final Boolean externalAgentAuditEventContentEnabled) {
        this.externalAgentAuditEventContentEnabled = externalAgentAuditEventContentEnabled;
        return this;
    }

    public GitLabAiSettingsBuilder includeRecommendedAllowed(final Boolean includeRecommendedAllowed) {
        this.includeRecommendedAllowed = includeRecommendedAllowed;
        return this;
    }

    public GitLabAiSettingsBuilder allowAllUnixSockets(final Boolean allowAllUnixSockets) {
        this.allowAllUnixSockets = allowAllUnixSockets;
        return this;
    }

    public GitLabAiSettingsBuilder allowProjectExtension(final Boolean allowProjectExtension) {
        this.allowProjectExtension = allowProjectExtension;
        return this;
    }

    public GitLabAiSettingsBuilder requireSandbox(final Boolean requireSandbox) {
        this.requireSandbox = requireSandbox;
        return this;
    }

    public GitLabAiSettingsBuilder minimumAccessLevelExecute(final GitLabAiSettingsMinimumAccessLevelExecute minimumAccessLevelExecute) {
        this.minimumAccessLevelExecute = minimumAccessLevelExecute;
        return this;
    }

    public GitLabAiSettingsBuilder minimumAccessLevelExecuteAsync(final GitLabAiSettingsMinimumAccessLevelExecuteAsync minimumAccessLevelExecuteAsync) {
        this.minimumAccessLevelExecuteAsync = minimumAccessLevelExecuteAsync;
        return this;
    }

    public GitLabAiSettingsBuilder minimumAccessLevelManage(final GitLabAiSettingsMinimumAccessLevelManage minimumAccessLevelManage) {
        this.minimumAccessLevelManage = minimumAccessLevelManage;
        return this;
    }

    public GitLabAiSettingsBuilder minimumAccessLevelEnableOnProjects(final GitLabAiSettingsMinimumAccessLevelEnableOnProjects minimumAccessLevelEnableOnProjects) {
        this.minimumAccessLevelEnableOnProjects = minimumAccessLevelEnableOnProjects;
        return this;
    }

    public GitLabAiSettings build() {
        return new GitLabAiSettings(duoAgentPlatformEnabled, duoWorkflowMcpEnabled, foundationalAgentsDefaultEnabled, aiCatalogRestrictedToGroupHierarchy, aiUsageDataCollectionEnabled, promptInjectionProtectionLevel, webSearchEnabled, duoProjectMemoryEnabled, duoWorkflowFileAttachmentsEnabled, externalAgentAuditEventContentEnabled, includeRecommendedAllowed, allowAllUnixSockets, allowProjectExtension, requireSandbox, minimumAccessLevelExecute, minimumAccessLevelExecuteAsync, minimumAccessLevelManage, minimumAccessLevelEnableOnProjects);
    }
}
