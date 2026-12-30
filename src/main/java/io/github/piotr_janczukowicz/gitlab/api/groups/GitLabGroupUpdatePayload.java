package io.github.piotr_janczukowicz.gitlab.api.groups;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupUpdatePayload(
        @Nullable String name,
        @Nullable String path,
        @Nullable GitLabGroupUpdateSharedRunnersSetting sharedRunnersSetting,
        @Nullable String description,
        @Nullable GitLabGroupUpdateVisibility visibility,
        @Nullable Boolean shareWithGroupLock,
        @Nullable Boolean requireTwoFactorAuthentication,
        @Nullable Integer twoFactorGracePeriod,
        @Nullable GitLabGroupUpdateProjectCreationLevel projectCreationLevel,
        @Nullable Boolean autoDevopsEnabled,
        @Nullable GitLabGroupUpdateSubgroupCreationLevel subgroupCreationLevel,
        @Deprecated @Nullable Boolean emailsDisabled,
        @Nullable Boolean emailsEnabled,
        @Nullable Boolean showDiffPreviewInEmail,
        @Nullable Boolean mentionsDisabled,
        @Nullable Boolean lfsEnabled,
        @Nullable Boolean requestAccessEnabled,
        @Nullable String defaultBranch,
        @Deprecated @Nullable GitLabGroupUpdateDefaultBranchProtection defaultBranchProtection,
        @Nullable GitLabGroupUpdateDefaultBranchProtectionDefaults defaultBranchProtectionDefaults,
        @Nullable GitLabGroupUpdateEnabledGitAccessProtocol enabledGitAccessProtocol,
        @Nullable Boolean crmEnabled,
        @Nullable Boolean resourceAccessTokenNotifyInherited,
        @Nullable Boolean lockResourceAccessTokenNotifyInherited,
        @Nullable Boolean membershipLock,
        @Nullable String ldapCn,
        @Nullable Integer ldapAccess,
        @Nullable Integer sharedRunnersMinutesLimit,
        @Nullable Integer extraSharedRunnersMinutesLimit,
        @Nullable GitLabGroupUpdateWikiAccessLevel wikiAccessLevel,
        @Nullable GitLabGroupUpdateDuoAvailability duoAvailability,
        @Nullable Boolean duoRemoteFlowsAvailability,
        @Nullable Boolean duoFoundationalFlowsAvailability,
        @Nullable Boolean duoScheduledAutomationsAvailability,
        @Nullable Boolean duoCodeSuggestionsAvailability,
        @Nullable Boolean duoCustomAgentsAvailability,
        @Nullable Boolean duoCustomFlowsAvailability,
        @Nullable Boolean duoExternalAgentsAvailability,
        @Nullable GitLabGroupUpdateToolApprovalForSessionAvailability toolApprovalForSessionAvailability,
        @Nullable GitLabGroupUpdateDuoAutoModeAvailability duoAutoModeAvailability,

        @JsonProperty("amazon_q_auto_review_enabled") @Nullable Boolean amazonQAutoReviewEnabled,

        @Nullable Boolean experimentFeaturesEnabled,
        @Nullable Boolean modelPromptCacheEnabled,
        @Nullable List<GitLabGroupUpdateFoundationalAgentsStatuse> foundationalAgentsStatuses,
        @Nullable GitLabGroupUpdateAiSettingsAttributes aiSettingsAttributes,
        @Nullable Boolean preventSharingGroupsOutsideHierarchy,
        @Nullable String stepUpAuthRequiredOauthProvider,
        @Nullable Boolean lockMathRenderingLimitsEnabled,
        @Nullable Boolean mathRenderingLimitsEnabled,
        @Nullable Boolean requireShaForMerge,
        @Nullable Boolean lockRequireShaForMerge,
        @Nullable Long maxArtifactsSize,
        @Nullable Long fileTemplateProjectId,
        @Nullable Boolean preventForkingOutsideGroup,
        @Nullable Integer uniqueProjectDownloadLimit,
        @Nullable Integer uniqueProjectDownloadLimitIntervalInSeconds,
        @Nullable List<String> uniqueProjectDownloadLimitAllowlist,
        @Nullable List<Long> uniqueProjectDownloadLimitAlertlist,
        @Nullable Boolean autoBanUserOnExcessiveProjectsDownload,
        @Nullable String ipRestrictionRanges,
        @Nullable String allowedEmailDomainsList,
        @Nullable Boolean serviceAccessTokensExpirationEnforced,
        @Nullable Boolean duoCoreFeaturesEnabled,
        @Nullable Boolean duoFeaturesEnabled,
        @Nullable Boolean lockDuoFeaturesEnabled,
        @Nullable Boolean autoDuoCodeReviewEnabled,
        @Nullable Boolean duoCodeReviewDecisionsEnabled,
        @Nullable Boolean duoCodeReviewLevelAllowed,
        @Nullable GitLabGroupUpdateDuoCodeReviewDefaultLevel duoCodeReviewDefaultLevel,
        @Nullable Boolean aiAuditEventsStorageEnabled,
        @Nullable Boolean lockAiAuditEventsStorageEnabled,
        @Nullable Boolean aiGovernanceEnabled,
        @Nullable Boolean lockAiGovernanceEnabled,
        @Nullable Boolean aiGovernanceDapDashboardEnabled,
        @Nullable Boolean lockAiGovernanceDapDashboardEnabled,
        @Nullable Boolean aiGovernanceExternalAgentsDashboardEnabled,
        @Nullable Boolean lockAiGovernanceExternalAgentsDashboardEnabled,
        @Nullable Boolean aiGovernanceMcpAuditingEnabled,
        @Nullable Boolean lockAiGovernanceMcpAuditingEnabled,
        @Nullable Boolean webBasedCommitSigningEnabled,
        @Nullable Boolean onlyAllowMergeIfPipelineSucceeds,
        @Nullable Boolean allowMergeOnSkippedPipeline,
        @Nullable Boolean onlyAllowMergeIfAllDiscussionsAreResolved,
        @Nullable List<String> enabledFoundationalFlows,
        @Nullable Long duoTemplateProjectId,
        @Nullable Boolean allowPersonalSnippets,
        @Nullable List<GitLabGroupUpdateDuoNamespaceAccessRule> duoNamespaceAccessRules,
        @Nullable Boolean builtInProjectTemplatesEnabled,
        @Nullable Boolean lockBuiltInProjectTemplatesEnabled,
        @Nullable Boolean createCodeReviewFlowConsent) {
    public GitLabGroupUpdatePayload {
        foundationalAgentsStatuses = ListUtils.copy(foundationalAgentsStatuses);
        uniqueProjectDownloadLimitAllowlist = ListUtils.copy(
                requireSizeAtMost(uniqueProjectDownloadLimitAllowlist, 100, "uniqueProjectDownloadLimitAllowlist"));
        uniqueProjectDownloadLimitAlertlist = ListUtils.copy(
                requireSizeAtMost(uniqueProjectDownloadLimitAlertlist, 100, "uniqueProjectDownloadLimitAlertlist"));
        enabledFoundationalFlows = ListUtils.copy(enabledFoundationalFlows);
        duoNamespaceAccessRules = ListUtils.copy(duoNamespaceAccessRules);
    }
}
