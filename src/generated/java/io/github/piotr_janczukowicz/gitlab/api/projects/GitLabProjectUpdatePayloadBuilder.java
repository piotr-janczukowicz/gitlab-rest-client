package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectUpdatePayloadBuilder {

    private String name;
    private String defaultBranch;
    private String path;
    private String description;
    private GitLabProjectUpdateBuildGitStrategy buildGitStrategy;
    private Integer buildTimeout;
    private GitLabProjectUpdateAutoCancelPendingPipelines autoCancelPendingPipelines;
    private String ciConfigPath;
    private Boolean serviceDeskEnabled;
    private Boolean issuesEnabled;
    private Boolean mergeRequestsEnabled;
    private Boolean wikiEnabled;
    private Boolean jobsEnabled;
    private Boolean snippetsEnabled;
    private GitLabProjectUpdateIssuesAccessLevel issuesAccessLevel;
    private GitLabProjectUpdateRepositoryAccessLevel repositoryAccessLevel;
    private GitLabProjectUpdateMergeRequestsAccessLevel mergeRequestsAccessLevel;
    private GitLabProjectUpdateForkingAccessLevel forkingAccessLevel;
    private GitLabProjectUpdateWikiAccessLevel wikiAccessLevel;
    private GitLabProjectUpdateBuildsAccessLevel buildsAccessLevel;
    private GitLabProjectUpdateSnippetsAccessLevel snippetsAccessLevel;
    private GitLabProjectUpdatePackageRegistryAccessLevel packageRegistryAccessLevel;
    private GitLabProjectUpdatePagesAccessLevel pagesAccessLevel;
    private GitLabProjectUpdateAnalyticsAccessLevel analyticsAccessLevel;
    private GitLabProjectUpdateContainerRegistryAccessLevel containerRegistryAccessLevel;
    private GitLabProjectUpdateSecurityAndComplianceAccessLevel securityAndComplianceAccessLevel;
    private GitLabProjectUpdateReleasesAccessLevel releasesAccessLevel;
    private GitLabProjectUpdateEnvironmentsAccessLevel environmentsAccessLevel;
    private GitLabProjectUpdateFeatureFlagsAccessLevel featureFlagsAccessLevel;
    private GitLabProjectUpdateInfrastructureAccessLevel infrastructureAccessLevel;
    private GitLabProjectUpdateMonitorAccessLevel monitorAccessLevel;
    private GitLabProjectUpdateModelExperimentsAccessLevel modelExperimentsAccessLevel;
    private GitLabProjectUpdateModelRegistryAccessLevel modelRegistryAccessLevel;
    private Boolean emailsDisabled;
    private Boolean emailsEnabled;
    private Boolean showDefaultAwardEmojis;
    private Boolean showDiffPreviewInEmail;
    private Boolean warnAboutPotentiallyUnwantedCharacters;
    private Boolean enforceAuthChecksOnUploads;
    private Boolean sharedRunnersEnabled;
    private Boolean groupRunnersEnabled;
    private GitLabProjectUpdateResourceGroupDefaultProcessMode resourceGroupDefaultProcessMode;
    private Boolean resolveOutdatedDiffDiscussions;
    private Boolean removeSourceBranchAfterMerge;
    private Boolean packagesEnabled;
    private Boolean containerRegistryEnabled;
    private GitLabProjectUpdateContainerExpirationPolicyAttributes containerExpirationPolicyAttributes;
    private Boolean lfsEnabled;
    private GitLabProjectUpdateVisibility visibility;
    private Boolean publicBuilds;
    private Boolean publicJobs;
    private Boolean requestAccessEnabled;
    private Boolean onlyAllowMergeIfPipelineSucceeds;
    private Boolean allowMergeOnSkippedPipeline;
    private Boolean onlyAllowMergeIfAllDiscussionsAreResolved;
    private List<String> tagList;
    private List<String> topics;
    private Boolean printingMergeRequestLinkEnabled;
    private GitLabProjectUpdateMergeMethod mergeMethod;
    private String suggestionCommitMessage;
    private String mergeCommitTemplate;
    private String squashCommitTemplate;
    private String issueBranchTemplate;
    private Boolean autoDevopsEnabled;
    private GitLabProjectUpdateAutoDevopsDeployStrategy autoDevopsDeployStrategy;
    private Boolean autocloseReferencedIssues;
    private String repositoryStorage;
    private GitLabProjectUpdateSquashOption squashOption;
    private Boolean mrDefaultTargetSelf;
    private String mrDefaultTitleTemplate;
    private Boolean cicdCatalogEnabled;
    private Boolean onlyAllowMergeIfAllStatusChecksPassed;
    private Integer approvalsBeforeMerge;
    private Boolean mirror;
    private Boolean mirrorTriggerBuilds;
    private String externalAuthorizationClassificationLabel;
    private GitLabProjectUpdateRequirementsAccessLevel requirementsAccessLevel;
    private Boolean preventMergeWithoutJiraIssue;
    private Boolean autoDuoCodeReviewEnabled;
    private Boolean duoCodeReviewDecisionsEnabled;
    private Boolean duoCodeReviewLevelAllowed;
    private GitLabProjectUpdateDuoCodeReviewDefaultLevel duoCodeReviewDefaultLevel;
    private Boolean duoRemoteFlowsEnabled;
    private Boolean duoSastFpDetectionEnabled;
    private Boolean duoSecretDetectionFpEnabled;
    private Boolean duoDependencyBumpBreakingChangesEnabled;
    private Boolean duoSastVrWorkflowEnabled;
    private Boolean sppRepositoryPipelineAccess;
    private String mergeRequestTitleRegex;
    private String mergeRequestTitleRegexDescription;
    private Integer ciDefaultGitDepth;
    private Boolean keepLatestArtifact;
    private Boolean ciForwardDeploymentEnabled;
    private Boolean ciForwardDeploymentRollbackAllowed;
    private Boolean ciAllowForkPipelinesToRunInParentProject;
    private Boolean ciSeparatedCaches;
    private Boolean restrictUserDefinedVariables;
    private GitLabProjectUpdateCiPipelineVariablesMinimumOverrideRole ciPipelineVariablesMinimumOverrideRole;
    private Boolean ciPushRepositoryForJobTokenAllowed;
    private List<String> ciIdTokenSubClaimComponents;
    private Integer ciDeletePipelinesInSeconds;
    private Long maxArtifactsSize;
    private Boolean protectMergeRequestPipelines;
    private Boolean ciDisplayPipelineVariables;
    private Boolean ciSkipBranchPipelinesForMrs;
    private Boolean automaticRebaseEnabled;
    private GitLabProjectUpdateFeatureFlagsMinimumRole featureFlagsMinimumRole;
    private Boolean allowPipelineTriggerApproveDeployment;
    private Long mirrorUserId;
    private Boolean onlyMirrorProtectedBranches;
    private String mirrorBranchRegex;
    private Boolean mirrorOverwritesDivergedBranches;
    private String importUrl;
    private Integer fallbackApprovalsRequired;
    private String issuesTemplate;
    private String mergeRequestsTemplate;
    private Boolean mergePipelinesEnabled;
    private Boolean mergeTrainsEnabled;
    private Boolean mergeTrainsSkipTrainAllowed;
    private GitLabProjectUpdateMergeTrainEnforcement mergeTrainEnforcement;
    private Integer maxPipelinesPerMergeTrain;
    private String ciRestrictPipelineCancellationRole;
    private Boolean webBasedCommitSigningEnabled;
    private Boolean securityPolicyPipelineMustSucceed;
    private GitLabProjectUpdateReviewerAssignmentStrategy reviewerAssignmentStrategy;

    private GitLabProjectUpdatePayloadBuilder() {}

    public static GitLabProjectUpdatePayloadBuilder builder() {
        return new GitLabProjectUpdatePayloadBuilder();
    }

    public static GitLabProjectUpdatePayloadBuilder builder(final GitLabProjectUpdatePayload from) {
        return new GitLabProjectUpdatePayloadBuilder()
                .name(from.name())
                .defaultBranch(from.defaultBranch())
                .path(from.path())
                .description(from.description())
                .buildGitStrategy(from.buildGitStrategy())
                .buildTimeout(from.buildTimeout())
                .autoCancelPendingPipelines(from.autoCancelPendingPipelines())
                .ciConfigPath(from.ciConfigPath())
                .serviceDeskEnabled(from.serviceDeskEnabled())
                .issuesEnabled(from.issuesEnabled())
                .mergeRequestsEnabled(from.mergeRequestsEnabled())
                .wikiEnabled(from.wikiEnabled())
                .jobsEnabled(from.jobsEnabled())
                .snippetsEnabled(from.snippetsEnabled())
                .issuesAccessLevel(from.issuesAccessLevel())
                .repositoryAccessLevel(from.repositoryAccessLevel())
                .mergeRequestsAccessLevel(from.mergeRequestsAccessLevel())
                .forkingAccessLevel(from.forkingAccessLevel())
                .wikiAccessLevel(from.wikiAccessLevel())
                .buildsAccessLevel(from.buildsAccessLevel())
                .snippetsAccessLevel(from.snippetsAccessLevel())
                .packageRegistryAccessLevel(from.packageRegistryAccessLevel())
                .pagesAccessLevel(from.pagesAccessLevel())
                .analyticsAccessLevel(from.analyticsAccessLevel())
                .containerRegistryAccessLevel(from.containerRegistryAccessLevel())
                .securityAndComplianceAccessLevel(from.securityAndComplianceAccessLevel())
                .releasesAccessLevel(from.releasesAccessLevel())
                .environmentsAccessLevel(from.environmentsAccessLevel())
                .featureFlagsAccessLevel(from.featureFlagsAccessLevel())
                .infrastructureAccessLevel(from.infrastructureAccessLevel())
                .monitorAccessLevel(from.monitorAccessLevel())
                .modelExperimentsAccessLevel(from.modelExperimentsAccessLevel())
                .modelRegistryAccessLevel(from.modelRegistryAccessLevel())
                .emailsDisabled(from.emailsDisabled())
                .emailsEnabled(from.emailsEnabled())
                .showDefaultAwardEmojis(from.showDefaultAwardEmojis())
                .showDiffPreviewInEmail(from.showDiffPreviewInEmail())
                .warnAboutPotentiallyUnwantedCharacters(from.warnAboutPotentiallyUnwantedCharacters())
                .enforceAuthChecksOnUploads(from.enforceAuthChecksOnUploads())
                .sharedRunnersEnabled(from.sharedRunnersEnabled())
                .groupRunnersEnabled(from.groupRunnersEnabled())
                .resourceGroupDefaultProcessMode(from.resourceGroupDefaultProcessMode())
                .resolveOutdatedDiffDiscussions(from.resolveOutdatedDiffDiscussions())
                .removeSourceBranchAfterMerge(from.removeSourceBranchAfterMerge())
                .packagesEnabled(from.packagesEnabled())
                .containerRegistryEnabled(from.containerRegistryEnabled())
                .containerExpirationPolicyAttributes(from.containerExpirationPolicyAttributes())
                .lfsEnabled(from.lfsEnabled())
                .visibility(from.visibility())
                .publicBuilds(from.publicBuilds())
                .publicJobs(from.publicJobs())
                .requestAccessEnabled(from.requestAccessEnabled())
                .onlyAllowMergeIfPipelineSucceeds(from.onlyAllowMergeIfPipelineSucceeds())
                .allowMergeOnSkippedPipeline(from.allowMergeOnSkippedPipeline())
                .onlyAllowMergeIfAllDiscussionsAreResolved(from.onlyAllowMergeIfAllDiscussionsAreResolved())
                .tagList(from.tagList())
                .topics(from.topics())
                .printingMergeRequestLinkEnabled(from.printingMergeRequestLinkEnabled())
                .mergeMethod(from.mergeMethod())
                .suggestionCommitMessage(from.suggestionCommitMessage())
                .mergeCommitTemplate(from.mergeCommitTemplate())
                .squashCommitTemplate(from.squashCommitTemplate())
                .issueBranchTemplate(from.issueBranchTemplate())
                .autoDevopsEnabled(from.autoDevopsEnabled())
                .autoDevopsDeployStrategy(from.autoDevopsDeployStrategy())
                .autocloseReferencedIssues(from.autocloseReferencedIssues())
                .repositoryStorage(from.repositoryStorage())
                .squashOption(from.squashOption())
                .mrDefaultTargetSelf(from.mrDefaultTargetSelf())
                .mrDefaultTitleTemplate(from.mrDefaultTitleTemplate())
                .cicdCatalogEnabled(from.cicdCatalogEnabled())
                .onlyAllowMergeIfAllStatusChecksPassed(from.onlyAllowMergeIfAllStatusChecksPassed())
                .approvalsBeforeMerge(from.approvalsBeforeMerge())
                .mirror(from.mirror())
                .mirrorTriggerBuilds(from.mirrorTriggerBuilds())
                .externalAuthorizationClassificationLabel(from.externalAuthorizationClassificationLabel())
                .requirementsAccessLevel(from.requirementsAccessLevel())
                .preventMergeWithoutJiraIssue(from.preventMergeWithoutJiraIssue())
                .autoDuoCodeReviewEnabled(from.autoDuoCodeReviewEnabled())
                .duoCodeReviewDecisionsEnabled(from.duoCodeReviewDecisionsEnabled())
                .duoCodeReviewLevelAllowed(from.duoCodeReviewLevelAllowed())
                .duoCodeReviewDefaultLevel(from.duoCodeReviewDefaultLevel())
                .duoRemoteFlowsEnabled(from.duoRemoteFlowsEnabled())
                .duoSastFpDetectionEnabled(from.duoSastFpDetectionEnabled())
                .duoSecretDetectionFpEnabled(from.duoSecretDetectionFpEnabled())
                .duoDependencyBumpBreakingChangesEnabled(from.duoDependencyBumpBreakingChangesEnabled())
                .duoSastVrWorkflowEnabled(from.duoSastVrWorkflowEnabled())
                .sppRepositoryPipelineAccess(from.sppRepositoryPipelineAccess())
                .mergeRequestTitleRegex(from.mergeRequestTitleRegex())
                .mergeRequestTitleRegexDescription(from.mergeRequestTitleRegexDescription())
                .ciDefaultGitDepth(from.ciDefaultGitDepth())
                .keepLatestArtifact(from.keepLatestArtifact())
                .ciForwardDeploymentEnabled(from.ciForwardDeploymentEnabled())
                .ciForwardDeploymentRollbackAllowed(from.ciForwardDeploymentRollbackAllowed())
                .ciAllowForkPipelinesToRunInParentProject(from.ciAllowForkPipelinesToRunInParentProject())
                .ciSeparatedCaches(from.ciSeparatedCaches())
                .restrictUserDefinedVariables(from.restrictUserDefinedVariables())
                .ciPipelineVariablesMinimumOverrideRole(from.ciPipelineVariablesMinimumOverrideRole())
                .ciPushRepositoryForJobTokenAllowed(from.ciPushRepositoryForJobTokenAllowed())
                .ciIdTokenSubClaimComponents(from.ciIdTokenSubClaimComponents())
                .ciDeletePipelinesInSeconds(from.ciDeletePipelinesInSeconds())
                .maxArtifactsSize(from.maxArtifactsSize())
                .protectMergeRequestPipelines(from.protectMergeRequestPipelines())
                .ciDisplayPipelineVariables(from.ciDisplayPipelineVariables())
                .ciSkipBranchPipelinesForMrs(from.ciSkipBranchPipelinesForMrs())
                .automaticRebaseEnabled(from.automaticRebaseEnabled())
                .featureFlagsMinimumRole(from.featureFlagsMinimumRole())
                .allowPipelineTriggerApproveDeployment(from.allowPipelineTriggerApproveDeployment())
                .mirrorUserId(from.mirrorUserId())
                .onlyMirrorProtectedBranches(from.onlyMirrorProtectedBranches())
                .mirrorBranchRegex(from.mirrorBranchRegex())
                .mirrorOverwritesDivergedBranches(from.mirrorOverwritesDivergedBranches())
                .importUrl(from.importUrl())
                .fallbackApprovalsRequired(from.fallbackApprovalsRequired())
                .issuesTemplate(from.issuesTemplate())
                .mergeRequestsTemplate(from.mergeRequestsTemplate())
                .mergePipelinesEnabled(from.mergePipelinesEnabled())
                .mergeTrainsEnabled(from.mergeTrainsEnabled())
                .mergeTrainsSkipTrainAllowed(from.mergeTrainsSkipTrainAllowed())
                .mergeTrainEnforcement(from.mergeTrainEnforcement())
                .maxPipelinesPerMergeTrain(from.maxPipelinesPerMergeTrain())
                .ciRestrictPipelineCancellationRole(from.ciRestrictPipelineCancellationRole())
                .webBasedCommitSigningEnabled(from.webBasedCommitSigningEnabled())
                .securityPolicyPipelineMustSucceed(from.securityPolicyPipelineMustSucceed())
                .reviewerAssignmentStrategy(from.reviewerAssignmentStrategy());
    }

    public GitLabProjectUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder buildGitStrategy(final GitLabProjectUpdateBuildGitStrategy buildGitStrategy) {
        this.buildGitStrategy = buildGitStrategy;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder buildTimeout(final Integer buildTimeout) {
        this.buildTimeout = buildTimeout;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder autoCancelPendingPipelines(final GitLabProjectUpdateAutoCancelPendingPipelines autoCancelPendingPipelines) {
        this.autoCancelPendingPipelines = autoCancelPendingPipelines;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder ciConfigPath(final String ciConfigPath) {
        this.ciConfigPath = ciConfigPath;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder serviceDeskEnabled(final Boolean serviceDeskEnabled) {
        this.serviceDeskEnabled = serviceDeskEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder issuesEnabled(final Boolean issuesEnabled) {
        this.issuesEnabled = issuesEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder mergeRequestsEnabled(final Boolean mergeRequestsEnabled) {
        this.mergeRequestsEnabled = mergeRequestsEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder wikiEnabled(final Boolean wikiEnabled) {
        this.wikiEnabled = wikiEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder jobsEnabled(final Boolean jobsEnabled) {
        this.jobsEnabled = jobsEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder snippetsEnabled(final Boolean snippetsEnabled) {
        this.snippetsEnabled = snippetsEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder issuesAccessLevel(final GitLabProjectUpdateIssuesAccessLevel issuesAccessLevel) {
        this.issuesAccessLevel = issuesAccessLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder repositoryAccessLevel(final GitLabProjectUpdateRepositoryAccessLevel repositoryAccessLevel) {
        this.repositoryAccessLevel = repositoryAccessLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder mergeRequestsAccessLevel(final GitLabProjectUpdateMergeRequestsAccessLevel mergeRequestsAccessLevel) {
        this.mergeRequestsAccessLevel = mergeRequestsAccessLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder forkingAccessLevel(final GitLabProjectUpdateForkingAccessLevel forkingAccessLevel) {
        this.forkingAccessLevel = forkingAccessLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder wikiAccessLevel(final GitLabProjectUpdateWikiAccessLevel wikiAccessLevel) {
        this.wikiAccessLevel = wikiAccessLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder buildsAccessLevel(final GitLabProjectUpdateBuildsAccessLevel buildsAccessLevel) {
        this.buildsAccessLevel = buildsAccessLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder snippetsAccessLevel(final GitLabProjectUpdateSnippetsAccessLevel snippetsAccessLevel) {
        this.snippetsAccessLevel = snippetsAccessLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder packageRegistryAccessLevel(final GitLabProjectUpdatePackageRegistryAccessLevel packageRegistryAccessLevel) {
        this.packageRegistryAccessLevel = packageRegistryAccessLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder pagesAccessLevel(final GitLabProjectUpdatePagesAccessLevel pagesAccessLevel) {
        this.pagesAccessLevel = pagesAccessLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder analyticsAccessLevel(final GitLabProjectUpdateAnalyticsAccessLevel analyticsAccessLevel) {
        this.analyticsAccessLevel = analyticsAccessLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder containerRegistryAccessLevel(final GitLabProjectUpdateContainerRegistryAccessLevel containerRegistryAccessLevel) {
        this.containerRegistryAccessLevel = containerRegistryAccessLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder securityAndComplianceAccessLevel(final GitLabProjectUpdateSecurityAndComplianceAccessLevel securityAndComplianceAccessLevel) {
        this.securityAndComplianceAccessLevel = securityAndComplianceAccessLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder releasesAccessLevel(final GitLabProjectUpdateReleasesAccessLevel releasesAccessLevel) {
        this.releasesAccessLevel = releasesAccessLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder environmentsAccessLevel(final GitLabProjectUpdateEnvironmentsAccessLevel environmentsAccessLevel) {
        this.environmentsAccessLevel = environmentsAccessLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder featureFlagsAccessLevel(final GitLabProjectUpdateFeatureFlagsAccessLevel featureFlagsAccessLevel) {
        this.featureFlagsAccessLevel = featureFlagsAccessLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder infrastructureAccessLevel(final GitLabProjectUpdateInfrastructureAccessLevel infrastructureAccessLevel) {
        this.infrastructureAccessLevel = infrastructureAccessLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder monitorAccessLevel(final GitLabProjectUpdateMonitorAccessLevel monitorAccessLevel) {
        this.monitorAccessLevel = monitorAccessLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder modelExperimentsAccessLevel(final GitLabProjectUpdateModelExperimentsAccessLevel modelExperimentsAccessLevel) {
        this.modelExperimentsAccessLevel = modelExperimentsAccessLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder modelRegistryAccessLevel(final GitLabProjectUpdateModelRegistryAccessLevel modelRegistryAccessLevel) {
        this.modelRegistryAccessLevel = modelRegistryAccessLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder emailsDisabled(final Boolean emailsDisabled) {
        this.emailsDisabled = emailsDisabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder emailsEnabled(final Boolean emailsEnabled) {
        this.emailsEnabled = emailsEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder showDefaultAwardEmojis(final Boolean showDefaultAwardEmojis) {
        this.showDefaultAwardEmojis = showDefaultAwardEmojis;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder showDiffPreviewInEmail(final Boolean showDiffPreviewInEmail) {
        this.showDiffPreviewInEmail = showDiffPreviewInEmail;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder warnAboutPotentiallyUnwantedCharacters(final Boolean warnAboutPotentiallyUnwantedCharacters) {
        this.warnAboutPotentiallyUnwantedCharacters = warnAboutPotentiallyUnwantedCharacters;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder enforceAuthChecksOnUploads(final Boolean enforceAuthChecksOnUploads) {
        this.enforceAuthChecksOnUploads = enforceAuthChecksOnUploads;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder sharedRunnersEnabled(final Boolean sharedRunnersEnabled) {
        this.sharedRunnersEnabled = sharedRunnersEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder groupRunnersEnabled(final Boolean groupRunnersEnabled) {
        this.groupRunnersEnabled = groupRunnersEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder resourceGroupDefaultProcessMode(final GitLabProjectUpdateResourceGroupDefaultProcessMode resourceGroupDefaultProcessMode) {
        this.resourceGroupDefaultProcessMode = resourceGroupDefaultProcessMode;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder resolveOutdatedDiffDiscussions(final Boolean resolveOutdatedDiffDiscussions) {
        this.resolveOutdatedDiffDiscussions = resolveOutdatedDiffDiscussions;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder removeSourceBranchAfterMerge(final Boolean removeSourceBranchAfterMerge) {
        this.removeSourceBranchAfterMerge = removeSourceBranchAfterMerge;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder packagesEnabled(final Boolean packagesEnabled) {
        this.packagesEnabled = packagesEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder containerRegistryEnabled(final Boolean containerRegistryEnabled) {
        this.containerRegistryEnabled = containerRegistryEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder containerExpirationPolicyAttributes(final GitLabProjectUpdateContainerExpirationPolicyAttributes containerExpirationPolicyAttributes) {
        this.containerExpirationPolicyAttributes = containerExpirationPolicyAttributes;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder lfsEnabled(final Boolean lfsEnabled) {
        this.lfsEnabled = lfsEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder visibility(final GitLabProjectUpdateVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder publicBuilds(final Boolean publicBuilds) {
        this.publicBuilds = publicBuilds;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder publicJobs(final Boolean publicJobs) {
        this.publicJobs = publicJobs;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder requestAccessEnabled(final Boolean requestAccessEnabled) {
        this.requestAccessEnabled = requestAccessEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder onlyAllowMergeIfPipelineSucceeds(final Boolean onlyAllowMergeIfPipelineSucceeds) {
        this.onlyAllowMergeIfPipelineSucceeds = onlyAllowMergeIfPipelineSucceeds;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder allowMergeOnSkippedPipeline(final Boolean allowMergeOnSkippedPipeline) {
        this.allowMergeOnSkippedPipeline = allowMergeOnSkippedPipeline;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder onlyAllowMergeIfAllDiscussionsAreResolved(final Boolean onlyAllowMergeIfAllDiscussionsAreResolved) {
        this.onlyAllowMergeIfAllDiscussionsAreResolved = onlyAllowMergeIfAllDiscussionsAreResolved;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder printingMergeRequestLinkEnabled(final Boolean printingMergeRequestLinkEnabled) {
        this.printingMergeRequestLinkEnabled = printingMergeRequestLinkEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder mergeMethod(final GitLabProjectUpdateMergeMethod mergeMethod) {
        this.mergeMethod = mergeMethod;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder suggestionCommitMessage(final String suggestionCommitMessage) {
        this.suggestionCommitMessage = suggestionCommitMessage;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder mergeCommitTemplate(final String mergeCommitTemplate) {
        this.mergeCommitTemplate = mergeCommitTemplate;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder squashCommitTemplate(final String squashCommitTemplate) {
        this.squashCommitTemplate = squashCommitTemplate;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder issueBranchTemplate(final String issueBranchTemplate) {
        this.issueBranchTemplate = issueBranchTemplate;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder autoDevopsEnabled(final Boolean autoDevopsEnabled) {
        this.autoDevopsEnabled = autoDevopsEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder autoDevopsDeployStrategy(final GitLabProjectUpdateAutoDevopsDeployStrategy autoDevopsDeployStrategy) {
        this.autoDevopsDeployStrategy = autoDevopsDeployStrategy;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder autocloseReferencedIssues(final Boolean autocloseReferencedIssues) {
        this.autocloseReferencedIssues = autocloseReferencedIssues;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder squashOption(final GitLabProjectUpdateSquashOption squashOption) {
        this.squashOption = squashOption;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder mrDefaultTargetSelf(final Boolean mrDefaultTargetSelf) {
        this.mrDefaultTargetSelf = mrDefaultTargetSelf;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder mrDefaultTitleTemplate(final String mrDefaultTitleTemplate) {
        this.mrDefaultTitleTemplate = mrDefaultTitleTemplate;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder cicdCatalogEnabled(final Boolean cicdCatalogEnabled) {
        this.cicdCatalogEnabled = cicdCatalogEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder onlyAllowMergeIfAllStatusChecksPassed(final Boolean onlyAllowMergeIfAllStatusChecksPassed) {
        this.onlyAllowMergeIfAllStatusChecksPassed = onlyAllowMergeIfAllStatusChecksPassed;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder approvalsBeforeMerge(final Integer approvalsBeforeMerge) {
        this.approvalsBeforeMerge = approvalsBeforeMerge;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder mirror(final Boolean mirror) {
        this.mirror = mirror;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder mirrorTriggerBuilds(final Boolean mirrorTriggerBuilds) {
        this.mirrorTriggerBuilds = mirrorTriggerBuilds;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder externalAuthorizationClassificationLabel(final String externalAuthorizationClassificationLabel) {
        this.externalAuthorizationClassificationLabel = externalAuthorizationClassificationLabel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder requirementsAccessLevel(final GitLabProjectUpdateRequirementsAccessLevel requirementsAccessLevel) {
        this.requirementsAccessLevel = requirementsAccessLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder preventMergeWithoutJiraIssue(final Boolean preventMergeWithoutJiraIssue) {
        this.preventMergeWithoutJiraIssue = preventMergeWithoutJiraIssue;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder autoDuoCodeReviewEnabled(final Boolean autoDuoCodeReviewEnabled) {
        this.autoDuoCodeReviewEnabled = autoDuoCodeReviewEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder duoCodeReviewDecisionsEnabled(final Boolean duoCodeReviewDecisionsEnabled) {
        this.duoCodeReviewDecisionsEnabled = duoCodeReviewDecisionsEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder duoCodeReviewLevelAllowed(final Boolean duoCodeReviewLevelAllowed) {
        this.duoCodeReviewLevelAllowed = duoCodeReviewLevelAllowed;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder duoCodeReviewDefaultLevel(final GitLabProjectUpdateDuoCodeReviewDefaultLevel duoCodeReviewDefaultLevel) {
        this.duoCodeReviewDefaultLevel = duoCodeReviewDefaultLevel;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder duoRemoteFlowsEnabled(final Boolean duoRemoteFlowsEnabled) {
        this.duoRemoteFlowsEnabled = duoRemoteFlowsEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder duoSastFpDetectionEnabled(final Boolean duoSastFpDetectionEnabled) {
        this.duoSastFpDetectionEnabled = duoSastFpDetectionEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder duoSecretDetectionFpEnabled(final Boolean duoSecretDetectionFpEnabled) {
        this.duoSecretDetectionFpEnabled = duoSecretDetectionFpEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder duoDependencyBumpBreakingChangesEnabled(final Boolean duoDependencyBumpBreakingChangesEnabled) {
        this.duoDependencyBumpBreakingChangesEnabled = duoDependencyBumpBreakingChangesEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder duoSastVrWorkflowEnabled(final Boolean duoSastVrWorkflowEnabled) {
        this.duoSastVrWorkflowEnabled = duoSastVrWorkflowEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder sppRepositoryPipelineAccess(final Boolean sppRepositoryPipelineAccess) {
        this.sppRepositoryPipelineAccess = sppRepositoryPipelineAccess;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder mergeRequestTitleRegex(final String mergeRequestTitleRegex) {
        this.mergeRequestTitleRegex = mergeRequestTitleRegex;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder mergeRequestTitleRegexDescription(final String mergeRequestTitleRegexDescription) {
        this.mergeRequestTitleRegexDescription = mergeRequestTitleRegexDescription;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder ciDefaultGitDepth(final Integer ciDefaultGitDepth) {
        this.ciDefaultGitDepth = ciDefaultGitDepth;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder keepLatestArtifact(final Boolean keepLatestArtifact) {
        this.keepLatestArtifact = keepLatestArtifact;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder ciForwardDeploymentEnabled(final Boolean ciForwardDeploymentEnabled) {
        this.ciForwardDeploymentEnabled = ciForwardDeploymentEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder ciForwardDeploymentRollbackAllowed(final Boolean ciForwardDeploymentRollbackAllowed) {
        this.ciForwardDeploymentRollbackAllowed = ciForwardDeploymentRollbackAllowed;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder ciAllowForkPipelinesToRunInParentProject(final Boolean ciAllowForkPipelinesToRunInParentProject) {
        this.ciAllowForkPipelinesToRunInParentProject = ciAllowForkPipelinesToRunInParentProject;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder ciSeparatedCaches(final Boolean ciSeparatedCaches) {
        this.ciSeparatedCaches = ciSeparatedCaches;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder restrictUserDefinedVariables(final Boolean restrictUserDefinedVariables) {
        this.restrictUserDefinedVariables = restrictUserDefinedVariables;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder ciPipelineVariablesMinimumOverrideRole(final GitLabProjectUpdateCiPipelineVariablesMinimumOverrideRole ciPipelineVariablesMinimumOverrideRole) {
        this.ciPipelineVariablesMinimumOverrideRole = ciPipelineVariablesMinimumOverrideRole;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder ciPushRepositoryForJobTokenAllowed(final Boolean ciPushRepositoryForJobTokenAllowed) {
        this.ciPushRepositoryForJobTokenAllowed = ciPushRepositoryForJobTokenAllowed;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder ciIdTokenSubClaimComponents(final List<String> ciIdTokenSubClaimComponents) {
        this.ciIdTokenSubClaimComponents = ciIdTokenSubClaimComponents;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder ciDeletePipelinesInSeconds(final Integer ciDeletePipelinesInSeconds) {
        this.ciDeletePipelinesInSeconds = ciDeletePipelinesInSeconds;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder maxArtifactsSize(final Long maxArtifactsSize) {
        this.maxArtifactsSize = maxArtifactsSize;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder protectMergeRequestPipelines(final Boolean protectMergeRequestPipelines) {
        this.protectMergeRequestPipelines = protectMergeRequestPipelines;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder ciDisplayPipelineVariables(final Boolean ciDisplayPipelineVariables) {
        this.ciDisplayPipelineVariables = ciDisplayPipelineVariables;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder ciSkipBranchPipelinesForMrs(final Boolean ciSkipBranchPipelinesForMrs) {
        this.ciSkipBranchPipelinesForMrs = ciSkipBranchPipelinesForMrs;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder automaticRebaseEnabled(final Boolean automaticRebaseEnabled) {
        this.automaticRebaseEnabled = automaticRebaseEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder featureFlagsMinimumRole(final GitLabProjectUpdateFeatureFlagsMinimumRole featureFlagsMinimumRole) {
        this.featureFlagsMinimumRole = featureFlagsMinimumRole;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder allowPipelineTriggerApproveDeployment(final Boolean allowPipelineTriggerApproveDeployment) {
        this.allowPipelineTriggerApproveDeployment = allowPipelineTriggerApproveDeployment;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder mirrorUserId(final Long mirrorUserId) {
        this.mirrorUserId = mirrorUserId;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder onlyMirrorProtectedBranches(final Boolean onlyMirrorProtectedBranches) {
        this.onlyMirrorProtectedBranches = onlyMirrorProtectedBranches;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder mirrorBranchRegex(final String mirrorBranchRegex) {
        this.mirrorBranchRegex = mirrorBranchRegex;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder mirrorOverwritesDivergedBranches(final Boolean mirrorOverwritesDivergedBranches) {
        this.mirrorOverwritesDivergedBranches = mirrorOverwritesDivergedBranches;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder importUrl(final String importUrl) {
        this.importUrl = importUrl;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder fallbackApprovalsRequired(final Integer fallbackApprovalsRequired) {
        this.fallbackApprovalsRequired = fallbackApprovalsRequired;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder issuesTemplate(final String issuesTemplate) {
        this.issuesTemplate = issuesTemplate;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder mergeRequestsTemplate(final String mergeRequestsTemplate) {
        this.mergeRequestsTemplate = mergeRequestsTemplate;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder mergePipelinesEnabled(final Boolean mergePipelinesEnabled) {
        this.mergePipelinesEnabled = mergePipelinesEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder mergeTrainsEnabled(final Boolean mergeTrainsEnabled) {
        this.mergeTrainsEnabled = mergeTrainsEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder mergeTrainsSkipTrainAllowed(final Boolean mergeTrainsSkipTrainAllowed) {
        this.mergeTrainsSkipTrainAllowed = mergeTrainsSkipTrainAllowed;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder mergeTrainEnforcement(final GitLabProjectUpdateMergeTrainEnforcement mergeTrainEnforcement) {
        this.mergeTrainEnforcement = mergeTrainEnforcement;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder maxPipelinesPerMergeTrain(final Integer maxPipelinesPerMergeTrain) {
        this.maxPipelinesPerMergeTrain = maxPipelinesPerMergeTrain;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder ciRestrictPipelineCancellationRole(final String ciRestrictPipelineCancellationRole) {
        this.ciRestrictPipelineCancellationRole = ciRestrictPipelineCancellationRole;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder webBasedCommitSigningEnabled(final Boolean webBasedCommitSigningEnabled) {
        this.webBasedCommitSigningEnabled = webBasedCommitSigningEnabled;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder securityPolicyPipelineMustSucceed(final Boolean securityPolicyPipelineMustSucceed) {
        this.securityPolicyPipelineMustSucceed = securityPolicyPipelineMustSucceed;
        return this;
    }

    public GitLabProjectUpdatePayloadBuilder reviewerAssignmentStrategy(final GitLabProjectUpdateReviewerAssignmentStrategy reviewerAssignmentStrategy) {
        this.reviewerAssignmentStrategy = reviewerAssignmentStrategy;
        return this;
    }

    public GitLabProjectUpdatePayload build() {
        return new GitLabProjectUpdatePayload(name, defaultBranch, path, description, buildGitStrategy, buildTimeout, autoCancelPendingPipelines, ciConfigPath, serviceDeskEnabled, issuesEnabled, mergeRequestsEnabled, wikiEnabled, jobsEnabled, snippetsEnabled, issuesAccessLevel, repositoryAccessLevel, mergeRequestsAccessLevel, forkingAccessLevel, wikiAccessLevel, buildsAccessLevel, snippetsAccessLevel, packageRegistryAccessLevel, pagesAccessLevel, analyticsAccessLevel, containerRegistryAccessLevel, securityAndComplianceAccessLevel, releasesAccessLevel, environmentsAccessLevel, featureFlagsAccessLevel, infrastructureAccessLevel, monitorAccessLevel, modelExperimentsAccessLevel, modelRegistryAccessLevel, emailsDisabled, emailsEnabled, showDefaultAwardEmojis, showDiffPreviewInEmail, warnAboutPotentiallyUnwantedCharacters, enforceAuthChecksOnUploads, sharedRunnersEnabled, groupRunnersEnabled, resourceGroupDefaultProcessMode, resolveOutdatedDiffDiscussions, removeSourceBranchAfterMerge, packagesEnabled, containerRegistryEnabled, containerExpirationPolicyAttributes, lfsEnabled, visibility, publicBuilds, publicJobs, requestAccessEnabled, onlyAllowMergeIfPipelineSucceeds, allowMergeOnSkippedPipeline, onlyAllowMergeIfAllDiscussionsAreResolved, tagList, topics, printingMergeRequestLinkEnabled, mergeMethod, suggestionCommitMessage, mergeCommitTemplate, squashCommitTemplate, issueBranchTemplate, autoDevopsEnabled, autoDevopsDeployStrategy, autocloseReferencedIssues, repositoryStorage, squashOption, mrDefaultTargetSelf, mrDefaultTitleTemplate, cicdCatalogEnabled, onlyAllowMergeIfAllStatusChecksPassed, approvalsBeforeMerge, mirror, mirrorTriggerBuilds, externalAuthorizationClassificationLabel, requirementsAccessLevel, preventMergeWithoutJiraIssue, autoDuoCodeReviewEnabled, duoCodeReviewDecisionsEnabled, duoCodeReviewLevelAllowed, duoCodeReviewDefaultLevel, duoRemoteFlowsEnabled, duoSastFpDetectionEnabled, duoSecretDetectionFpEnabled, duoDependencyBumpBreakingChangesEnabled, duoSastVrWorkflowEnabled, sppRepositoryPipelineAccess, mergeRequestTitleRegex, mergeRequestTitleRegexDescription, ciDefaultGitDepth, keepLatestArtifact, ciForwardDeploymentEnabled, ciForwardDeploymentRollbackAllowed, ciAllowForkPipelinesToRunInParentProject, ciSeparatedCaches, restrictUserDefinedVariables, ciPipelineVariablesMinimumOverrideRole, ciPushRepositoryForJobTokenAllowed, ciIdTokenSubClaimComponents, ciDeletePipelinesInSeconds, maxArtifactsSize, protectMergeRequestPipelines, ciDisplayPipelineVariables, ciSkipBranchPipelinesForMrs, automaticRebaseEnabled, featureFlagsMinimumRole, allowPipelineTriggerApproveDeployment, mirrorUserId, onlyMirrorProtectedBranches, mirrorBranchRegex, mirrorOverwritesDivergedBranches, importUrl, fallbackApprovalsRequired, issuesTemplate, mergeRequestsTemplate, mergePipelinesEnabled, mergeTrainsEnabled, mergeTrainsSkipTrainAllowed, mergeTrainEnforcement, maxPipelinesPerMergeTrain, ciRestrictPipelineCancellationRole, webBasedCommitSigningEnabled, securityPolicyPipelineMustSucceed, reviewerAssignmentStrategy);
    }
}
