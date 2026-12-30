package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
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

@Generated
public final class GitLabProjectWithAccessAndCatalogBuilder {

    private Long id;
    private String description;
    private String name;
    private String nameWithNamespace;
    private String path;
    private String pathWithNamespace;
    private Instant createdAt;
    private String defaultBranch;
    private List<String> tagList;
    private List<String> topics;
    private String sshUrlToRepo;
    private String httpUrlToRepo;
    private String webUrl;
    private String readmeUrl;
    private Integer forksCount;
    private String licenseUrl;
    private GitLabLicenseBasic license;
    private String avatarUrl;
    private Integer starCount;
    private Instant lastActivityAt;
    private GitLabVisibility visibility;
    private GitLabNamespaceBasic namespace;
    private List<GitLabCustomAttribute> customAttributes;
    private String repositoryStorage;
    private GitLabBasicProjectDetails forkedFromProject;
    private String containerRegistryImagePrefix;
    private GitLabProjectWithAccessAndCatalogLinks links;
    private LocalDate markedForDeletionAt;
    private LocalDate markedForDeletionOn;
    private Boolean packagesEnabled;
    private Boolean emptyRepo;
    private Boolean archived;
    private GitLabUserBasic owner;
    private Boolean resolveOutdatedDiffDiscussions;
    private GitLabContainerExpirationPolicy containerExpirationPolicy;
    private String repositoryObjectFormat;
    private Boolean issuesEnabled;
    private Boolean mergeRequestsEnabled;
    private Boolean wikiEnabled;
    private Boolean jobsEnabled;
    private Boolean snippetsEnabled;
    private Boolean containerRegistryEnabled;
    private Boolean serviceDeskEnabled;
    private String serviceDeskAddress;
    private Boolean canCreateMergeRequestIn;
    private String issuesAccessLevel;
    private String repositoryAccessLevel;
    private String mergeRequestsAccessLevel;
    private String forkingAccessLevel;
    private String wikiAccessLevel;
    private String buildsAccessLevel;
    private String snippetsAccessLevel;
    private String pagesAccessLevel;
    private String analyticsAccessLevel;
    private String containerRegistryAccessLevel;
    private String securityAndComplianceAccessLevel;
    private String releasesAccessLevel;
    private String environmentsAccessLevel;
    private String featureFlagsAccessLevel;
    private String infrastructureAccessLevel;
    private String monitorAccessLevel;
    private String modelExperimentsAccessLevel;
    private String modelRegistryAccessLevel;
    private String packageRegistryAccessLevel;
    private Boolean emailsDisabled;
    private Boolean emailsEnabled;
    private Boolean showDiffPreviewInEmail;
    private Boolean sharedRunnersEnabled;
    private Boolean lfsEnabled;
    private Long creatorId;
    private Boolean mrDefaultTargetSelf;
    private String importUrl;
    private String importType;
    private String importStatus;
    private String importError;
    private Integer openIssuesCount;
    private String descriptionHtml;
    private Instant updatedAt;
    private Integer ciDefaultGitDepth;
    private Integer ciDeletePipelinesInSeconds;
    private Boolean ciForwardDeploymentEnabled;
    private Boolean ciForwardDeploymentRollbackAllowed;
    private Boolean ciJobTokenScopeEnabled;
    private Boolean ciSeparatedCaches;
    private Boolean ciAllowForkPipelinesToRunInParentProject;
    private List<String> ciIdTokenSubClaimComponents;
    private String buildGitStrategy;
    private Boolean keepLatestArtifact;
    private Boolean restrictUserDefinedVariables;
    private String ciPipelineVariablesMinimumOverrideRole;
    private Integer runnerTokenExpirationInterval;
    private Boolean groupRunnersEnabled;
    private String resourceGroupDefaultProcessMode;
    private String autoCancelPendingPipelines;
    private Integer buildTimeout;
    private Boolean autoDevopsEnabled;
    private String autoDevopsDeployStrategy;
    private Boolean ciPushRepositoryForJobTokenAllowed;
    private Boolean protectMergeRequestPipelines;
    private Boolean ciDisplayPipelineVariables;
    private Boolean ciSkipBranchPipelinesForMrs;
    private String runnersToken;
    private String ciConfigPath;
    private Boolean publicJobs;
    private List<Map<String, Object>> sharedWithGroups;
    private Boolean onlyAllowMergeIfPipelineSucceeds;
    private Boolean allowMergeOnSkippedPipeline;
    private Boolean requestAccessEnabled;
    private Boolean onlyAllowMergeIfAllDiscussionsAreResolved;
    private Boolean removeSourceBranchAfterMerge;
    private Boolean printingMergeRequestLinkEnabled;
    private String mergeMethod;
    private String squashOption;
    private Boolean automaticRebaseEnabled;
    private Boolean enforceAuthChecksOnUploads;
    private String suggestionCommitMessage;
    private String mergeCommitTemplate;
    private String squashCommitTemplate;
    private String mrDefaultTitleTemplate;
    private String issueBranchTemplate;
    private GitLabProjectStatistics statistics;
    private Boolean warnAboutPotentiallyUnwantedCharacters;
    private Boolean autocloseReferencedIssues;
    private Long maxArtifactsSize;
    private Integer approvalsBeforeMerge;
    private Boolean mirror;
    private Long mirrorUserId;
    private Boolean mirrorTriggerBuilds;
    private Boolean onlyMirrorProtectedBranches;
    private Boolean mirrorOverwritesDivergedBranches;
    private String externalAuthorizationClassificationLabel;
    private Boolean requirementsEnabled;
    private String requirementsAccessLevel;
    private Boolean securityAndComplianceEnabled;
    private Boolean secretPushProtectionEnabled;
    private Boolean preReceiveSecretDetectionEnabled;
    private List<String> complianceFrameworks;
    private String issuesTemplate;
    private String mergeRequestsTemplate;
    private String ciRestrictPipelineCancellationRole;
    private Boolean mergePipelinesEnabled;
    private Boolean mergeTrainsEnabled;
    private Boolean mergeTrainsSkipTrainAllowed;
    private String mergeTrainEnforcement;
    private Integer maxPipelinesPerMergeTrain;
    private Boolean onlyAllowMergeIfAllStatusChecksPassed;
    private Boolean allowPipelineTriggerApproveDeployment;
    private Boolean preventMergeWithoutJiraIssue;
    private Boolean autoDuoCodeReviewEnabled;
    private Boolean duoCodeReviewDecisionsEnabled;
    private Boolean duoCodeReviewLevelAllowed;
    private String duoCodeReviewDefaultLevel;
    private String reviewerAssignmentStrategy;
    private Boolean duoRemoteFlowsEnabled;
    private Boolean duoFoundationalFlowsEnabled;
    private Boolean duoScheduledAutomationsEnabled;
    private Boolean duoSastFpDetectionEnabled;
    private Boolean duoSecretDetectionFpEnabled;
    private Boolean duoDependencyBumpBreakingChangesEnabled;
    private Boolean duoSastVrWorkflowEnabled;
    private Boolean webBasedCommitSigningEnabled;
    private Boolean sppRepositoryPipelineAccess;
    private Boolean securityPolicyPipelineMustSucceed;
    private String mergeRequestTitleRegex;
    private String mergeRequestTitleRegexDescription;
    private GitLabProjectWithAccessAndCatalogPermissions permissions;
    private Boolean cicdCatalogEnabled;
    private Boolean aiGovernanceEnabled;
    private Boolean aiGovernanceExternalAgentsEnabled;

