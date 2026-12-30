package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCreatePayload(
        @Nullable String name,
        @Nullable String path,
        @Nullable String defaultBranch,
        @Nullable String description,
        @Nullable GitLabProjectCreateBuildGitStrategy buildGitStrategy,
        @Nullable Integer buildTimeout,
        @Nullable GitLabProjectCreateAutoCancelPendingPipelines autoCancelPendingPipelines,
        @Nullable String ciConfigPath,
        @Nullable Boolean serviceDeskEnabled,
        @Deprecated @Nullable Boolean issuesEnabled,
        @Deprecated @Nullable Boolean mergeRequestsEnabled,
        @Deprecated @Nullable Boolean wikiEnabled,
        @Deprecated @Nullable Boolean jobsEnabled,
        @Deprecated @Nullable Boolean snippetsEnabled,
        @Nullable GitLabProjectCreateIssuesAccessLevel issuesAccessLevel,
        @Nullable GitLabProjectCreateRepositoryAccessLevel repositoryAccessLevel,
        @Nullable GitLabProjectCreateMergeRequestsAccessLevel mergeRequestsAccessLevel,
        @Nullable GitLabProjectCreateForkingAccessLevel forkingAccessLevel,
        @Nullable GitLabProjectCreateWikiAccessLevel wikiAccessLevel,
        @Nullable GitLabProjectCreateBuildsAccessLevel buildsAccessLevel,
        @Nullable GitLabProjectCreateSnippetsAccessLevel snippetsAccessLevel,
        @Nullable GitLabProjectCreatePackageRegistryAccessLevel packageRegistryAccessLevel,
        @Nullable GitLabProjectCreatePagesAccessLevel pagesAccessLevel,
        @Nullable GitLabProjectCreateAnalyticsAccessLevel analyticsAccessLevel,
        @Nullable GitLabProjectCreateContainerRegistryAccessLevel containerRegistryAccessLevel,
        @Nullable GitLabProjectCreateSecurityAndComplianceAccessLevel securityAndComplianceAccessLevel,
        @Nullable GitLabProjectCreateReleasesAccessLevel releasesAccessLevel,
        @Nullable GitLabProjectCreateEnvironmentsAccessLevel environmentsAccessLevel,
        @Nullable GitLabProjectCreateFeatureFlagsAccessLevel featureFlagsAccessLevel,
        @Nullable GitLabProjectCreateInfrastructureAccessLevel infrastructureAccessLevel,
        @Nullable GitLabProjectCreateMonitorAccessLevel monitorAccessLevel,
        @Nullable GitLabProjectCreateModelExperimentsAccessLevel modelExperimentsAccessLevel,
        @Nullable GitLabProjectCreateModelRegistryAccessLevel modelRegistryAccessLevel,
        @Deprecated @Nullable Boolean emailsDisabled,
        @Nullable Boolean emailsEnabled,
        @Nullable Boolean showDefaultAwardEmojis,
        @Nullable Boolean showDiffPreviewInEmail,
        @Nullable Boolean warnAboutPotentiallyUnwantedCharacters,
        @Nullable Boolean enforceAuthChecksOnUploads,
        @Nullable Boolean sharedRunnersEnabled,
        @Nullable Boolean groupRunnersEnabled,
        @Nullable GitLabProjectCreateResourceGroupDefaultProcessMode resourceGroupDefaultProcessMode,
        @Nullable Boolean resolveOutdatedDiffDiscussions,
        @Nullable Boolean removeSourceBranchAfterMerge,
        @Deprecated @Nullable Boolean packagesEnabled,
        @Deprecated @Nullable Boolean containerRegistryEnabled,
        @Nullable GitLabProjectCreateContainerExpirationPolicyAttributes containerExpirationPolicyAttributes,
        @Nullable Boolean lfsEnabled,
        @Nullable GitLabProjectCreateVisibility visibility,
        @Deprecated @Nullable Boolean publicBuilds,
        @Nullable Boolean publicJobs,
        @Nullable Boolean requestAccessEnabled,
        @Nullable Boolean onlyAllowMergeIfPipelineSucceeds,
        @Nullable Boolean allowMergeOnSkippedPipeline,
        @Nullable Boolean onlyAllowMergeIfAllDiscussionsAreResolved,
        @Deprecated @Nullable List<String> tagList,
        @Nullable List<String> topics,
        @Nullable Boolean printingMergeRequestLinkEnabled,
        @Nullable GitLabProjectCreateMergeMethod mergeMethod,
        @Nullable String suggestionCommitMessage,
        @Nullable String mergeCommitTemplate,
        @Nullable String squashCommitTemplate,
        @Nullable String issueBranchTemplate,
        @Nullable Boolean autoDevopsEnabled,
        @Nullable GitLabProjectCreateAutoDevopsDeployStrategy autoDevopsDeployStrategy,
        @Nullable Boolean autocloseReferencedIssues,
        @Nullable String repositoryStorage,
        @Nullable GitLabProjectCreateSquashOption squashOption,
        @Nullable Boolean mrDefaultTargetSelf,
        @Nullable String mrDefaultTitleTemplate,
        @Nullable Boolean cicdCatalogEnabled,
        @Nullable Boolean onlyAllowMergeIfAllStatusChecksPassed,
        @Deprecated @Nullable Integer approvalsBeforeMerge,
        @Deprecated @Nullable Boolean mirror,
        @Deprecated @Nullable Boolean mirrorTriggerBuilds,
        @Nullable String externalAuthorizationClassificationLabel,
        @Nullable GitLabProjectCreateRequirementsAccessLevel requirementsAccessLevel,
        @Nullable Boolean preventMergeWithoutJiraIssue,
        @Nullable Boolean autoDuoCodeReviewEnabled,
        @Nullable Boolean duoCodeReviewDecisionsEnabled,
        @Nullable Boolean duoCodeReviewLevelAllowed,
        @Nullable GitLabProjectCreateDuoCodeReviewDefaultLevel duoCodeReviewDefaultLevel,
        @Nullable Boolean duoRemoteFlowsEnabled,
        @Nullable Boolean duoSastFpDetectionEnabled,
        @Nullable Boolean duoSecretDetectionFpEnabled,
        @Nullable Boolean duoDependencyBumpBreakingChangesEnabled,
        @Nullable Boolean duoSastVrWorkflowEnabled,
        @Nullable Boolean sppRepositoryPipelineAccess,
        @Nullable String mergeRequestTitleRegex,
        @Nullable String mergeRequestTitleRegexDescription,
        @Nullable GitLabProjectCreateRepositoryObjectFormat repositoryObjectFormat,
        @Nullable Boolean initializeWithReadme,
        @Nullable Boolean useCustomTemplate,
        @Nullable Long groupWithProjectTemplatesId,
        @Nullable Long namespaceId,
        @Nullable String importUrl,
        @Nullable String templateName,
        @Nullable Long templateProjectId) {
    public GitLabProjectCreatePayload {
        tagList = ListUtils.copy(tagList);
        topics = ListUtils.copy(topics);
        requireMaxLength(mrDefaultTitleTemplate, 100, "mrDefaultTitleTemplate");
        if (name == null && path == null) {
            throw new IllegalArgumentException("at least one of name or path is required");
        }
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
