package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupCreateAiSettingsAttributes(
        @Nullable Boolean duoAgentPlatformEnabled,
        @Nullable Boolean duoProjectMemoryEnabled,
        @Nullable Boolean duoWorkflowMcpEnabled,
        @Nullable Boolean aiUsageDataCollectionEnabled,
        @Nullable Boolean aiCatalogRestrictedToGroupHierarchy,
        @Nullable Boolean webSearchEnabled,
        @Nullable Boolean duoWorkflowFileAttachmentsEnabled,
        @Nullable Boolean externalAgentAuditEventContentEnabled,
        @Nullable Boolean foundationalAgentsDefaultEnabled,
        @Nullable GitLabGroupCreateAiSettingsAttributesPromptInjectionProtectionLevel promptInjectionProtectionLevel,
        @Nullable Boolean includeRecommendedAllowed,
        @Nullable Boolean allowAllUnixSockets,
        @Nullable Boolean allowProjectExtension,
        @Nullable Boolean requireSandbox,
        @Nullable Boolean autoModelRoutingEnabled,
        @Nullable Boolean autoModeClassifierEnabled,
        @Nullable GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelExecute minimumAccessLevelExecute,
        @Nullable GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelExecuteAsync minimumAccessLevelExecuteAsync,
        @Nullable GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelManage minimumAccessLevelManage,

        @Nullable GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelEnableOnProjects minimumAccessLevelEnableOnProjects) {}
