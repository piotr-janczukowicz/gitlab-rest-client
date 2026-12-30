package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAiSettings(
        @Nullable Boolean duoAgentPlatformEnabled,
        @Nullable Boolean duoWorkflowMcpEnabled,
        @Nullable Boolean foundationalAgentsDefaultEnabled,
        @Nullable Boolean aiCatalogRestrictedToGroupHierarchy,
        @Nullable Boolean aiUsageDataCollectionEnabled,
        @Nullable GitLabAiSettingsPromptInjectionProtectionLevel promptInjectionProtectionLevel,
        @Nullable Boolean webSearchEnabled,
        @Nullable Boolean duoProjectMemoryEnabled,
        @Nullable Boolean duoWorkflowFileAttachmentsEnabled,
        @Nullable Boolean externalAgentAuditEventContentEnabled,
        @Nullable Boolean includeRecommendedAllowed,
        @Nullable Boolean allowAllUnixSockets,
        @Nullable Boolean allowProjectExtension,
        @Nullable Boolean requireSandbox,
        @Nullable GitLabAiSettingsMinimumAccessLevelExecute minimumAccessLevelExecute,
        @Nullable GitLabAiSettingsMinimumAccessLevelExecuteAsync minimumAccessLevelExecuteAsync,
        @Nullable GitLabAiSettingsMinimumAccessLevelManage minimumAccessLevelManage,
        @Nullable GitLabAiSettingsMinimumAccessLevelEnableOnProjects minimumAccessLevelEnableOnProjects) {}
