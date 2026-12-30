package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectCreateUserPayloadBuilder {

    private String name;
    private String path;
    private String defaultBranch;
    private String description;
    private GitLabProjectCreateUserBuildGitStrategy buildGitStrategy;
    private Integer buildTimeout;
    private GitLabProjectCreateUserAutoCancelPendingPipelines autoCancelPendingPipelines;
    private String ciConfigPath;
    private Boolean serviceDeskEnabled;
    private Boolean issuesEnabled;
    private Boolean mergeRequestsEnabled;
    private Boolean wikiEnabled;
    private Boolean jobsEnabled;
    private Boolean snippetsEnabled;
    private GitLabProjectCreateUserIssuesAccessLevel issuesAccessLevel;
    private GitLabProjectCreateUserRepositoryAccessLevel repositoryAccessLevel;
    private GitLabProjectCreateUserMergeRequestsAccessLevel mergeRequestsAccessLevel;
    private GitLabProjectCreateUserForkingAccessLevel forkingAccessLevel;
    private GitLabProjectCreateUserWikiAccessLevel wikiAccessLevel;
    private GitLabProjectCreateUserBuildsAccessLevel buildsAccessLevel;
    private GitLabProjectCreateUserSnippetsAccessLevel snippetsAccessLevel;
    private GitLabProjectCreateUserPackageRegistryAccessLevel packageRegistryAccessLevel;
    private GitLabProjectCreateUserPagesAccessLevel pagesAccessLevel;
    private GitLabProjectCreateUserAnalyticsAccessLevel analyticsAccessLevel;
    private GitLabProjectCreateUserContainerRegistryAccessLevel containerRegistryAccessLevel;
    private GitLabProjectCreateUserSecurityAndComplianceAccessLevel securityAndComplianceAccessLevel;
    private GitLabProjectCreateUserReleasesAccessLevel releasesAccessLevel;
    private GitLabProjectCreateUserEnvironmentsAccessLevel environmentsAccessLevel;
    private GitLabProjectCreateUserFeatureFlagsAccessLevel featureFlagsAccessLevel;
    private GitLabProjectCreateUserInfrastructureAccessLevel infrastructureAccessLevel;
    private GitLabProjectCreateUserMonitorAccessLevel monitorAccessLevel;
    private GitLabProjectCreateUserModelExperimentsAccessLevel modelExperimentsAccessLevel;
    private GitLabProjectCreateUserModelRegistryAccessLevel modelRegistryAccessLevel;
    private Boolean emailsDisabled;
    private Boolean emailsEnabled;
    private Boolean showDefaultAwardEmojis;
    private Boolean showDiffPreviewInEmail;
    private Boolean warnAboutPotentiallyUnwantedCharacters;
    private Boolean enforceAuthChecksOnUploads;
    private Boolean sharedRunnersEnabled;
    private Boolean groupRunnersEnabled;
    private GitLabProjectCreateUserResourceGroupDefaultProcessMode resourceGroupDefaultProcessMode;
    private Boolean resolveOutdatedDiffDiscussions;
    private Boolean removeSourceBranchAfterMerge;
    private Boolean packagesEnabled;
    private Boolean containerRegistryEnabled;
    private GitLabProjectCreateUserContainerExpirationPolicyAttributes containerExpirationPolicyAttributes;
    private Boolean lfsEnabled;
    private GitLabProjectCreateUserVisibility visibility;
    private Boolean publicBuilds;
    private Boolean publicJobs;
    private Boolean requestAccessEnabled;
    private Boolean onlyAllowMergeIfPipelineSucceeds;
    private Boolean allowMergeOnSkippedPipeline;
    private Boolean onlyAllowMergeIfAllDiscussionsAreResolved;
    private List<String> tagList;
    private List<String> topics;
    private Boolean printingMergeRequestLinkEnabled;
    private GitLabProjectCreateUserMergeMethod mergeMethod;
    private String suggestionCommitMessage;
    private String mergeCommitTemplate;
    private String squashCommitTemplate;
    private String issueBranchTemplate;
    private Boolean autoDevopsEnabled;
    private GitLabProjectCreateUserAutoDevopsDeployStrategy autoDevopsDeployStrategy;
    private Boolean autocloseReferencedIssues;
    private String repositoryStorage;
    private GitLabProjectCreateUserSquashOption squashOption;
    private Boolean mrDefaultTargetSelf;
    private String mrDefaultTitleTemplate;
    private Boolean cicdCatalogEnabled;
    private Boolean onlyAllowMergeIfAllStatusChecksPassed;
    private Integer approvalsBeforeMerge;
    private Boolean mirror;
    private Boolean mirrorTriggerBuilds;
    private String externalAuthorizationClassificationLabel;
    private GitLabProjectCreateUserRequirementsAccessLevel requirementsAccessLevel;
    private Boolean preventMergeWithoutJiraIssue;
    private Boolean autoDuoCodeReviewEnabled;
    private Boolean duoCodeReviewDecisionsEnabled;
    private Boolean duoCodeReviewLevelAllowed;
    private GitLabProjectCreateUserDuoCodeReviewDefaultLevel duoCodeReviewDefaultLevel;
    private Boolean duoRemoteFlowsEnabled;
    private Boolean duoSastFpDetectionEnabled;
    private Boolean duoSecretDetectionFpEnabled;
    private Boolean duoDependencyBumpBreakingChangesEnabled;
    private Boolean duoSastVrWorkflowEnabled;
    private Boolean sppRepositoryPipelineAccess;
    private String mergeRequestTitleRegex;
    private String mergeRequestTitleRegexDescription;
    private GitLabProjectCreateUserRepositoryObjectFormat repositoryObjectFormat;
    private Boolean initializeWithReadme;
    private Boolean useCustomTemplate;
    private Long groupWithProjectTemplatesId;
    private Long namespaceId;
    private String importUrl;
    private String templateName;
    private Long templateProjectId;

    private GitLabProjectCreateUserPayloadBuilder() {}

    public static GitLabProjectCreateUserPayloadBuilder builder() {
        return new GitLabProjectCreateUserPayloadBuilder();
    }

    public static GitLabProjectCreateUserPayloadBuilder builder(final GitLabProjectCreateUserPayload from) {
        return new GitLabProjectCreateUserPayloadBuilder()
                .name(from.name())
                .path(from.path())
                .defaultBranch(from.defaultBranch())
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
                .repositoryObjectFormat(from.repositoryObjectFormat())
                .initializeWithReadme(from.initializeWithReadme())
                .useCustomTemplate(from.useCustomTemplate())
                .groupWithProjectTemplatesId(from.groupWithProjectTemplatesId())
                .namespaceId(from.namespaceId())
                .importUrl(from.importUrl())
                .templateName(from.templateName())
                .templateProjectId(from.templateProjectId());
    }

    public GitLabProjectCreateUserPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder buildGitStrategy(final GitLabProjectCreateUserBuildGitStrategy buildGitStrategy) {
        this.buildGitStrategy = buildGitStrategy;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder buildTimeout(final Integer buildTimeout) {
        this.buildTimeout = buildTimeout;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder autoCancelPendingPipelines(final GitLabProjectCreateUserAutoCancelPendingPipelines autoCancelPendingPipelines) {
        this.autoCancelPendingPipelines = autoCancelPendingPipelines;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder ciConfigPath(final String ciConfigPath) {
        this.ciConfigPath = ciConfigPath;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder serviceDeskEnabled(final Boolean serviceDeskEnabled) {
        this.serviceDeskEnabled = serviceDeskEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder issuesEnabled(final Boolean issuesEnabled) {
        this.issuesEnabled = issuesEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder mergeRequestsEnabled(final Boolean mergeRequestsEnabled) {
        this.mergeRequestsEnabled = mergeRequestsEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder wikiEnabled(final Boolean wikiEnabled) {
        this.wikiEnabled = wikiEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder jobsEnabled(final Boolean jobsEnabled) {
        this.jobsEnabled = jobsEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder snippetsEnabled(final Boolean snippetsEnabled) {
        this.snippetsEnabled = snippetsEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder issuesAccessLevel(final GitLabProjectCreateUserIssuesAccessLevel issuesAccessLevel) {
        this.issuesAccessLevel = issuesAccessLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder repositoryAccessLevel(final GitLabProjectCreateUserRepositoryAccessLevel repositoryAccessLevel) {
        this.repositoryAccessLevel = repositoryAccessLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder mergeRequestsAccessLevel(final GitLabProjectCreateUserMergeRequestsAccessLevel mergeRequestsAccessLevel) {
        this.mergeRequestsAccessLevel = mergeRequestsAccessLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder forkingAccessLevel(final GitLabProjectCreateUserForkingAccessLevel forkingAccessLevel) {
        this.forkingAccessLevel = forkingAccessLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder wikiAccessLevel(final GitLabProjectCreateUserWikiAccessLevel wikiAccessLevel) {
        this.wikiAccessLevel = wikiAccessLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder buildsAccessLevel(final GitLabProjectCreateUserBuildsAccessLevel buildsAccessLevel) {
        this.buildsAccessLevel = buildsAccessLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder snippetsAccessLevel(final GitLabProjectCreateUserSnippetsAccessLevel snippetsAccessLevel) {
        this.snippetsAccessLevel = snippetsAccessLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder packageRegistryAccessLevel(final GitLabProjectCreateUserPackageRegistryAccessLevel packageRegistryAccessLevel) {
        this.packageRegistryAccessLevel = packageRegistryAccessLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder pagesAccessLevel(final GitLabProjectCreateUserPagesAccessLevel pagesAccessLevel) {
        this.pagesAccessLevel = pagesAccessLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder analyticsAccessLevel(final GitLabProjectCreateUserAnalyticsAccessLevel analyticsAccessLevel) {
        this.analyticsAccessLevel = analyticsAccessLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder containerRegistryAccessLevel(final GitLabProjectCreateUserContainerRegistryAccessLevel containerRegistryAccessLevel) {
        this.containerRegistryAccessLevel = containerRegistryAccessLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder securityAndComplianceAccessLevel(final GitLabProjectCreateUserSecurityAndComplianceAccessLevel securityAndComplianceAccessLevel) {
        this.securityAndComplianceAccessLevel = securityAndComplianceAccessLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder releasesAccessLevel(final GitLabProjectCreateUserReleasesAccessLevel releasesAccessLevel) {
        this.releasesAccessLevel = releasesAccessLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder environmentsAccessLevel(final GitLabProjectCreateUserEnvironmentsAccessLevel environmentsAccessLevel) {
        this.environmentsAccessLevel = environmentsAccessLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder featureFlagsAccessLevel(final GitLabProjectCreateUserFeatureFlagsAccessLevel featureFlagsAccessLevel) {
        this.featureFlagsAccessLevel = featureFlagsAccessLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder infrastructureAccessLevel(final GitLabProjectCreateUserInfrastructureAccessLevel infrastructureAccessLevel) {
        this.infrastructureAccessLevel = infrastructureAccessLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder monitorAccessLevel(final GitLabProjectCreateUserMonitorAccessLevel monitorAccessLevel) {
        this.monitorAccessLevel = monitorAccessLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder modelExperimentsAccessLevel(final GitLabProjectCreateUserModelExperimentsAccessLevel modelExperimentsAccessLevel) {
        this.modelExperimentsAccessLevel = modelExperimentsAccessLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder modelRegistryAccessLevel(final GitLabProjectCreateUserModelRegistryAccessLevel modelRegistryAccessLevel) {
        this.modelRegistryAccessLevel = modelRegistryAccessLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder emailsDisabled(final Boolean emailsDisabled) {
        this.emailsDisabled = emailsDisabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder emailsEnabled(final Boolean emailsEnabled) {
        this.emailsEnabled = emailsEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder showDefaultAwardEmojis(final Boolean showDefaultAwardEmojis) {
        this.showDefaultAwardEmojis = showDefaultAwardEmojis;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder showDiffPreviewInEmail(final Boolean showDiffPreviewInEmail) {
        this.showDiffPreviewInEmail = showDiffPreviewInEmail;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder warnAboutPotentiallyUnwantedCharacters(final Boolean warnAboutPotentiallyUnwantedCharacters) {
        this.warnAboutPotentiallyUnwantedCharacters = warnAboutPotentiallyUnwantedCharacters;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder enforceAuthChecksOnUploads(final Boolean enforceAuthChecksOnUploads) {
        this.enforceAuthChecksOnUploads = enforceAuthChecksOnUploads;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder sharedRunnersEnabled(final Boolean sharedRunnersEnabled) {
        this.sharedRunnersEnabled = sharedRunnersEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder groupRunnersEnabled(final Boolean groupRunnersEnabled) {
        this.groupRunnersEnabled = groupRunnersEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder resourceGroupDefaultProcessMode(final GitLabProjectCreateUserResourceGroupDefaultProcessMode resourceGroupDefaultProcessMode) {
        this.resourceGroupDefaultProcessMode = resourceGroupDefaultProcessMode;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder resolveOutdatedDiffDiscussions(final Boolean resolveOutdatedDiffDiscussions) {
        this.resolveOutdatedDiffDiscussions = resolveOutdatedDiffDiscussions;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder removeSourceBranchAfterMerge(final Boolean removeSourceBranchAfterMerge) {
        this.removeSourceBranchAfterMerge = removeSourceBranchAfterMerge;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder packagesEnabled(final Boolean packagesEnabled) {
        this.packagesEnabled = packagesEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder containerRegistryEnabled(final Boolean containerRegistryEnabled) {
        this.containerRegistryEnabled = containerRegistryEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder containerExpirationPolicyAttributes(final GitLabProjectCreateUserContainerExpirationPolicyAttributes containerExpirationPolicyAttributes) {
        this.containerExpirationPolicyAttributes = containerExpirationPolicyAttributes;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder lfsEnabled(final Boolean lfsEnabled) {
        this.lfsEnabled = lfsEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder visibility(final GitLabProjectCreateUserVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder publicBuilds(final Boolean publicBuilds) {
        this.publicBuilds = publicBuilds;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder publicJobs(final Boolean publicJobs) {
        this.publicJobs = publicJobs;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder requestAccessEnabled(final Boolean requestAccessEnabled) {
        this.requestAccessEnabled = requestAccessEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder onlyAllowMergeIfPipelineSucceeds(final Boolean onlyAllowMergeIfPipelineSucceeds) {
        this.onlyAllowMergeIfPipelineSucceeds = onlyAllowMergeIfPipelineSucceeds;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder allowMergeOnSkippedPipeline(final Boolean allowMergeOnSkippedPipeline) {
        this.allowMergeOnSkippedPipeline = allowMergeOnSkippedPipeline;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder onlyAllowMergeIfAllDiscussionsAreResolved(final Boolean onlyAllowMergeIfAllDiscussionsAreResolved) {
        this.onlyAllowMergeIfAllDiscussionsAreResolved = onlyAllowMergeIfAllDiscussionsAreResolved;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder printingMergeRequestLinkEnabled(final Boolean printingMergeRequestLinkEnabled) {
        this.printingMergeRequestLinkEnabled = printingMergeRequestLinkEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder mergeMethod(final GitLabProjectCreateUserMergeMethod mergeMethod) {
        this.mergeMethod = mergeMethod;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder suggestionCommitMessage(final String suggestionCommitMessage) {
        this.suggestionCommitMessage = suggestionCommitMessage;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder mergeCommitTemplate(final String mergeCommitTemplate) {
        this.mergeCommitTemplate = mergeCommitTemplate;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder squashCommitTemplate(final String squashCommitTemplate) {
        this.squashCommitTemplate = squashCommitTemplate;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder issueBranchTemplate(final String issueBranchTemplate) {
        this.issueBranchTemplate = issueBranchTemplate;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder autoDevopsEnabled(final Boolean autoDevopsEnabled) {
        this.autoDevopsEnabled = autoDevopsEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder autoDevopsDeployStrategy(final GitLabProjectCreateUserAutoDevopsDeployStrategy autoDevopsDeployStrategy) {
        this.autoDevopsDeployStrategy = autoDevopsDeployStrategy;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder autocloseReferencedIssues(final Boolean autocloseReferencedIssues) {
        this.autocloseReferencedIssues = autocloseReferencedIssues;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder squashOption(final GitLabProjectCreateUserSquashOption squashOption) {
        this.squashOption = squashOption;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder mrDefaultTargetSelf(final Boolean mrDefaultTargetSelf) {
        this.mrDefaultTargetSelf = mrDefaultTargetSelf;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder mrDefaultTitleTemplate(final String mrDefaultTitleTemplate) {
        this.mrDefaultTitleTemplate = mrDefaultTitleTemplate;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder cicdCatalogEnabled(final Boolean cicdCatalogEnabled) {
        this.cicdCatalogEnabled = cicdCatalogEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder onlyAllowMergeIfAllStatusChecksPassed(final Boolean onlyAllowMergeIfAllStatusChecksPassed) {
        this.onlyAllowMergeIfAllStatusChecksPassed = onlyAllowMergeIfAllStatusChecksPassed;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder approvalsBeforeMerge(final Integer approvalsBeforeMerge) {
        this.approvalsBeforeMerge = approvalsBeforeMerge;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder mirror(final Boolean mirror) {
        this.mirror = mirror;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder mirrorTriggerBuilds(final Boolean mirrorTriggerBuilds) {
        this.mirrorTriggerBuilds = mirrorTriggerBuilds;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder externalAuthorizationClassificationLabel(final String externalAuthorizationClassificationLabel) {
        this.externalAuthorizationClassificationLabel = externalAuthorizationClassificationLabel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder requirementsAccessLevel(final GitLabProjectCreateUserRequirementsAccessLevel requirementsAccessLevel) {
        this.requirementsAccessLevel = requirementsAccessLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder preventMergeWithoutJiraIssue(final Boolean preventMergeWithoutJiraIssue) {
        this.preventMergeWithoutJiraIssue = preventMergeWithoutJiraIssue;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder autoDuoCodeReviewEnabled(final Boolean autoDuoCodeReviewEnabled) {
        this.autoDuoCodeReviewEnabled = autoDuoCodeReviewEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder duoCodeReviewDecisionsEnabled(final Boolean duoCodeReviewDecisionsEnabled) {
        this.duoCodeReviewDecisionsEnabled = duoCodeReviewDecisionsEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder duoCodeReviewLevelAllowed(final Boolean duoCodeReviewLevelAllowed) {
        this.duoCodeReviewLevelAllowed = duoCodeReviewLevelAllowed;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder duoCodeReviewDefaultLevel(final GitLabProjectCreateUserDuoCodeReviewDefaultLevel duoCodeReviewDefaultLevel) {
        this.duoCodeReviewDefaultLevel = duoCodeReviewDefaultLevel;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder duoRemoteFlowsEnabled(final Boolean duoRemoteFlowsEnabled) {
        this.duoRemoteFlowsEnabled = duoRemoteFlowsEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder duoSastFpDetectionEnabled(final Boolean duoSastFpDetectionEnabled) {
        this.duoSastFpDetectionEnabled = duoSastFpDetectionEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder duoSecretDetectionFpEnabled(final Boolean duoSecretDetectionFpEnabled) {
        this.duoSecretDetectionFpEnabled = duoSecretDetectionFpEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder duoDependencyBumpBreakingChangesEnabled(final Boolean duoDependencyBumpBreakingChangesEnabled) {
        this.duoDependencyBumpBreakingChangesEnabled = duoDependencyBumpBreakingChangesEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder duoSastVrWorkflowEnabled(final Boolean duoSastVrWorkflowEnabled) {
        this.duoSastVrWorkflowEnabled = duoSastVrWorkflowEnabled;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder sppRepositoryPipelineAccess(final Boolean sppRepositoryPipelineAccess) {
        this.sppRepositoryPipelineAccess = sppRepositoryPipelineAccess;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder mergeRequestTitleRegex(final String mergeRequestTitleRegex) {
        this.mergeRequestTitleRegex = mergeRequestTitleRegex;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder mergeRequestTitleRegexDescription(final String mergeRequestTitleRegexDescription) {
        this.mergeRequestTitleRegexDescription = mergeRequestTitleRegexDescription;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder repositoryObjectFormat(final GitLabProjectCreateUserRepositoryObjectFormat repositoryObjectFormat) {
        this.repositoryObjectFormat = repositoryObjectFormat;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder initializeWithReadme(final Boolean initializeWithReadme) {
        this.initializeWithReadme = initializeWithReadme;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder useCustomTemplate(final Boolean useCustomTemplate) {
        this.useCustomTemplate = useCustomTemplate;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder groupWithProjectTemplatesId(final Long groupWithProjectTemplatesId) {
        this.groupWithProjectTemplatesId = groupWithProjectTemplatesId;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder namespaceId(final Long namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder importUrl(final String importUrl) {
        this.importUrl = importUrl;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder templateName(final String templateName) {
        this.templateName = templateName;
        return this;
    }

    public GitLabProjectCreateUserPayloadBuilder templateProjectId(final Long templateProjectId) {
        this.templateProjectId = templateProjectId;
        return this;
    }

    public GitLabProjectCreateUserPayload build() {
        return new GitLabProjectCreateUserPayload(name, path, defaultBranch, description, buildGitStrategy, buildTimeout, autoCancelPendingPipelines, ciConfigPath, serviceDeskEnabled, issuesEnabled, mergeRequestsEnabled, wikiEnabled, jobsEnabled, snippetsEnabled, issuesAccessLevel, repositoryAccessLevel, mergeRequestsAccessLevel, forkingAccessLevel, wikiAccessLevel, buildsAccessLevel, snippetsAccessLevel, packageRegistryAccessLevel, pagesAccessLevel, analyticsAccessLevel, containerRegistryAccessLevel, securityAndComplianceAccessLevel, releasesAccessLevel, environmentsAccessLevel, featureFlagsAccessLevel, infrastructureAccessLevel, monitorAccessLevel, modelExperimentsAccessLevel, modelRegistryAccessLevel, emailsDisabled, emailsEnabled, showDefaultAwardEmojis, showDiffPreviewInEmail, warnAboutPotentiallyUnwantedCharacters, enforceAuthChecksOnUploads, sharedRunnersEnabled, groupRunnersEnabled, resourceGroupDefaultProcessMode, resolveOutdatedDiffDiscussions, removeSourceBranchAfterMerge, packagesEnabled, containerRegistryEnabled, containerExpirationPolicyAttributes, lfsEnabled, visibility, publicBuilds, publicJobs, requestAccessEnabled, onlyAllowMergeIfPipelineSucceeds, allowMergeOnSkippedPipeline, onlyAllowMergeIfAllDiscussionsAreResolved, tagList, topics, printingMergeRequestLinkEnabled, mergeMethod, suggestionCommitMessage, mergeCommitTemplate, squashCommitTemplate, issueBranchTemplate, autoDevopsEnabled, autoDevopsDeployStrategy, autocloseReferencedIssues, repositoryStorage, squashOption, mrDefaultTargetSelf, mrDefaultTitleTemplate, cicdCatalogEnabled, onlyAllowMergeIfAllStatusChecksPassed, approvalsBeforeMerge, mirror, mirrorTriggerBuilds, externalAuthorizationClassificationLabel, requirementsAccessLevel, preventMergeWithoutJiraIssue, autoDuoCodeReviewEnabled, duoCodeReviewDecisionsEnabled, duoCodeReviewLevelAllowed, duoCodeReviewDefaultLevel, duoRemoteFlowsEnabled, duoSastFpDetectionEnabled, duoSecretDetectionFpEnabled, duoDependencyBumpBreakingChangesEnabled, duoSastVrWorkflowEnabled, sppRepositoryPipelineAccess, mergeRequestTitleRegex, mergeRequestTitleRegexDescription, repositoryObjectFormat, initializeWithReadme, useCustomTemplate, groupWithProjectTemplatesId, namespaceId, importUrl, templateName, templateProjectId);
    }
}
