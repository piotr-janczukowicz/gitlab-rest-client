package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupUpdateAiSettingsAttributes(
        @Nullable Boolean duoAgentPlatformEnabled,
        @Nullable Boolean duoProjectMemoryEnabled,
        @Nullable Boolean duoWorkflowMcpEnabled,
        @Nullable Boolean aiUsageDataCollectionEnabled,
        @Nullable Boolean aiCatalogRestrictedToGroupHierarchy,
        @Nullable Boolean webSearchEnabled,
        @Nullable Boolean duoWorkflowFileAttachmentsEnabled,
        @Nullable Boolean externalAgentAuditEventContentEnabled,
        @Nullable Boolean foundationalAgentsDefaultEnabled,
        @Nullable GitLabGroupUpdateAiSettingsAttributesPromptInjectionProtectionLevel promptInjectionProtectionLevel,
        @Nullable Boolean includeRecommendedAllowed,
        @Nullable Boolean allowAllUnixSockets,
        @Nullable Boolean allowProjectExtension,
        @Nullable Boolean requireSandbox,
        @Nullable Boolean autoModelRoutingEnabled,
        @Nullable Boolean autoModeClassifierEnabled,
        @Nullable GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecute minimumAccessLevelExecute,
        @Nullable GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecuteAsync minimumAccessLevelExecuteAsync,
        @Nullable GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelManage minimumAccessLevelManage,

        @Nullable GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelEnableOnProjects minimumAccessLevelEnableOnProjects) {}
