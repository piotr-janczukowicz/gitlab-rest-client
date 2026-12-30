package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBasicProjectDetails;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabContainerExpirationPolicy;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCustomAttribute;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabLicenseBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNamespaceBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectStatistics;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWithAccessAndCatalog(
        @Nullable Long id,
        @Nullable String description,
        @Nullable String name,
        @Nullable String nameWithNamespace,
        @Nullable String path,
        @Nullable String pathWithNamespace,
        @Nullable Instant createdAt,
        @Nullable String defaultBranch,
        @Deprecated @Nullable List<String> tagList,
        @Nullable List<String> topics,
        @Nullable String sshUrlToRepo,
        @Nullable String httpUrlToRepo,
        @Nullable String webUrl,
        @Nullable String readmeUrl,
        @Nullable Integer forksCount,
        @Nullable String licenseUrl,
        @Nullable GitLabLicenseBasic license,
        @Nullable String avatarUrl,
        @Nullable Integer starCount,
        @Nullable Instant lastActivityAt,
        @Nullable GitLabVisibility visibility,
        @Nullable GitLabNamespaceBasic namespace,
        @Nullable List<GitLabCustomAttribute> customAttributes,
        @Nullable String repositoryStorage,
        @Nullable GitLabBasicProjectDetails forkedFromProject,
        @Nullable String containerRegistryImagePrefix,
        @JsonProperty("_links") @Nullable GitLabProjectWithAccessAndCatalogLinks links,
        @Deprecated @Nullable LocalDate markedForDeletionAt,
        @Nullable LocalDate markedForDeletionOn,
        @Deprecated @Nullable Boolean packagesEnabled,
        @Nullable Boolean emptyRepo,
        @Nullable Boolean archived,
        @Nullable GitLabUserBasic owner,
        @Nullable Boolean resolveOutdatedDiffDiscussions,
        @Nullable GitLabContainerExpirationPolicy containerExpirationPolicy,
        @Nullable String repositoryObjectFormat,
        @Deprecated @Nullable Boolean issuesEnabled,
        @Deprecated @Nullable Boolean mergeRequestsEnabled,
        @Deprecated @Nullable Boolean wikiEnabled,
        @Deprecated @Nullable Boolean jobsEnabled,
        @Deprecated @Nullable Boolean snippetsEnabled,
        @Deprecated @Nullable Boolean containerRegistryEnabled,
        @Nullable Boolean serviceDeskEnabled,
        @Nullable String serviceDeskAddress,
        @Nullable Boolean canCreateMergeRequestIn,
        @Nullable String issuesAccessLevel,
        @Nullable String repositoryAccessLevel,
        @Nullable String mergeRequestsAccessLevel,
        @Nullable String forkingAccessLevel,
        @Nullable String wikiAccessLevel,
        @Nullable String buildsAccessLevel,
        @Nullable String snippetsAccessLevel,
        @Nullable String pagesAccessLevel,
        @Nullable String analyticsAccessLevel,
        @Nullable String containerRegistryAccessLevel,
        @Nullable String securityAndComplianceAccessLevel,
        @Nullable String releasesAccessLevel,
        @Nullable String environmentsAccessLevel,
        @Nullable String featureFlagsAccessLevel,
        @Nullable String infrastructureAccessLevel,
        @Nullable String monitorAccessLevel,
        @Nullable String modelExperimentsAccessLevel,
        @Nullable String modelRegistryAccessLevel,
        @Nullable String packageRegistryAccessLevel,
        @Deprecated @Nullable Boolean emailsDisabled,
        @Nullable Boolean emailsEnabled,
        @Nullable Boolean showDiffPreviewInEmail,
        @Nullable Boolean sharedRunnersEnabled,
        @Nullable Boolean lfsEnabled,
        @Nullable Long creatorId,
        @Nullable Boolean mrDefaultTargetSelf,
        @Nullable String importUrl,
        @Nullable String importType,
        @Nullable String importStatus,
        @Nullable String importError,
        @Nullable Integer openIssuesCount,
        @Nullable String descriptionHtml,
        @Nullable Instant updatedAt,
        @Nullable Integer ciDefaultGitDepth,
        @Nullable Integer ciDeletePipelinesInSeconds,
        @Nullable Boolean ciForwardDeploymentEnabled,
        @Nullable Boolean ciForwardDeploymentRollbackAllowed,
        @Nullable Boolean ciJobTokenScopeEnabled,
        @Nullable Boolean ciSeparatedCaches,
        @Nullable Boolean ciAllowForkPipelinesToRunInParentProject,
        @Nullable List<String> ciIdTokenSubClaimComponents,
        @Nullable String buildGitStrategy,
        @Nullable Boolean keepLatestArtifact,
        @Deprecated @Nullable Boolean restrictUserDefinedVariables,
        @Nullable String ciPipelineVariablesMinimumOverrideRole,
        @Nullable Integer runnerTokenExpirationInterval,
        @Nullable Boolean groupRunnersEnabled,
        @Nullable String resourceGroupDefaultProcessMode,
        @Nullable String autoCancelPendingPipelines,
        @Nullable Integer buildTimeout,
        @Nullable Boolean autoDevopsEnabled,
        @Nullable String autoDevopsDeployStrategy,
        @Nullable Boolean ciPushRepositoryForJobTokenAllowed,
        @Nullable Boolean protectMergeRequestPipelines,
        @Nullable Boolean ciDisplayPipelineVariables,
        @Nullable Boolean ciSkipBranchPipelinesForMrs,
        @Nullable String runnersToken,
        @Nullable String ciConfigPath,
        @Nullable Boolean publicJobs,

        @Nullable List<Map<String, Object>> sharedWithGroups,
        @Nullable Boolean onlyAllowMergeIfPipelineSucceeds,
        @Nullable Boolean allowMergeOnSkippedPipeline,
        @Nullable Boolean requestAccessEnabled,
        @Nullable Boolean onlyAllowMergeIfAllDiscussionsAreResolved,
        @Nullable Boolean removeSourceBranchAfterMerge,
        @Nullable Boolean printingMergeRequestLinkEnabled,
        @Nullable String mergeMethod,
        @Nullable String squashOption,
        @Nullable Boolean automaticRebaseEnabled,
        @Nullable Boolean enforceAuthChecksOnUploads,
        @Nullable String suggestionCommitMessage,
        @Nullable String mergeCommitTemplate,
        @Nullable String squashCommitTemplate,
        @Nullable String mrDefaultTitleTemplate,
        @Nullable String issueBranchTemplate,
        @Nullable GitLabProjectStatistics statistics,
        @Nullable Boolean warnAboutPotentiallyUnwantedCharacters,
        @Nullable Boolean autocloseReferencedIssues,
        @Nullable Long maxArtifactsSize,
        @Deprecated @Nullable Integer approvalsBeforeMerge,
        @Nullable Boolean mirror,
        @Nullable Long mirrorUserId,
        @Nullable Boolean mirrorTriggerBuilds,
        @Nullable Boolean onlyMirrorProtectedBranches,
        @Nullable Boolean mirrorOverwritesDivergedBranches,
        @Nullable String externalAuthorizationClassificationLabel,
        @Deprecated @Nullable Boolean requirementsEnabled,
        @Nullable String requirementsAccessLevel,
        @Nullable Boolean securityAndComplianceEnabled,
        @Nullable Boolean secretPushProtectionEnabled,
        @Deprecated @Nullable Boolean preReceiveSecretDetectionEnabled,
        @Nullable List<String> complianceFrameworks,
        @Nullable String issuesTemplate,
        @Nullable String mergeRequestsTemplate,
        @Nullable String ciRestrictPipelineCancellationRole,
        @Nullable Boolean mergePipelinesEnabled,
        @Nullable Boolean mergeTrainsEnabled,
        @Nullable Boolean mergeTrainsSkipTrainAllowed,
        @Nullable String mergeTrainEnforcement,
        @Nullable Integer maxPipelinesPerMergeTrain,
        @Nullable Boolean onlyAllowMergeIfAllStatusChecksPassed,
        @Nullable Boolean allowPipelineTriggerApproveDeployment,
        @Nullable Boolean preventMergeWithoutJiraIssue,
        @Nullable Boolean autoDuoCodeReviewEnabled,
        @Nullable Boolean duoCodeReviewDecisionsEnabled,
        @Nullable Boolean duoCodeReviewLevelAllowed,
        @Nullable String duoCodeReviewDefaultLevel,
        @Nullable String reviewerAssignmentStrategy,
        @Nullable Boolean duoRemoteFlowsEnabled,
        @Nullable Boolean duoFoundationalFlowsEnabled,
        @Nullable Boolean duoScheduledAutomationsEnabled,
        @Nullable Boolean duoSastFpDetectionEnabled,
        @Nullable Boolean duoSecretDetectionFpEnabled,
        @Nullable Boolean duoDependencyBumpBreakingChangesEnabled,
        @Nullable Boolean duoSastVrWorkflowEnabled,
        @Nullable Boolean webBasedCommitSigningEnabled,
        @Nullable Boolean sppRepositoryPipelineAccess,
        @Nullable Boolean securityPolicyPipelineMustSucceed,
        @Nullable String mergeRequestTitleRegex,
        @Nullable String mergeRequestTitleRegexDescription,
        @Nullable GitLabProjectWithAccessAndCatalogPermissions permissions,
        @Nullable Boolean cicdCatalogEnabled,
        @Nullable Boolean aiGovernanceEnabled,
        @Nullable Boolean aiGovernanceExternalAgentsEnabled) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code runnersToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectWithAccessAndCatalog[id=" + id + ", description=" + description + ", name=" + name
                + ", nameWithNamespace=" + nameWithNamespace + ", path=" + path + ", pathWithNamespace="
                + pathWithNamespace + ", createdAt=" + createdAt + ", defaultBranch=" + defaultBranch + ", tagList="
                + tagList + ", topics=" + topics + ", sshUrlToRepo=" + sshUrlToRepo + ", httpUrlToRepo=" + httpUrlToRepo
                + ", webUrl=" + webUrl + ", readmeUrl=" + readmeUrl + ", forksCount=" + forksCount + ", licenseUrl="
                + licenseUrl + ", license=" + license + ", avatarUrl=" + avatarUrl + ", starCount=" + starCount
                + ", lastActivityAt=" + lastActivityAt + ", visibility=" + visibility + ", namespace=" + namespace
                + ", customAttributes=" + customAttributes + ", repositoryStorage=" + repositoryStorage
                + ", forkedFromProject=" + forkedFromProject + ", containerRegistryImagePrefix="
                + containerRegistryImagePrefix + ", links=" + links + ", markedForDeletionAt=" + markedForDeletionAt
                + ", markedForDeletionOn=" + markedForDeletionOn + ", packagesEnabled=" + packagesEnabled
                + ", emptyRepo=" + emptyRepo + ", archived=" + archived + ", owner=" + owner
                + ", resolveOutdatedDiffDiscussions=" + resolveOutdatedDiffDiscussions + ", containerExpirationPolicy="
                + containerExpirationPolicy + ", repositoryObjectFormat=" + repositoryObjectFormat + ", issuesEnabled="
                + issuesEnabled + ", mergeRequestsEnabled=" + mergeRequestsEnabled + ", wikiEnabled=" + wikiEnabled
                + ", jobsEnabled=" + jobsEnabled + ", snippetsEnabled=" + snippetsEnabled
                + ", containerRegistryEnabled=" + containerRegistryEnabled + ", serviceDeskEnabled="
                + serviceDeskEnabled + ", serviceDeskAddress=" + serviceDeskAddress + ", canCreateMergeRequestIn="
                + canCreateMergeRequestIn + ", issuesAccessLevel=" + issuesAccessLevel + ", repositoryAccessLevel="
                + repositoryAccessLevel + ", mergeRequestsAccessLevel=" + mergeRequestsAccessLevel
                + ", forkingAccessLevel=" + forkingAccessLevel + ", wikiAccessLevel=" + wikiAccessLevel
                + ", buildsAccessLevel=" + buildsAccessLevel + ", snippetsAccessLevel=" + snippetsAccessLevel
                + ", pagesAccessLevel=" + pagesAccessLevel + ", analyticsAccessLevel=" + analyticsAccessLevel
                + ", containerRegistryAccessLevel=" + containerRegistryAccessLevel
                + ", securityAndComplianceAccessLevel=" + securityAndComplianceAccessLevel + ", releasesAccessLevel="
                + releasesAccessLevel + ", environmentsAccessLevel=" + environmentsAccessLevel
                + ", featureFlagsAccessLevel=" + featureFlagsAccessLevel + ", infrastructureAccessLevel="
                + infrastructureAccessLevel + ", monitorAccessLevel=" + monitorAccessLevel
                + ", modelExperimentsAccessLevel=" + modelExperimentsAccessLevel + ", modelRegistryAccessLevel="
                + modelRegistryAccessLevel + ", packageRegistryAccessLevel=" + packageRegistryAccessLevel
                + ", emailsDisabled=" + emailsDisabled + ", emailsEnabled=" + emailsEnabled
                + ", showDiffPreviewInEmail=" + showDiffPreviewInEmail + ", sharedRunnersEnabled="
                + sharedRunnersEnabled + ", lfsEnabled=" + lfsEnabled + ", creatorId=" + creatorId
                + ", mrDefaultTargetSelf=" + mrDefaultTargetSelf + ", importUrl=" + importUrl + ", importType="
                + importType + ", importStatus=" + importStatus + ", importError=" + importError + ", openIssuesCount="
                + openIssuesCount + ", descriptionHtml=" + descriptionHtml + ", updatedAt=" + updatedAt
                + ", ciDefaultGitDepth=" + ciDefaultGitDepth + ", ciDeletePipelinesInSeconds="
                + ciDeletePipelinesInSeconds + ", ciForwardDeploymentEnabled=" + ciForwardDeploymentEnabled
                + ", ciForwardDeploymentRollbackAllowed=" + ciForwardDeploymentRollbackAllowed
                + ", ciJobTokenScopeEnabled=" + ciJobTokenScopeEnabled + ", ciSeparatedCaches=" + ciSeparatedCaches
                + ", ciAllowForkPipelinesToRunInParentProject=" + ciAllowForkPipelinesToRunInParentProject
                + ", ciIdTokenSubClaimComponents=" + ciIdTokenSubClaimComponents + ", buildGitStrategy="
                + buildGitStrategy + ", keepLatestArtifact=" + keepLatestArtifact + ", restrictUserDefinedVariables="
                + restrictUserDefinedVariables + ", ciPipelineVariablesMinimumOverrideRole="
                + ciPipelineVariablesMinimumOverrideRole + ", runnerTokenExpirationInterval="
                + runnerTokenExpirationInterval + ", groupRunnersEnabled=" + groupRunnersEnabled
                + ", resourceGroupDefaultProcessMode=" + resourceGroupDefaultProcessMode
                + ", autoCancelPendingPipelines=" + autoCancelPendingPipelines + ", buildTimeout=" + buildTimeout
                + ", autoDevopsEnabled=" + autoDevopsEnabled + ", autoDevopsDeployStrategy=" + autoDevopsDeployStrategy
                + ", ciPushRepositoryForJobTokenAllowed=" + ciPushRepositoryForJobTokenAllowed
                + ", protectMergeRequestPipelines=" + protectMergeRequestPipelines + ", ciDisplayPipelineVariables="
                + ciDisplayPipelineVariables + ", ciSkipBranchPipelinesForMrs=" + ciSkipBranchPipelinesForMrs
                + ", runnersToken=<redacted>, ciConfigPath=" + ciConfigPath + ", publicJobs=" + publicJobs
                + ", sharedWithGroups=" + sharedWithGroups + ", onlyAllowMergeIfPipelineSucceeds="
                + onlyAllowMergeIfPipelineSucceeds + ", allowMergeOnSkippedPipeline=" + allowMergeOnSkippedPipeline
                + ", requestAccessEnabled=" + requestAccessEnabled + ", onlyAllowMergeIfAllDiscussionsAreResolved="
                + onlyAllowMergeIfAllDiscussionsAreResolved + ", removeSourceBranchAfterMerge="
                + removeSourceBranchAfterMerge + ", printingMergeRequestLinkEnabled=" + printingMergeRequestLinkEnabled
                + ", mergeMethod=" + mergeMethod + ", squashOption=" + squashOption + ", automaticRebaseEnabled="
                + automaticRebaseEnabled + ", enforceAuthChecksOnUploads=" + enforceAuthChecksOnUploads
                + ", suggestionCommitMessage=" + suggestionCommitMessage + ", mergeCommitTemplate="
                + mergeCommitTemplate + ", squashCommitTemplate=" + squashCommitTemplate + ", mrDefaultTitleTemplate="
                + mrDefaultTitleTemplate + ", issueBranchTemplate=" + issueBranchTemplate + ", statistics=" + statistics
                + ", warnAboutPotentiallyUnwantedCharacters=" + warnAboutPotentiallyUnwantedCharacters
                + ", autocloseReferencedIssues=" + autocloseReferencedIssues + ", maxArtifactsSize=" + maxArtifactsSize
                + ", approvalsBeforeMerge=" + approvalsBeforeMerge + ", mirror=" + mirror + ", mirrorUserId="
                + mirrorUserId + ", mirrorTriggerBuilds=" + mirrorTriggerBuilds + ", onlyMirrorProtectedBranches="
                + onlyMirrorProtectedBranches + ", mirrorOverwritesDivergedBranches=" + mirrorOverwritesDivergedBranches
                + ", externalAuthorizationClassificationLabel=" + externalAuthorizationClassificationLabel
                + ", requirementsEnabled=" + requirementsEnabled + ", requirementsAccessLevel="
                + requirementsAccessLevel + ", securityAndComplianceEnabled=" + securityAndComplianceEnabled
                + ", secretPushProtectionEnabled=" + secretPushProtectionEnabled + ", preReceiveSecretDetectionEnabled="
                + preReceiveSecretDetectionEnabled + ", complianceFrameworks=" + complianceFrameworks
                + ", issuesTemplate=" + issuesTemplate + ", mergeRequestsTemplate=" + mergeRequestsTemplate
                + ", ciRestrictPipelineCancellationRole=" + ciRestrictPipelineCancellationRole
                + ", mergePipelinesEnabled=" + mergePipelinesEnabled + ", mergeTrainsEnabled=" + mergeTrainsEnabled
                + ", mergeTrainsSkipTrainAllowed=" + mergeTrainsSkipTrainAllowed + ", mergeTrainEnforcement="
                + mergeTrainEnforcement + ", maxPipelinesPerMergeTrain=" + maxPipelinesPerMergeTrain
                + ", onlyAllowMergeIfAllStatusChecksPassed=" + onlyAllowMergeIfAllStatusChecksPassed
                + ", allowPipelineTriggerApproveDeployment=" + allowPipelineTriggerApproveDeployment
                + ", preventMergeWithoutJiraIssue=" + preventMergeWithoutJiraIssue + ", autoDuoCodeReviewEnabled="
                + autoDuoCodeReviewEnabled + ", duoCodeReviewDecisionsEnabled=" + duoCodeReviewDecisionsEnabled
                + ", duoCodeReviewLevelAllowed=" + duoCodeReviewLevelAllowed + ", duoCodeReviewDefaultLevel="
                + duoCodeReviewDefaultLevel + ", reviewerAssignmentStrategy=" + reviewerAssignmentStrategy
                + ", duoRemoteFlowsEnabled=" + duoRemoteFlowsEnabled + ", duoFoundationalFlowsEnabled="
                + duoFoundationalFlowsEnabled + ", duoScheduledAutomationsEnabled=" + duoScheduledAutomationsEnabled
                + ", duoSastFpDetectionEnabled=" + duoSastFpDetectionEnabled + ", duoSecretDetectionFpEnabled="
                + duoSecretDetectionFpEnabled + ", duoDependencyBumpBreakingChangesEnabled="
                + duoDependencyBumpBreakingChangesEnabled + ", duoSastVrWorkflowEnabled=" + duoSastVrWorkflowEnabled
                + ", webBasedCommitSigningEnabled=" + webBasedCommitSigningEnabled + ", sppRepositoryPipelineAccess="
                + sppRepositoryPipelineAccess + ", securityPolicyPipelineMustSucceed="
                + securityPolicyPipelineMustSucceed + ", mergeRequestTitleRegex=" + mergeRequestTitleRegex
                + ", mergeRequestTitleRegexDescription=" + mergeRequestTitleRegexDescription + ", permissions="
                + permissions + ", cicdCatalogEnabled=" + cicdCatalogEnabled + ", aiGovernanceEnabled="
                + aiGovernanceEnabled + ", aiGovernanceExternalAgentsEnabled=" + aiGovernanceExternalAgentsEnabled
                + "]";
    }
}
