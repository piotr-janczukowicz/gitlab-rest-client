package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCustomAttribute;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabLdapGroupLink;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNamespaceRootStorageStatistics;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProject;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabSamlGroupLink;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupDetail(
        @Nullable Long id,
        @Nullable String webUrl,
        @Nullable String name,
        @Nullable String path,
        @Nullable String description,
        @Nullable GitLabVisibility visibility,
        @Nullable Boolean shareWithGroupLock,
        @Nullable Boolean requireTwoFactorAuthentication,
        @Nullable Integer twoFactorGracePeriod,
        @Nullable String projectCreationLevel,
        @Nullable Boolean autoDevopsEnabled,
        @Nullable String subgroupCreationLevel,
        @Nullable Boolean emailsDisabled,
        @Nullable Boolean emailsEnabled,
        @Nullable Boolean showDiffPreviewInEmail,
        @Nullable Boolean mentionsDisabled,
        @Nullable Boolean lfsEnabled,
        @Nullable Boolean archived,
        @Nullable Boolean mathRenderingLimitsEnabled,
        @Nullable Boolean lockMathRenderingLimitsEnabled,
        @Nullable Boolean crmEnabled,
        @Nullable Boolean resourceAccessTokenNotifyInherited,
        @Nullable Boolean lockResourceAccessTokenNotifyInherited,
        @Nullable String defaultBranch,
        @Nullable Integer defaultBranchProtection,
        @Nullable GitLabGroupDetailDefaultBranchProtectionDefaults defaultBranchProtectionDefaults,
        @Nullable String avatarUrl,
        @Nullable Boolean requestAccessEnabled,
        @Nullable String fullName,
        @Nullable String fullPath,
        @Nullable Instant createdAt,
        @Nullable Long parentId,
        @Nullable Long organizationId,
        @Nullable String sharedRunnersSetting,
        @Nullable Long maxArtifactsSize,
        @Nullable List<GitLabCustomAttribute> customAttributes,
        @Nullable GitLabGroupDetailStatistics statistics,
        @Nullable LocalDate markedForDeletionOn,
        @Nullable GitLabNamespaceRootStorageStatistics rootStorageStatistics,
        @Nullable String ldapCn,
        @Nullable Integer ldapAccess,
        @Nullable List<GitLabLdapGroupLink> ldapGroupLinks,
        @Nullable List<GitLabSamlGroupLink> samlGroupLinks,
        @Nullable Long fileTemplateProjectId,
        @Nullable String wikiAccessLevel,
        @Nullable String repositoryStorage,
        @Nullable Boolean duoCoreFeaturesEnabled,
        @Nullable Boolean duoFeaturesEnabled,
        @Nullable Boolean lockDuoFeaturesEnabled,
        @Nullable Boolean duoCodeSuggestionsEnabled,
        @Nullable Boolean lockDuoCodeSuggestionsEnabled,
        @Nullable Boolean autoDuoCodeReviewEnabled,
        @Nullable Boolean duoCodeReviewLevelAllowed,
        @Nullable String duoCodeReviewDefaultLevel,
        @Nullable Boolean duoCodeReviewDecisionsEnabled,
        @Nullable Boolean webBasedCommitSigningEnabled,
        @Nullable Boolean allowPersonalSnippets,

        @Nullable List<Map<String, Object>> duoNamespaceAccessRules,
        @Nullable Boolean builtInProjectTemplatesEnabled,
        @Nullable Boolean lockBuiltInProjectTemplatesEnabled,
        @Nullable Boolean requireShaForMerge,
        @Nullable Boolean lockRequireShaForMerge,
        @Nullable Boolean requireTwoFactorAuthenticationFromAncestor,
        @Nullable Boolean markedForDeletion,

        @Nullable List<Map<String, Object>> sharedWithGroups,
        @Nullable String runnersToken,
        @Nullable String enabledGitAccessProtocol,
        @Nullable Boolean preventSharingGroupsOutsideHierarchy,
        @Nullable String stepUpAuthRequiredOauthProvider,
        @Nullable List<GitLabProject> projects,
        @Nullable List<GitLabProject> sharedProjects,
        @Nullable Integer sharedRunnersMinutesLimit,
        @Nullable Integer extraSharedRunnersMinutesLimit,
        @Nullable Boolean preventForkingOutsideGroup,
        @Nullable Boolean serviceAccessTokensExpirationEnforced,
        @Nullable Boolean experimentFeaturesEnabled,
        @Nullable GitLabAiSettings aiSettings,
        @Nullable Boolean duoRemoteFlowsEnabled,
        @Nullable Boolean lockDuoRemoteFlowsEnabled,
        @Nullable Boolean aiGovernanceEnabled,
        @Nullable Boolean lockAiGovernanceEnabled,
        @Nullable Boolean aiGovernanceDapDashboardEnabled,
        @Nullable Boolean lockAiGovernanceDapDashboardEnabled,
        @Nullable Boolean aiGovernanceExternalAgentsDashboardEnabled,
        @Nullable Boolean lockAiGovernanceExternalAgentsDashboardEnabled,
        @Nullable Boolean aiGovernanceMcpAuditingEnabled,
        @Nullable Boolean lockAiGovernanceMcpAuditingEnabled,
        @Nullable Boolean membershipLock,
        @Nullable String ipRestrictionRanges,
        @Nullable String allowedEmailDomainsList,
        @Nullable Boolean onlyAllowMergeIfPipelineSucceeds,
        @Nullable Boolean allowMergeOnSkippedPipeline,
        @Nullable Boolean onlyAllowMergeIfAllDiscussionsAreResolved,
        @Nullable Integer uniqueProjectDownloadLimit,
        @Nullable Integer uniqueProjectDownloadLimitIntervalInSeconds,
        @Nullable List<String> uniqueProjectDownloadLimitAllowlist,
        @Nullable List<Integer> uniqueProjectDownloadLimitAlertlist,
        @Nullable Boolean autoBanUserOnExcessiveProjectsDownload) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code runnersToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabGroupDetail[id=" + id + ", webUrl=" + webUrl + ", name=" + name + ", path=" + path
                + ", description=" + description + ", visibility=" + visibility + ", shareWithGroupLock="
                + shareWithGroupLock + ", requireTwoFactorAuthentication=" + requireTwoFactorAuthentication
                + ", twoFactorGracePeriod=" + twoFactorGracePeriod + ", projectCreationLevel=" + projectCreationLevel
                + ", autoDevopsEnabled=" + autoDevopsEnabled + ", subgroupCreationLevel=" + subgroupCreationLevel
                + ", emailsDisabled=" + emailsDisabled + ", emailsEnabled=" + emailsEnabled
                + ", showDiffPreviewInEmail=" + showDiffPreviewInEmail + ", mentionsDisabled=" + mentionsDisabled
                + ", lfsEnabled=" + lfsEnabled + ", archived=" + archived + ", mathRenderingLimitsEnabled="
                + mathRenderingLimitsEnabled + ", lockMathRenderingLimitsEnabled=" + lockMathRenderingLimitsEnabled
                + ", crmEnabled=" + crmEnabled + ", resourceAccessTokenNotifyInherited="
                + resourceAccessTokenNotifyInherited + ", lockResourceAccessTokenNotifyInherited="
                + lockResourceAccessTokenNotifyInherited + ", defaultBranch=" + defaultBranch
                + ", defaultBranchProtection=" + defaultBranchProtection + ", defaultBranchProtectionDefaults="
                + defaultBranchProtectionDefaults + ", avatarUrl=" + avatarUrl + ", requestAccessEnabled="
                + requestAccessEnabled + ", fullName=" + fullName + ", fullPath=" + fullPath + ", createdAt="
                + createdAt + ", parentId=" + parentId + ", organizationId=" + organizationId
                + ", sharedRunnersSetting=" + sharedRunnersSetting + ", maxArtifactsSize=" + maxArtifactsSize
                + ", customAttributes=" + customAttributes + ", statistics=" + statistics + ", markedForDeletionOn="
                + markedForDeletionOn + ", rootStorageStatistics=" + rootStorageStatistics + ", ldapCn=" + ldapCn
                + ", ldapAccess=" + ldapAccess + ", ldapGroupLinks=" + ldapGroupLinks + ", samlGroupLinks="
                + samlGroupLinks + ", fileTemplateProjectId=" + fileTemplateProjectId + ", wikiAccessLevel="
                + wikiAccessLevel + ", repositoryStorage=" + repositoryStorage + ", duoCoreFeaturesEnabled="
                + duoCoreFeaturesEnabled + ", duoFeaturesEnabled=" + duoFeaturesEnabled + ", lockDuoFeaturesEnabled="
                + lockDuoFeaturesEnabled + ", duoCodeSuggestionsEnabled=" + duoCodeSuggestionsEnabled
                + ", lockDuoCodeSuggestionsEnabled=" + lockDuoCodeSuggestionsEnabled + ", autoDuoCodeReviewEnabled="
                + autoDuoCodeReviewEnabled + ", duoCodeReviewLevelAllowed=" + duoCodeReviewLevelAllowed
                + ", duoCodeReviewDefaultLevel=" + duoCodeReviewDefaultLevel + ", duoCodeReviewDecisionsEnabled="
                + duoCodeReviewDecisionsEnabled + ", webBasedCommitSigningEnabled=" + webBasedCommitSigningEnabled
                + ", allowPersonalSnippets=" + allowPersonalSnippets + ", duoNamespaceAccessRules="
                + duoNamespaceAccessRules + ", builtInProjectTemplatesEnabled=" + builtInProjectTemplatesEnabled
                + ", lockBuiltInProjectTemplatesEnabled=" + lockBuiltInProjectTemplatesEnabled + ", requireShaForMerge="
                + requireShaForMerge + ", lockRequireShaForMerge=" + lockRequireShaForMerge
                + ", requireTwoFactorAuthenticationFromAncestor=" + requireTwoFactorAuthenticationFromAncestor
                + ", markedForDeletion=" + markedForDeletion + ", sharedWithGroups=" + sharedWithGroups
                + ", runnersToken=<redacted>, enabledGitAccessProtocol=" + enabledGitAccessProtocol
                + ", preventSharingGroupsOutsideHierarchy=" + preventSharingGroupsOutsideHierarchy
                + ", stepUpAuthRequiredOauthProvider=" + stepUpAuthRequiredOauthProvider + ", projects=" + projects
                + ", sharedProjects=" + sharedProjects + ", sharedRunnersMinutesLimit=" + sharedRunnersMinutesLimit
                + ", extraSharedRunnersMinutesLimit=" + extraSharedRunnersMinutesLimit + ", preventForkingOutsideGroup="
                + preventForkingOutsideGroup + ", serviceAccessTokensExpirationEnforced="
                + serviceAccessTokensExpirationEnforced + ", experimentFeaturesEnabled=" + experimentFeaturesEnabled
                + ", aiSettings=" + aiSettings + ", duoRemoteFlowsEnabled=" + duoRemoteFlowsEnabled
                + ", lockDuoRemoteFlowsEnabled=" + lockDuoRemoteFlowsEnabled + ", aiGovernanceEnabled="
                + aiGovernanceEnabled + ", lockAiGovernanceEnabled=" + lockAiGovernanceEnabled
                + ", aiGovernanceDapDashboardEnabled=" + aiGovernanceDapDashboardEnabled
                + ", lockAiGovernanceDapDashboardEnabled=" + lockAiGovernanceDapDashboardEnabled
                + ", aiGovernanceExternalAgentsDashboardEnabled=" + aiGovernanceExternalAgentsDashboardEnabled
                + ", lockAiGovernanceExternalAgentsDashboardEnabled=" + lockAiGovernanceExternalAgentsDashboardEnabled
                + ", aiGovernanceMcpAuditingEnabled=" + aiGovernanceMcpAuditingEnabled
                + ", lockAiGovernanceMcpAuditingEnabled=" + lockAiGovernanceMcpAuditingEnabled + ", membershipLock="
                + membershipLock + ", ipRestrictionRanges=" + ipRestrictionRanges + ", allowedEmailDomainsList="
                + allowedEmailDomainsList + ", onlyAllowMergeIfPipelineSucceeds=" + onlyAllowMergeIfPipelineSucceeds
                + ", allowMergeOnSkippedPipeline=" + allowMergeOnSkippedPipeline
                + ", onlyAllowMergeIfAllDiscussionsAreResolved=" + onlyAllowMergeIfAllDiscussionsAreResolved
                + ", uniqueProjectDownloadLimit=" + uniqueProjectDownloadLimit
                + ", uniqueProjectDownloadLimitIntervalInSeconds=" + uniqueProjectDownloadLimitIntervalInSeconds
                + ", uniqueProjectDownloadLimitAllowlist=" + uniqueProjectDownloadLimitAllowlist
                + ", uniqueProjectDownloadLimitAlertlist=" + uniqueProjectDownloadLimitAlertlist
                + ", autoBanUserOnExcessiveProjectsDownload=" + autoBanUserOnExcessiveProjectsDownload + "]";
    }
}
