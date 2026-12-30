package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCreateUserPayload(
        String name,
        @Nullable String path,
        @Nullable String defaultBranch,
        @Nullable String description,
        @Nullable GitLabProjectCreateUserBuildGitStrategy buildGitStrategy,
        @Nullable Integer buildTimeout,
        @Nullable GitLabProjectCreateUserAutoCancelPendingPipelines autoCancelPendingPipelines,
        @Nullable String ciConfigPath,
        @Nullable Boolean serviceDeskEnabled,
        @Deprecated @Nullable Boolean issuesEnabled,
        @Deprecated @Nullable Boolean mergeRequestsEnabled,
        @Deprecated @Nullable Boolean wikiEnabled,
        @Deprecated @Nullable Boolean jobsEnabled,
        @Deprecated @Nullable Boolean snippetsEnabled,
        @Nullable GitLabProjectCreateUserIssuesAccessLevel issuesAccessLevel,
        @Nullable GitLabProjectCreateUserRepositoryAccessLevel repositoryAccessLevel,
        @Nullable GitLabProjectCreateUserMergeRequestsAccessLevel mergeRequestsAccessLevel,
        @Nullable GitLabProjectCreateUserForkingAccessLevel forkingAccessLevel,
        @Nullable GitLabProjectCreateUserWikiAccessLevel wikiAccessLevel,
        @Nullable GitLabProjectCreateUserBuildsAccessLevel buildsAccessLevel,
        @Nullable GitLabProjectCreateUserSnippetsAccessLevel snippetsAccessLevel,
        @Nullable GitLabProjectCreateUserPackageRegistryAccessLevel packageRegistryAccessLevel,
        @Nullable GitLabProjectCreateUserPagesAccessLevel pagesAccessLevel,
        @Nullable GitLabProjectCreateUserAnalyticsAccessLevel analyticsAccessLevel,
        @Nullable GitLabProjectCreateUserContainerRegistryAccessLevel containerRegistryAccessLevel,
        @Nullable GitLabProjectCreateUserSecurityAndComplianceAccessLevel securityAndComplianceAccessLevel,
        @Nullable GitLabProjectCreateUserReleasesAccessLevel releasesAccessLevel,
        @Nullable GitLabProjectCreateUserEnvironmentsAccessLevel environmentsAccessLevel,
        @Nullable GitLabProjectCreateUserFeatureFlagsAccessLevel featureFlagsAccessLevel,
        @Nullable GitLabProjectCreateUserInfrastructureAccessLevel infrastructureAccessLevel,
        @Nullable GitLabProjectCreateUserMonitorAccessLevel monitorAccessLevel,
        @Nullable GitLabProjectCreateUserModelExperimentsAccessLevel modelExperimentsAccessLevel,
        @Nullable GitLabProjectCreateUserModelRegistryAccessLevel modelRegistryAccessLevel,
        @Deprecated @Nullable Boolean emailsDisabled,
        @Nullable Boolean emailsEnabled,
        @Nullable Boolean showDefaultAwardEmojis,
        @Nullable Boolean showDiffPreviewInEmail,
        @Nullable Boolean warnAboutPotentiallyUnwantedCharacters,
        @Nullable Boolean enforceAuthChecksOnUploads,
        @Nullable Boolean sharedRunnersEnabled,
        @Nullable Boolean groupRunnersEnabled,
        @Nullable GitLabProjectCreateUserResourceGroupDefaultProcessMode resourceGroupDefaultProcessMode,
        @Nullable Boolean resolveOutdatedDiffDiscussions,
        @Nullable Boolean removeSourceBranchAfterMerge,
        @Deprecated @Nullable Boolean packagesEnabled,
        @Deprecated @Nullable Boolean containerRegistryEnabled,
        @Nullable GitLabProjectCreateUserContainerExpirationPolicyAttributes containerExpirationPolicyAttributes,
        @Nullable Boolean lfsEnabled,
        @Nullable GitLabProjectCreateUserVisibility visibility,
        @Deprecated @Nullable Boolean publicBuilds,
        @Nullable Boolean publicJobs,
        @Nullable Boolean requestAccessEnabled,
        @Nullable Boolean onlyAllowMergeIfPipelineSucceeds,
        @Nullable Boolean allowMergeOnSkippedPipeline,
        @Nullable Boolean onlyAllowMergeIfAllDiscussionsAreResolved,
        @Deprecated @Nullable List<String> tagList,
        @Nullable List<String> topics,
        @Nullable Boolean printingMergeRequestLinkEnabled,
        @Nullable GitLabProjectCreateUserMergeMethod mergeMethod,
        @Nullable String suggestionCommitMessage,
        @Nullable String mergeCommitTemplate,
        @Nullable String squashCommitTemplate,
        @Nullable String issueBranchTemplate,
        @Nullable Boolean autoDevopsEnabled,
        @Nullable GitLabProjectCreateUserAutoDevopsDeployStrategy autoDevopsDeployStrategy,
        @Nullable Boolean autocloseReferencedIssues,
        @Nullable String repositoryStorage,
        @Nullable GitLabProjectCreateUserSquashOption squashOption,
        @Nullable Boolean mrDefaultTargetSelf,
        @Nullable String mrDefaultTitleTemplate,
        @Nullable Boolean cicdCatalogEnabled,
        @Nullable Boolean onlyAllowMergeIfAllStatusChecksPassed,
        @Deprecated @Nullable Integer approvalsBeforeMerge,
        @Deprecated @Nullable Boolean mirror,
        @Deprecated @Nullable Boolean mirrorTriggerBuilds,
        @Nullable String externalAuthorizationClassificationLabel,
        @Nullable GitLabProjectCreateUserRequirementsAccessLevel requirementsAccessLevel,
        @Nullable Boolean preventMergeWithoutJiraIssue,
        @Nullable Boolean autoDuoCodeReviewEnabled,
        @Nullable Boolean duoCodeReviewDecisionsEnabled,
        @Nullable Boolean duoCodeReviewLevelAllowed,
        @Nullable GitLabProjectCreateUserDuoCodeReviewDefaultLevel duoCodeReviewDefaultLevel,
        @Nullable Boolean duoRemoteFlowsEnabled,
        @Nullable Boolean duoSastFpDetectionEnabled,
        @Nullable Boolean duoSecretDetectionFpEnabled,
        @Nullable Boolean duoDependencyBumpBreakingChangesEnabled,
        @Nullable Boolean duoSastVrWorkflowEnabled,
        @Nullable Boolean sppRepositoryPipelineAccess,
        @Nullable String mergeRequestTitleRegex,
        @Nullable String mergeRequestTitleRegexDescription,
        @Nullable GitLabProjectCreateUserRepositoryObjectFormat repositoryObjectFormat,
        @Nullable Boolean initializeWithReadme,
        @Nullable Boolean useCustomTemplate,
        @Nullable Long groupWithProjectTemplatesId,
        @Nullable Long namespaceId,
        @Nullable String importUrl,
        @Nullable String templateName,
        @Nullable Long templateProjectId) {
    public GitLabProjectCreateUserPayload {
        requireNonNull(name, "name");
        tagList = ListUtils.copy(tagList);
        topics = ListUtils.copy(topics);
        requireMaxLength(mrDefaultTitleTemplate, 100, "mrDefaultTitleTemplate");
        if (importUrl != null && templateName != null) {
            throw new IllegalArgumentException("importUrl and templateName must not both be given");
        }
        if (importUrl != null && templateProjectId != null) {
            throw new IllegalArgumentException("importUrl and templateProjectId must not both be given");
        }
        if (templateName != null && templateProjectId != null) {
            throw new IllegalArgumentException("templateName and templateProjectId must not both be given");
        }
    }
}