    private GitLabProjectWithAccessAndCatalogBuilder() {}

    public static GitLabProjectWithAccessAndCatalogBuilder builder() {
        return new GitLabProjectWithAccessAndCatalogBuilder();
    }

    public static GitLabProjectWithAccessAndCatalogBuilder builder(final GitLabProjectWithAccessAndCatalog from) {
        return new GitLabProjectWithAccessAndCatalogBuilder()
                .id(from.id())
                .description(from.description())
                .name(from.name())
                .nameWithNamespace(from.nameWithNamespace())
                .path(from.path())
                .pathWithNamespace(from.pathWithNamespace())
                .createdAt(from.createdAt())
                .defaultBranch(from.defaultBranch())
                .tagList(from.tagList())
                .topics(from.topics())
                .sshUrlToRepo(from.sshUrlToRepo())
                .httpUrlToRepo(from.httpUrlToRepo())
                .webUrl(from.webUrl())
                .readmeUrl(from.readmeUrl())
                .forksCount(from.forksCount())
                .licenseUrl(from.licenseUrl())
                .license(from.license())
                .avatarUrl(from.avatarUrl())
                .starCount(from.starCount())
                .lastActivityAt(from.lastActivityAt())
                .visibility(from.visibility())
                .namespace(from.namespace())
                .customAttributes(from.customAttributes())
                .repositoryStorage(from.repositoryStorage())
                .forkedFromProject(from.forkedFromProject())
                .containerRegistryImagePrefix(from.containerRegistryImagePrefix())
                .links(from.links())
                .markedForDeletionAt(from.markedForDeletionAt())
                .markedForDeletionOn(from.markedForDeletionOn())
                .packagesEnabled(from.packagesEnabled())
                .emptyRepo(from.emptyRepo())
                .archived(from.archived())
                .owner(from.owner())
                .resolveOutdatedDiffDiscussions(from.resolveOutdatedDiffDiscussions())
                .containerExpirationPolicy(from.containerExpirationPolicy())
                .repositoryObjectFormat(from.repositoryObjectFormat())
                .issuesEnabled(from.issuesEnabled())
                .mergeRequestsEnabled(from.mergeRequestsEnabled())
                .wikiEnabled(from.wikiEnabled())
                .jobsEnabled(from.jobsEnabled())
                .snippetsEnabled(from.snippetsEnabled())
                .containerRegistryEnabled(from.containerRegistryEnabled())
                .serviceDeskEnabled(from.serviceDeskEnabled())
                .serviceDeskAddress(from.serviceDeskAddress())
                .canCreateMergeRequestIn(from.canCreateMergeRequestIn())
                .issuesAccessLevel(from.issuesAccessLevel())
                .repositoryAccessLevel(from.repositoryAccessLevel())
                .mergeRequestsAccessLevel(from.mergeRequestsAccessLevel())
                .forkingAccessLevel(from.forkingAccessLevel())
                .wikiAccessLevel(from.wikiAccessLevel())
                .buildsAccessLevel(from.buildsAccessLevel())
                .snippetsAccessLevel(from.snippetsAccessLevel())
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
                .packageRegistryAccessLevel(from.packageRegistryAccessLevel())
                .emailsDisabled(from.emailsDisabled())
                .emailsEnabled(from.emailsEnabled())
                .showDiffPreviewInEmail(from.showDiffPreviewInEmail())
                .sharedRunnersEnabled(from.sharedRunnersEnabled())
                .lfsEnabled(from.lfsEnabled())
                .creatorId(from.creatorId())
                .mrDefaultTargetSelf(from.mrDefaultTargetSelf())
                .importUrl(from.importUrl())
                .importType(from.importType())
                .importStatus(from.importStatus())
                .importError(from.importError())
                .openIssuesCount(from.openIssuesCount())
                .descriptionHtml(from.descriptionHtml())
                .updatedAt(from.updatedAt())
                .ciDefaultGitDepth(from.ciDefaultGitDepth())
                .ciDeletePipelinesInSeconds(from.ciDeletePipelinesInSeconds())
                .ciForwardDeploymentEnabled(from.ciForwardDeploymentEnabled())
                .ciForwardDeploymentRollbackAllowed(from.ciForwardDeploymentRollbackAllowed())
                .ciJobTokenScopeEnabled(from.ciJobTokenScopeEnabled())
                .ciSeparatedCaches(from.ciSeparatedCaches())
                .ciAllowForkPipelinesToRunInParentProject(from.ciAllowForkPipelinesToRunInParentProject())
                .ciIdTokenSubClaimComponents(from.ciIdTokenSubClaimComponents())
                .buildGitStrategy(from.buildGitStrategy())
                .keepLatestArtifact(from.keepLatestArtifact())
                .restrictUserDefinedVariables(from.restrictUserDefinedVariables())
                .ciPipelineVariablesMinimumOverrideRole(from.ciPipelineVariablesMinimumOverrideRole())
                .runnerTokenExpirationInterval(from.runnerTokenExpirationInterval())
                .groupRunnersEnabled(from.groupRunnersEnabled())
                .resourceGroupDefaultProcessMode(from.resourceGroupDefaultProcessMode())
                .autoCancelPendingPipelines(from.autoCancelPendingPipelines())
                .buildTimeout(from.buildTimeout())
                .autoDevopsEnabled(from.autoDevopsEnabled())
                .autoDevopsDeployStrategy(from.autoDevopsDeployStrategy())
                .ciPushRepositoryForJobTokenAllowed(from.ciPushRepositoryForJobTokenAllowed())
                .protectMergeRequestPipelines(from.protectMergeRequestPipelines())
                .ciDisplayPipelineVariables(from.ciDisplayPipelineVariables())
                .ciSkipBranchPipelinesForMrs(from.ciSkipBranchPipelinesForMrs())
                .runnersToken(from.runnersToken())
                .ciConfigPath(from.ciConfigPath())
                .publicJobs(from.publicJobs())
                .sharedWithGroups(from.sharedWithGroups())
                .onlyAllowMergeIfPipelineSucceeds(from.onlyAllowMergeIfPipelineSucceeds())
                .allowMergeOnSkippedPipeline(from.allowMergeOnSkippedPipeline())
                .requestAccessEnabled(from.requestAccessEnabled())
                .onlyAllowMergeIfAllDiscussionsAreResolved(from.onlyAllowMergeIfAllDiscussionsAreResolved())
                .removeSourceBranchAfterMerge(from.removeSourceBranchAfterMerge())
                .printingMergeRequestLinkEnabled(from.printingMergeRequestLinkEnabled())
                .mergeMethod(from.mergeMethod())
                .squashOption(from.squashOption())
                .automaticRebaseEnabled(from.automaticRebaseEnabled())
                .enforceAuthChecksOnUploads(from.enforceAuthChecksOnUploads())
                .suggestionCommitMessage(from.suggestionCommitMessage())
                .mergeCommitTemplate(from.mergeCommitTemplate())
                .squashCommitTemplate(from.squashCommitTemplate())
                .mrDefaultTitleTemplate(from.mrDefaultTitleTemplate())
                .issueBranchTemplate(from.issueBranchTemplate())
                .statistics(from.statistics())
                .warnAboutPotentiallyUnwantedCharacters(from.warnAboutPotentiallyUnwantedCharacters())
                .autocloseReferencedIssues(from.autocloseReferencedIssues())
                .maxArtifactsSize(from.maxArtifactsSize())
                .approvalsBeforeMerge(from.approvalsBeforeMerge())
                .mirror(from.mirror())
                .mirrorUserId(from.mirrorUserId())
                .mirrorTriggerBuilds(from.mirrorTriggerBuilds())
                .onlyMirrorProtectedBranches(from.onlyMirrorProtectedBranches())
                .mirrorOverwritesDivergedBranches(from.mirrorOverwritesDivergedBranches())
                .externalAuthorizationClassificationLabel(from.externalAuthorizationClassificationLabel())
                .requirementsEnabled(from.requirementsEnabled())
                .requirementsAccessLevel(from.requirementsAccessLevel())
                .securityAndComplianceEnabled(from.securityAndComplianceEnabled())
                .secretPushProtectionEnabled(from.secretPushProtectionEnabled())
                .preReceiveSecretDetectionEnabled(from.preReceiveSecretDetectionEnabled())
                .complianceFrameworks(from.complianceFrameworks())
                .issuesTemplate(from.issuesTemplate())
                .mergeRequestsTemplate(from.mergeRequestsTemplate())
                .ciRestrictPipelineCancellationRole(from.ciRestrictPipelineCancellationRole())
                .mergePipelinesEnabled(from.mergePipelinesEnabled())
                .mergeTrainsEnabled(from.mergeTrainsEnabled())
                .mergeTrainsSkipTrainAllowed(from.mergeTrainsSkipTrainAllowed())
                .mergeTrainEnforcement(from.mergeTrainEnforcement())
                .maxPipelinesPerMergeTrain(from.maxPipelinesPerMergeTrain())
                .onlyAllowMergeIfAllStatusChecksPassed(from.onlyAllowMergeIfAllStatusChecksPassed())
                .allowPipelineTriggerApproveDeployment(from.allowPipelineTriggerApproveDeployment())
                .preventMergeWithoutJiraIssue(from.preventMergeWithoutJiraIssue())
                .autoDuoCodeReviewEnabled(from.autoDuoCodeReviewEnabled())
                .duoCodeReviewDecisionsEnabled(from.duoCodeReviewDecisionsEnabled())
                .duoCodeReviewLevelAllowed(from.duoCodeReviewLevelAllowed())
                .duoCodeReviewDefaultLevel(from.duoCodeReviewDefaultLevel())
                .reviewerAssignmentStrategy(from.reviewerAssignmentStrategy())
                .duoRemoteFlowsEnabled(from.duoRemoteFlowsEnabled())
                .duoFoundationalFlowsEnabled(from.duoFoundationalFlowsEnabled())
                .duoScheduledAutomationsEnabled(from.duoScheduledAutomationsEnabled())
                .duoSastFpDetectionEnabled(from.duoSastFpDetectionEnabled())
                .duoSecretDetectionFpEnabled(from.duoSecretDetectionFpEnabled())
                .duoDependencyBumpBreakingChangesEnabled(from.duoDependencyBumpBreakingChangesEnabled())
                .duoSastVrWorkflowEnabled(from.duoSastVrWorkflowEnabled())
                .webBasedCommitSigningEnabled(from.webBasedCommitSigningEnabled())
                .sppRepositoryPipelineAccess(from.sppRepositoryPipelineAccess())
                .securityPolicyPipelineMustSucceed(from.securityPolicyPipelineMustSucceed())
                .mergeRequestTitleRegex(from.mergeRequestTitleRegex())
                .mergeRequestTitleRegexDescription(from.mergeRequestTitleRegexDescription())
                .permissions(from.permissions())
                .cicdCatalogEnabled(from.cicdCatalogEnabled())
                .aiGovernanceEnabled(from.aiGovernanceEnabled())
                .aiGovernanceExternalAgentsEnabled(from.aiGovernanceExternalAgentsEnabled());
    }

    public GitLabProjectWithAccessAndCatalogBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder nameWithNamespace(final String nameWithNamespace) {
        this.nameWithNamespace = nameWithNamespace;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder pathWithNamespace(final String pathWithNamespace) {
        this.pathWithNamespace = pathWithNamespace;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder sshUrlToRepo(final String sshUrlToRepo) {
        this.sshUrlToRepo = sshUrlToRepo;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder httpUrlToRepo(final String httpUrlToRepo) {
        this.httpUrlToRepo = httpUrlToRepo;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder readmeUrl(final String readmeUrl) {
        this.readmeUrl = readmeUrl;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder forksCount(final Integer forksCount) {
        this.forksCount = forksCount;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder licenseUrl(final String licenseUrl) {
        this.licenseUrl = licenseUrl;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder license(final GitLabLicenseBasic license) {
        this.license = license;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder starCount(final Integer starCount) {
        this.starCount = starCount;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder lastActivityAt(final Instant lastActivityAt) {
        this.lastActivityAt = lastActivityAt;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder namespace(final GitLabNamespaceBasic namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder customAttributes(final List<GitLabCustomAttribute> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder forkedFromProject(final GitLabBasicProjectDetails forkedFromProject) {
        this.forkedFromProject = forkedFromProject;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder containerRegistryImagePrefix(final String containerRegistryImagePrefix) {
        this.containerRegistryImagePrefix = containerRegistryImagePrefix;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder links(final GitLabProjectWithAccessAndCatalogLinks links) {
        this.links = links;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder markedForDeletionAt(final LocalDate markedForDeletionAt) {
        this.markedForDeletionAt = markedForDeletionAt;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder markedForDeletionOn(final LocalDate markedForDeletionOn) {
        this.markedForDeletionOn = markedForDeletionOn;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder packagesEnabled(final Boolean packagesEnabled) {
        this.packagesEnabled = packagesEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder emptyRepo(final Boolean emptyRepo) {
        this.emptyRepo = emptyRepo;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder owner(final GitLabUserBasic owner) {
        this.owner = owner;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder resolveOutdatedDiffDiscussions(final Boolean resolveOutdatedDiffDiscussions) {
        this.resolveOutdatedDiffDiscussions = resolveOutdatedDiffDiscussions;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder containerExpirationPolicy(final GitLabContainerExpirationPolicy containerExpirationPolicy) {
        this.containerExpirationPolicy = containerExpirationPolicy;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder repositoryObjectFormat(final String repositoryObjectFormat) {
        this.repositoryObjectFormat = repositoryObjectFormat;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder issuesEnabled(final Boolean issuesEnabled) {
        this.issuesEnabled = issuesEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder mergeRequestsEnabled(final Boolean mergeRequestsEnabled) {
        this.mergeRequestsEnabled = mergeRequestsEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder wikiEnabled(final Boolean wikiEnabled) {
        this.wikiEnabled = wikiEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder jobsEnabled(final Boolean jobsEnabled) {
        this.jobsEnabled = jobsEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder snippetsEnabled(final Boolean snippetsEnabled) {
        this.snippetsEnabled = snippetsEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder containerRegistryEnabled(final Boolean containerRegistryEnabled) {
        this.containerRegistryEnabled = containerRegistryEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder serviceDeskEnabled(final Boolean serviceDeskEnabled) {
        this.serviceDeskEnabled = serviceDeskEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder serviceDeskAddress(final String serviceDeskAddress) {
        this.serviceDeskAddress = serviceDeskAddress;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder canCreateMergeRequestIn(final Boolean canCreateMergeRequestIn) {
        this.canCreateMergeRequestIn = canCreateMergeRequestIn;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder issuesAccessLevel(final String issuesAccessLevel) {
        this.issuesAccessLevel = issuesAccessLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder repositoryAccessLevel(final String repositoryAccessLevel) {
        this.repositoryAccessLevel = repositoryAccessLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder mergeRequestsAccessLevel(final String mergeRequestsAccessLevel) {
        this.mergeRequestsAccessLevel = mergeRequestsAccessLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder forkingAccessLevel(final String forkingAccessLevel) {
        this.forkingAccessLevel = forkingAccessLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder wikiAccessLevel(final String wikiAccessLevel) {
        this.wikiAccessLevel = wikiAccessLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder buildsAccessLevel(final String buildsAccessLevel) {
        this.buildsAccessLevel = buildsAccessLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder snippetsAccessLevel(final String snippetsAccessLevel) {
        this.snippetsAccessLevel = snippetsAccessLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder pagesAccessLevel(final String pagesAccessLevel) {
        this.pagesAccessLevel = pagesAccessLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder analyticsAccessLevel(final String analyticsAccessLevel) {
        this.analyticsAccessLevel = analyticsAccessLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder containerRegistryAccessLevel(final String containerRegistryAccessLevel) {
        this.containerRegistryAccessLevel = containerRegistryAccessLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder securityAndComplianceAccessLevel(final String securityAndComplianceAccessLevel) {
        this.securityAndComplianceAccessLevel = securityAndComplianceAccessLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder releasesAccessLevel(final String releasesAccessLevel) {
        this.releasesAccessLevel = releasesAccessLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder environmentsAccessLevel(final String environmentsAccessLevel) {
        this.environmentsAccessLevel = environmentsAccessLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder featureFlagsAccessLevel(final String featureFlagsAccessLevel) {
        this.featureFlagsAccessLevel = featureFlagsAccessLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder infrastructureAccessLevel(final String infrastructureAccessLevel) {
        this.infrastructureAccessLevel = infrastructureAccessLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder monitorAccessLevel(final String monitorAccessLevel) {
        this.monitorAccessLevel = monitorAccessLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder modelExperimentsAccessLevel(final String modelExperimentsAccessLevel) {
        this.modelExperimentsAccessLevel = modelExperimentsAccessLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder modelRegistryAccessLevel(final String modelRegistryAccessLevel) {
        this.modelRegistryAccessLevel = modelRegistryAccessLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder packageRegistryAccessLevel(final String packageRegistryAccessLevel) {
        this.packageRegistryAccessLevel = packageRegistryAccessLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder emailsDisabled(final Boolean emailsDisabled) {
        this.emailsDisabled = emailsDisabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder emailsEnabled(final Boolean emailsEnabled) {
        this.emailsEnabled = emailsEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder showDiffPreviewInEmail(final Boolean showDiffPreviewInEmail) {
        this.showDiffPreviewInEmail = showDiffPreviewInEmail;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder sharedRunnersEnabled(final Boolean sharedRunnersEnabled) {
        this.sharedRunnersEnabled = sharedRunnersEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder lfsEnabled(final Boolean lfsEnabled) {
        this.lfsEnabled = lfsEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder creatorId(final Long creatorId) {
        this.creatorId = creatorId;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder mrDefaultTargetSelf(final Boolean mrDefaultTargetSelf) {
        this.mrDefaultTargetSelf = mrDefaultTargetSelf;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder importUrl(final String importUrl) {
        this.importUrl = importUrl;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder importType(final String importType) {
        this.importType = importType;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder importStatus(final String importStatus) {
        this.importStatus = importStatus;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder importError(final String importError) {
        this.importError = importError;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder openIssuesCount(final Integer openIssuesCount) {
        this.openIssuesCount = openIssuesCount;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder descriptionHtml(final String descriptionHtml) {
        this.descriptionHtml = descriptionHtml;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder ciDefaultGitDepth(final Integer ciDefaultGitDepth) {
        this.ciDefaultGitDepth = ciDefaultGitDepth;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder ciDeletePipelinesInSeconds(final Integer ciDeletePipelinesInSeconds) {
        this.ciDeletePipelinesInSeconds = ciDeletePipelinesInSeconds;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder ciForwardDeploymentEnabled(final Boolean ciForwardDeploymentEnabled) {
        this.ciForwardDeploymentEnabled = ciForwardDeploymentEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder ciForwardDeploymentRollbackAllowed(final Boolean ciForwardDeploymentRollbackAllowed) {
        this.ciForwardDeploymentRollbackAllowed = ciForwardDeploymentRollbackAllowed;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder ciJobTokenScopeEnabled(final Boolean ciJobTokenScopeEnabled) {
        this.ciJobTokenScopeEnabled = ciJobTokenScopeEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder ciSeparatedCaches(final Boolean ciSeparatedCaches) {
        this.ciSeparatedCaches = ciSeparatedCaches;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder ciAllowForkPipelinesToRunInParentProject(final Boolean ciAllowForkPipelinesToRunInParentProject) {
        this.ciAllowForkPipelinesToRunInParentProject = ciAllowForkPipelinesToRunInParentProject;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder ciIdTokenSubClaimComponents(final List<String> ciIdTokenSubClaimComponents) {
        this.ciIdTokenSubClaimComponents = ciIdTokenSubClaimComponents;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder buildGitStrategy(final String buildGitStrategy) {
        this.buildGitStrategy = buildGitStrategy;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder keepLatestArtifact(final Boolean keepLatestArtifact) {
        this.keepLatestArtifact = keepLatestArtifact;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder restrictUserDefinedVariables(final Boolean restrictUserDefinedVariables) {
        this.restrictUserDefinedVariables = restrictUserDefinedVariables;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder ciPipelineVariablesMinimumOverrideRole(final String ciPipelineVariablesMinimumOverrideRole) {
        this.ciPipelineVariablesMinimumOverrideRole = ciPipelineVariablesMinimumOverrideRole;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder runnerTokenExpirationInterval(final Integer runnerTokenExpirationInterval) {
        this.runnerTokenExpirationInterval = runnerTokenExpirationInterval;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder groupRunnersEnabled(final Boolean groupRunnersEnabled) {
        this.groupRunnersEnabled = groupRunnersEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder resourceGroupDefaultProcessMode(final String resourceGroupDefaultProcessMode) {
        this.resourceGroupDefaultProcessMode = resourceGroupDefaultProcessMode;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder autoCancelPendingPipelines(final String autoCancelPendingPipelines) {
        this.autoCancelPendingPipelines = autoCancelPendingPipelines;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder buildTimeout(final Integer buildTimeout) {
        this.buildTimeout = buildTimeout;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder autoDevopsEnabled(final Boolean autoDevopsEnabled) {
        this.autoDevopsEnabled = autoDevopsEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder autoDevopsDeployStrategy(final String autoDevopsDeployStrategy) {
        this.autoDevopsDeployStrategy = autoDevopsDeployStrategy;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder ciPushRepositoryForJobTokenAllowed(final Boolean ciPushRepositoryForJobTokenAllowed) {
        this.ciPushRepositoryForJobTokenAllowed = ciPushRepositoryForJobTokenAllowed;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder protectMergeRequestPipelines(final Boolean protectMergeRequestPipelines) {
        this.protectMergeRequestPipelines = protectMergeRequestPipelines;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder ciDisplayPipelineVariables(final Boolean ciDisplayPipelineVariables) {
        this.ciDisplayPipelineVariables = ciDisplayPipelineVariables;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder ciSkipBranchPipelinesForMrs(final Boolean ciSkipBranchPipelinesForMrs) {
        this.ciSkipBranchPipelinesForMrs = ciSkipBranchPipelinesForMrs;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder runnersToken(final String runnersToken) {
        this.runnersToken = runnersToken;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder ciConfigPath(final String ciConfigPath) {
        this.ciConfigPath = ciConfigPath;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder publicJobs(final Boolean publicJobs) {
        this.publicJobs = publicJobs;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder sharedWithGroups(final List<Map<String, Object>> sharedWithGroups) {
        this.sharedWithGroups = sharedWithGroups;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder onlyAllowMergeIfPipelineSucceeds(final Boolean onlyAllowMergeIfPipelineSucceeds) {
        this.onlyAllowMergeIfPipelineSucceeds = onlyAllowMergeIfPipelineSucceeds;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder allowMergeOnSkippedPipeline(final Boolean allowMergeOnSkippedPipeline) {
        this.allowMergeOnSkippedPipeline = allowMergeOnSkippedPipeline;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder requestAccessEnabled(final Boolean requestAccessEnabled) {
        this.requestAccessEnabled = requestAccessEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder onlyAllowMergeIfAllDiscussionsAreResolved(final Boolean onlyAllowMergeIfAllDiscussionsAreResolved) {
        this.onlyAllowMergeIfAllDiscussionsAreResolved = onlyAllowMergeIfAllDiscussionsAreResolved;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder removeSourceBranchAfterMerge(final Boolean removeSourceBranchAfterMerge) {
        this.removeSourceBranchAfterMerge = removeSourceBranchAfterMerge;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder printingMergeRequestLinkEnabled(final Boolean printingMergeRequestLinkEnabled) {
        this.printingMergeRequestLinkEnabled = printingMergeRequestLinkEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder mergeMethod(final String mergeMethod) {
        this.mergeMethod = mergeMethod;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder squashOption(final String squashOption) {
        this.squashOption = squashOption;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder automaticRebaseEnabled(final Boolean automaticRebaseEnabled) {
        this.automaticRebaseEnabled = automaticRebaseEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder enforceAuthChecksOnUploads(final Boolean enforceAuthChecksOnUploads) {
        this.enforceAuthChecksOnUploads = enforceAuthChecksOnUploads;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder suggestionCommitMessage(final String suggestionCommitMessage) {
        this.suggestionCommitMessage = suggestionCommitMessage;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder mergeCommitTemplate(final String mergeCommitTemplate) {
        this.mergeCommitTemplate = mergeCommitTemplate;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder squashCommitTemplate(final String squashCommitTemplate) {
        this.squashCommitTemplate = squashCommitTemplate;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder mrDefaultTitleTemplate(final String mrDefaultTitleTemplate) {
        this.mrDefaultTitleTemplate = mrDefaultTitleTemplate;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder issueBranchTemplate(final String issueBranchTemplate) {
        this.issueBranchTemplate = issueBranchTemplate;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder statistics(final GitLabProjectStatistics statistics) {
        this.statistics = statistics;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder warnAboutPotentiallyUnwantedCharacters(final Boolean warnAboutPotentiallyUnwantedCharacters) {
        this.warnAboutPotentiallyUnwantedCharacters = warnAboutPotentiallyUnwantedCharacters;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder autocloseReferencedIssues(final Boolean autocloseReferencedIssues) {
        this.autocloseReferencedIssues = autocloseReferencedIssues;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder maxArtifactsSize(final Long maxArtifactsSize) {
        this.maxArtifactsSize = maxArtifactsSize;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder approvalsBeforeMerge(final Integer approvalsBeforeMerge) {
        this.approvalsBeforeMerge = approvalsBeforeMerge;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder mirror(final Boolean mirror) {
        this.mirror = mirror;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder mirrorUserId(final Long mirrorUserId) {
        this.mirrorUserId = mirrorUserId;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder mirrorTriggerBuilds(final Boolean mirrorTriggerBuilds) {
        this.mirrorTriggerBuilds = mirrorTriggerBuilds;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder onlyMirrorProtectedBranches(final Boolean onlyMirrorProtectedBranches) {
        this.onlyMirrorProtectedBranches = onlyMirrorProtectedBranches;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder mirrorOverwritesDivergedBranches(final Boolean mirrorOverwritesDivergedBranches) {
        this.mirrorOverwritesDivergedBranches = mirrorOverwritesDivergedBranches;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder externalAuthorizationClassificationLabel(final String externalAuthorizationClassificationLabel) {
        this.externalAuthorizationClassificationLabel = externalAuthorizationClassificationLabel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder requirementsEnabled(final Boolean requirementsEnabled) {
        this.requirementsEnabled = requirementsEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder requirementsAccessLevel(final String requirementsAccessLevel) {
        this.requirementsAccessLevel = requirementsAccessLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder securityAndComplianceEnabled(final Boolean securityAndComplianceEnabled) {
        this.securityAndComplianceEnabled = securityAndComplianceEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder secretPushProtectionEnabled(final Boolean secretPushProtectionEnabled) {
        this.secretPushProtectionEnabled = secretPushProtectionEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder preReceiveSecretDetectionEnabled(final Boolean preReceiveSecretDetectionEnabled) {
        this.preReceiveSecretDetectionEnabled = preReceiveSecretDetectionEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder complianceFrameworks(final List<String> complianceFrameworks) {
        this.complianceFrameworks = complianceFrameworks;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder issuesTemplate(final String issuesTemplate) {
        this.issuesTemplate = issuesTemplate;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder mergeRequestsTemplate(final String mergeRequestsTemplate) {
        this.mergeRequestsTemplate = mergeRequestsTemplate;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder ciRestrictPipelineCancellationRole(final String ciRestrictPipelineCancellationRole) {
        this.ciRestrictPipelineCancellationRole = ciRestrictPipelineCancellationRole;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder mergePipelinesEnabled(final Boolean mergePipelinesEnabled) {
        this.mergePipelinesEnabled = mergePipelinesEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder mergeTrainsEnabled(final Boolean mergeTrainsEnabled) {
        this.mergeTrainsEnabled = mergeTrainsEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder mergeTrainsSkipTrainAllowed(final Boolean mergeTrainsSkipTrainAllowed) {
        this.mergeTrainsSkipTrainAllowed = mergeTrainsSkipTrainAllowed;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder mergeTrainEnforcement(final String mergeTrainEnforcement) {
        this.mergeTrainEnforcement = mergeTrainEnforcement;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder maxPipelinesPerMergeTrain(final Integer maxPipelinesPerMergeTrain) {
        this.maxPipelinesPerMergeTrain = maxPipelinesPerMergeTrain;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder onlyAllowMergeIfAllStatusChecksPassed(final Boolean onlyAllowMergeIfAllStatusChecksPassed) {
        this.onlyAllowMergeIfAllStatusChecksPassed = onlyAllowMergeIfAllStatusChecksPassed;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder allowPipelineTriggerApproveDeployment(final Boolean allowPipelineTriggerApproveDeployment) {
        this.allowPipelineTriggerApproveDeployment = allowPipelineTriggerApproveDeployment;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder preventMergeWithoutJiraIssue(final Boolean preventMergeWithoutJiraIssue) {
        this.preventMergeWithoutJiraIssue = preventMergeWithoutJiraIssue;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder autoDuoCodeReviewEnabled(final Boolean autoDuoCodeReviewEnabled) {
        this.autoDuoCodeReviewEnabled = autoDuoCodeReviewEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder duoCodeReviewDecisionsEnabled(final Boolean duoCodeReviewDecisionsEnabled) {
        this.duoCodeReviewDecisionsEnabled = duoCodeReviewDecisionsEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder duoCodeReviewLevelAllowed(final Boolean duoCodeReviewLevelAllowed) {
        this.duoCodeReviewLevelAllowed = duoCodeReviewLevelAllowed;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder duoCodeReviewDefaultLevel(final String duoCodeReviewDefaultLevel) {
        this.duoCodeReviewDefaultLevel = duoCodeReviewDefaultLevel;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder reviewerAssignmentStrategy(final String reviewerAssignmentStrategy) {
        this.reviewerAssignmentStrategy = reviewerAssignmentStrategy;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder duoRemoteFlowsEnabled(final Boolean duoRemoteFlowsEnabled) {
        this.duoRemoteFlowsEnabled = duoRemoteFlowsEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder duoFoundationalFlowsEnabled(final Boolean duoFoundationalFlowsEnabled) {
        this.duoFoundationalFlowsEnabled = duoFoundationalFlowsEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder duoScheduledAutomationsEnabled(final Boolean duoScheduledAutomationsEnabled) {
        this.duoScheduledAutomationsEnabled = duoScheduledAutomationsEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder duoSastFpDetectionEnabled(final Boolean duoSastFpDetectionEnabled) {
        this.duoSastFpDetectionEnabled = duoSastFpDetectionEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder duoSecretDetectionFpEnabled(final Boolean duoSecretDetectionFpEnabled) {
        this.duoSecretDetectionFpEnabled = duoSecretDetectionFpEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder duoDependencyBumpBreakingChangesEnabled(final Boolean duoDependencyBumpBreakingChangesEnabled) {
        this.duoDependencyBumpBreakingChangesEnabled = duoDependencyBumpBreakingChangesEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder duoSastVrWorkflowEnabled(final Boolean duoSastVrWorkflowEnabled) {
        this.duoSastVrWorkflowEnabled = duoSastVrWorkflowEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder webBasedCommitSigningEnabled(final Boolean webBasedCommitSigningEnabled) {
        this.webBasedCommitSigningEnabled = webBasedCommitSigningEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder sppRepositoryPipelineAccess(final Boolean sppRepositoryPipelineAccess) {
        this.sppRepositoryPipelineAccess = sppRepositoryPipelineAccess;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder securityPolicyPipelineMustSucceed(final Boolean securityPolicyPipelineMustSucceed) {
        this.securityPolicyPipelineMustSucceed = securityPolicyPipelineMustSucceed;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder mergeRequestTitleRegex(final String mergeRequestTitleRegex) {
        this.mergeRequestTitleRegex = mergeRequestTitleRegex;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder mergeRequestTitleRegexDescription(final String mergeRequestTitleRegexDescription) {
        this.mergeRequestTitleRegexDescription = mergeRequestTitleRegexDescription;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder permissions(final GitLabProjectWithAccessAndCatalogPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder cicdCatalogEnabled(final Boolean cicdCatalogEnabled) {
        this.cicdCatalogEnabled = cicdCatalogEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder aiGovernanceEnabled(final Boolean aiGovernanceEnabled) {
        this.aiGovernanceEnabled = aiGovernanceEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogBuilder aiGovernanceExternalAgentsEnabled(final Boolean aiGovernanceExternalAgentsEnabled) {
        this.aiGovernanceExternalAgentsEnabled = aiGovernanceExternalAgentsEnabled;
        return this;
    }

    public GitLabProjectWithAccessAndCatalog build() {
        return new GitLabProjectWithAccessAndCatalog(id, description, name, nameWithNamespace, path, pathWithNamespace, createdAt, defaultBranch, tagList, topics, sshUrlToRepo, httpUrlToRepo, webUrl, readmeUrl, forksCount, licenseUrl, license, avatarUrl, starCount, lastActivityAt, visibility, namespace, customAttributes, repositoryStorage, forkedFromProject, containerRegistryImagePrefix, links, markedForDeletionAt, markedForDeletionOn, packagesEnabled, emptyRepo, archived, owner, resolveOutdatedDiffDiscussions, containerExpirationPolicy, repositoryObjectFormat, issuesEnabled, mergeRequestsEnabled, wikiEnabled, jobsEnabled, snippetsEnabled, containerRegistryEnabled, serviceDeskEnabled, serviceDeskAddress, canCreateMergeRequestIn, issuesAccessLevel, repositoryAccessLevel, mergeRequestsAccessLevel, forkingAccessLevel, wikiAccessLevel, buildsAccessLevel, snippetsAccessLevel, pagesAccessLevel, analyticsAccessLevel, containerRegistryAccessLevel, securityAndComplianceAccessLevel, releasesAccessLevel, environmentsAccessLevel, featureFlagsAccessLevel, infrastructureAccessLevel, monitorAccessLevel, modelExperimentsAccessLevel, modelRegistryAccessLevel, packageRegistryAccessLevel, emailsDisabled, emailsEnabled, showDiffPreviewInEmail, sharedRunnersEnabled, lfsEnabled, creatorId, mrDefaultTargetSelf, importUrl, importType, importStatus, importError, openIssuesCount, descriptionHtml, updatedAt, ciDefaultGitDepth, ciDeletePipelinesInSeconds, ciForwardDeploymentEnabled, ciForwardDeploymentRollbackAllowed, ciJobTokenScopeEnabled, ciSeparatedCaches, ciAllowForkPipelinesToRunInParentProject, ciIdTokenSubClaimComponents, buildGitStrategy, keepLatestArtifact, restrictUserDefinedVariables, ciPipelineVariablesMinimumOverrideRole, runnerTokenExpirationInterval, groupRunnersEnabled, resourceGroupDefaultProcessMode, autoCancelPendingPipelines, buildTimeout, autoDevopsEnabled, autoDevopsDeployStrategy, ciPushRepositoryForJobTokenAllowed, protectMergeRequestPipelines, ciDisplayPipelineVariables, ciSkipBranchPipelinesForMrs, runnersToken, ciConfigPath, publicJobs, sharedWithGroups, onlyAllowMergeIfPipelineSucceeds, allowMergeOnSkippedPipeline, requestAccessEnabled, onlyAllowMergeIfAllDiscussionsAreResolved, removeSourceBranchAfterMerge, printingMergeRequestLinkEnabled, mergeMethod, squashOption, automaticRebaseEnabled, enforceAuthChecksOnUploads, suggestionCommitMessage, mergeCommitTemplate, squashCommitTemplate, mrDefaultTitleTemplate, issueBranchTemplate, statistics, warnAboutPotentiallyUnwantedCharacters, autocloseReferencedIssues, maxArtifactsSize, approvalsBeforeMerge, mirror, mirrorUserId, mirrorTriggerBuilds, onlyMirrorProtectedBranches, mirrorOverwritesDivergedBranches, externalAuthorizationClassificationLabel, requirementsEnabled, requirementsAccessLevel, securityAndComplianceEnabled, secretPushProtectionEnabled, preReceiveSecretDetectionEnabled, complianceFrameworks, issuesTemplate, mergeRequestsTemplate, ciRestrictPipelineCancellationRole, mergePipelinesEnabled, mergeTrainsEnabled, mergeTrainsSkipTrainAllowed, mergeTrainEnforcement, maxPipelinesPerMergeTrain, onlyAllowMergeIfAllStatusChecksPassed, allowPipelineTriggerApproveDeployment, preventMergeWithoutJiraIssue, autoDuoCodeReviewEnabled, duoCodeReviewDecisionsEnabled, duoCodeReviewLevelAllowed, duoCodeReviewDefaultLevel, reviewerAssignmentStrategy, duoRemoteFlowsEnabled, duoFoundationalFlowsEnabled, duoScheduledAutomationsEnabled, duoSastFpDetectionEnabled, duoSecretDetectionFpEnabled, duoDependencyBumpBreakingChangesEnabled, duoSastVrWorkflowEnabled, webBasedCommitSigningEnabled, sppRepositoryPipelineAccess, securityPolicyPipelineMustSucceed, mergeRequestTitleRegex, mergeRequestTitleRegexDescription, permissions, cicdCatalogEnabled, aiGovernanceEnabled, aiGovernanceExternalAgentsEnabled);
    }
}
