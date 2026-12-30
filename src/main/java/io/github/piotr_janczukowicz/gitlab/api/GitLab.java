package io.github.piotr_janczukowicz.gitlab.api;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.api.accessrequests.GitLabAccessRequestsApi;
import io.github.piotr_janczukowicz.gitlab.api.accesstokens.GitLabAccessTokensApi;
import io.github.piotr_janczukowicz.gitlab.api.activecontext.GitLabActiveContextApi;
import io.github.piotr_janczukowicz.gitlab.api.advancedsearchrollout.GitLabAdvancedSearchRolloutApi;
import io.github.piotr_janczukowicz.gitlab.api.agents.GitLabProjectAgentsApi;
import io.github.piotr_janczukowicz.gitlab.api.alertmanagementalerts.GitLabProjectAlertManagementAlertsApi;
import io.github.piotr_janczukowicz.gitlab.api.analytics.GitLabAnalyticsApi;
import io.github.piotr_janczukowicz.gitlab.api.appearance.GitLabAppearanceApi;
import io.github.piotr_janczukowicz.gitlab.api.applications.GitLabApplicationsApi;
import io.github.piotr_janczukowicz.gitlab.api.attestations.GitLabProjectAttestationsApi;
import io.github.piotr_janczukowicz.gitlab.api.auditevents.GitLabAuditEventsApi;
import io.github.piotr_janczukowicz.gitlab.api.authn.GitLabAuthnApi;
import io.github.piotr_janczukowicz.gitlab.api.avatar.GitLabAvatarApi;
import io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations.GitLabBatchedBackgroundMigrationsApi;
import io.github.piotr_janczukowicz.gitlab.api.branches.GitLabProjectBranchesApi;
import io.github.piotr_janczukowicz.gitlab.api.broadcastmessages.GitLabBroadcastMessagesApi;
import io.github.piotr_janczukowicz.gitlab.api.cargopackages.GitLabProjectCargoPackagesApi;
import io.github.piotr_janczukowicz.gitlab.api.cicatalog.GitLabCiCatalogApi;
import io.github.piotr_janczukowicz.gitlab.api.clusterdiscoverycertificatebaseddeprecated.GitLabClusterDiscoveryCertificateBasedDeprecatedApi;
import io.github.piotr_janczukowicz.gitlab.api.codereviewanalytics.GitLabCodeReviewAnalyticsApi;
import io.github.piotr_janczukowicz.gitlab.api.codesearch.GitLabCodeSearchApi;
import io.github.piotr_janczukowicz.gitlab.api.codesnippets.GitLabCodeSnippetsApi;
import io.github.piotr_janczukowicz.gitlab.api.codesuggestions.GitLabCodeSuggestionsApi;
import io.github.piotr_janczukowicz.gitlab.api.commits.GitLabProjectCommitsApi;
import io.github.piotr_janczukowicz.gitlab.api.complianceandpolicysettings.GitLabComplianceAndPolicySettingsApi;
import io.github.piotr_janczukowicz.gitlab.api.composerdistributions.GitLabProjectComposerDistributionsApi;
import io.github.piotr_janczukowicz.gitlab.api.conanv1distributions.GitLabProjectConanV1DistributionsApi;
import io.github.piotr_janczukowicz.gitlab.api.conanv2distributions.GitLabProjectConanV2DistributionsApi;
import io.github.piotr_janczukowicz.gitlab.api.containerregistry.GitLabProjectContainerRegistryApi;
import io.github.piotr_janczukowicz.gitlab.api.containerregistryprotectiontagrules.GitLabProjectContainerRegistryProtectionTagRulesApi;
import io.github.piotr_janczukowicz.gitlab.api.customattributes.GitLabCustomAttributesApi;
import io.github.piotr_janczukowicz.gitlab.api.databasedictionary.GitLabDatabaseDictionaryApi;
import io.github.piotr_janczukowicz.gitlab.api.databasemigrations.GitLabDatabaseMigrationsApi;
import io.github.piotr_janczukowicz.gitlab.api.datamanagement.GitLabDataManagementApi;
import io.github.piotr_janczukowicz.gitlab.api.debiandistributions.GitLabDebianDistributionsApi;
import io.github.piotr_janczukowicz.gitlab.api.debianpackages.GitLabProjectDebianPackagesApi;
import io.github.piotr_janczukowicz.gitlab.api.dependencies.GitLabProjectDependenciesApi;
import io.github.piotr_janczukowicz.gitlab.api.dependencylistexports.GitLabDependencyListExportsApi;
import io.github.piotr_janczukowicz.gitlab.api.dependencymanagement.GitLabDependencyManagementApi;
import io.github.piotr_janczukowicz.gitlab.api.dependencyproxy.GitLabGroupDependencyProxyApi;
import io.github.piotr_janczukowicz.gitlab.api.deploykeys.GitLabDeployKeysApi;
import io.github.piotr_janczukowicz.gitlab.api.deployments.GitLabProjectDeploymentsApi;
import io.github.piotr_janczukowicz.gitlab.api.deploytokens.GitLabDeployTokensApi;
import io.github.piotr_janczukowicz.gitlab.api.devopsresearchandassessmentdorametrics.GitLabDevOpsResearchAndAssessmentDoraMetricsApi;
import io.github.piotr_janczukowicz.gitlab.api.discussions.GitLabDiscussionsApi;
import io.github.piotr_janczukowicz.gitlab.api.dockerfiletemplates.GitLabDockerfileTemplatesApi;
import io.github.piotr_janczukowicz.gitlab.api.draftnotes.GitLabProjectDraftNotesApi;
import io.github.piotr_janczukowicz.gitlab.api.emojireactions.GitLabProjectEmojiReactionsApi;
import io.github.piotr_janczukowicz.gitlab.api.encryptionkeyrotations.GitLabEncryptionKeyRotationsApi;
import io.github.piotr_janczukowicz.gitlab.api.environments.GitLabProjectEnvironmentsApi;
import io.github.piotr_janczukowicz.gitlab.api.epicissues.GitLabGroupEpicIssuesApi;
import io.github.piotr_janczukowicz.gitlab.api.epiclinks.GitLabGroupEpicLinksApi;
import io.github.piotr_janczukowicz.gitlab.api.epics.GitLabGroupEpicsApi;
import io.github.piotr_janczukowicz.gitlab.api.errortracking.GitLabProjectErrorTrackingApi;
import io.github.piotr_janczukowicz.gitlab.api.events.GitLabEventsApi;
import io.github.piotr_janczukowicz.gitlab.api.experiments.GitLabExperimentsApi;
import io.github.piotr_janczukowicz.gitlab.api.externalstatuschecks.GitLabProjectExternalStatusChecksApi;
import io.github.piotr_janczukowicz.gitlab.api.featureflags.GitLabFeatureFlagsApi;
import io.github.piotr_janczukowicz.gitlab.api.featureflaguserlists.GitLabProjectFeatureFlagUserListsApi;
import io.github.piotr_janczukowicz.gitlab.api.freezeperiods.GitLabProjectFreezePeriodsApi;
import io.github.piotr_janczukowicz.gitlab.api.generic.GitLabGenericApi;
import io.github.piotr_janczukowicz.gitlab.api.geo.GitLabGeoApi;
import io.github.piotr_janczukowicz.gitlab.api.geonodes.GitLabGeoNodesApi;
import io.github.piotr_janczukowicz.gitlab.api.geosites.GitLabGeoSitesApi;
import io.github.piotr_janczukowicz.gitlab.api.gitignoretemplates.GitLabGitignoreTemplatesApi;
import io.github.piotr_janczukowicz.gitlab.api.gitlabcicdyamltemplates.GitLabCiCdYamlTemplatesApi;
import io.github.piotr_janczukowicz.gitlab.api.gitlabduo.GitLabDuoApi;
import io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows.GitLabDuoAgentPlatformFlowsApi;
import io.github.piotr_janczukowicz.gitlab.api.gitlabduochatcompletions.GitLabDuoChatCompletionsApi;
import io.github.piotr_janczukowicz.gitlab.api.glql.GitLabGlqlApi;
import io.github.piotr_janczukowicz.gitlab.api.googlecloudintegration.GitLabProjectGoogleCloudIntegrationApi;
import io.github.piotr_janczukowicz.gitlab.api.goproxy.GitLabProjectGoProxyApi;
import io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer.GitLabGroupAndProjectMigrationByDirectTransferApi;
import io.github.piotr_janczukowicz.gitlab.api.groupapplications.GitLabGroupApplicationsApi;
import io.github.piotr_janczukowicz.gitlab.api.groupbadges.GitLabGroupBadgesApi;
import io.github.piotr_janczukowicz.gitlab.api.groupenterpriseusers.GitLabGroupEnterpriseUsersApi;
import io.github.piotr_janczukowicz.gitlab.api.groupepicboards.GitLabGroupEpicBoardsApi;
import io.github.piotr_janczukowicz.gitlab.api.groupimportandexport.GitLabGroupImportAndExportApi;
import io.github.piotr_janczukowicz.gitlab.api.groupintegrations.GitLabGroupIntegrationsApi;
import io.github.piotr_janczukowicz.gitlab.api.groupissueboards.GitLabGroupIssueBoardsApi;
import io.github.piotr_janczukowicz.gitlab.api.groupiterations.GitLabGroupIterationsApi;
import io.github.piotr_janczukowicz.gitlab.api.grouplabels.GitLabGroupLabelsApi;
import io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedbranches.GitLabGroupLevelProtectedBranchesApi;
import io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments.GitLabGroupLevelProtectedEnvironmentsApi;
import io.github.piotr_janczukowicz.gitlab.api.grouplevelvariables.GitLabGroupLevelVariablesApi;
import io.github.piotr_janczukowicz.gitlab.api.groupmarkdownuploads.GitLabGroupMarkdownUploadsApi;
import io.github.piotr_janczukowicz.gitlab.api.groupmilestones.GitLabGroupMilestonesApi;
import io.github.piotr_janczukowicz.gitlab.api.groupplaceholderreassignments.GitLabGroupPlaceholderReassignmentsApi;
import io.github.piotr_janczukowicz.gitlab.api.grouppushrules.GitLabGroupPushRulesApi;
import io.github.piotr_janczukowicz.gitlab.api.groupreleases.GitLabGroupReleasesApi;
import io.github.piotr_janczukowicz.gitlab.api.grouprepositorystoragemoves.GitLabGroupRepositoryStorageMovesApi;
import io.github.piotr_janczukowicz.gitlab.api.groups.GitLabGroupApi;
import io.github.piotr_janczukowicz.gitlab.api.groupsecuritysettings.GitLabGroupSecuritySettingsApi;
import io.github.piotr_janczukowicz.gitlab.api.groupsshcertificates.GitLabGroupSshCertificatesApi;
import io.github.piotr_janczukowicz.gitlab.api.groupwebhooks.GitLabGroupWebhooksApi;
import io.github.piotr_janczukowicz.gitlab.api.groupwikis.GitLabGroupWikisApi;
import io.github.piotr_janczukowicz.gitlab.api.importrepositoryfrombitbucketserver.GitLabImportRepositoryFromBitbucketServerApi;
import io.github.piotr_janczukowicz.gitlab.api.importrepositoryfromgithub.GitLabImportRepositoryFromGitHubApi;
import io.github.piotr_janczukowicz.gitlab.api.instanceclusters.GitLabInstanceClustersApi;
import io.github.piotr_janczukowicz.gitlab.api.instancelevelcicdvariables.GitLabInstanceLevelCiCdVariablesApi;
import io.github.piotr_janczukowicz.gitlab.api.integrations.GitLabProjectIntegrationsApi;
import io.github.piotr_janczukowicz.gitlab.api.invitations.GitLabInvitationsApi;
import io.github.piotr_janczukowicz.gitlab.api.issueboards.GitLabProjectIssueBoardsApi;
import io.github.piotr_janczukowicz.gitlab.api.issuelinks.GitLabProjectIssueLinksApi;
import io.github.piotr_janczukowicz.gitlab.api.issues.GitLabIssuesApi;
import io.github.piotr_janczukowicz.gitlab.api.issuesstatistics.GitLabIssuesStatisticsApi;
import io.github.piotr_janczukowicz.gitlab.api.iterations.GitLabProjectIterationsApi;
import io.github.piotr_janczukowicz.gitlab.api.jiraconnectsubscriptions.GitLabJiraConnectSubscriptionsApi;
import io.github.piotr_janczukowicz.gitlab.api.jiraforgeinstallation.GitLabJiraForgeInstallationApi;
import io.github.piotr_janczukowicz.gitlab.api.jiraforgesubscriptions.GitLabJiraForgeSubscriptionsApi;
import io.github.piotr_janczukowicz.gitlab.api.jiraforgeuserdelegation.GitLabJiraForgeUserDelegationApi;
import io.github.piotr_janczukowicz.gitlab.api.jobs.GitLabJobsApi;
import io.github.piotr_janczukowicz.gitlab.api.jobsartifacts.GitLabProjectJobsArtifactsApi;
import io.github.piotr_janczukowicz.gitlab.api.keys.GitLabKeysApi;
import io.github.piotr_janczukowicz.gitlab.api.knowledgegraph.GitLabKnowledgeGraphApi;
import io.github.piotr_janczukowicz.gitlab.api.labels.GitLabProjectLabelsApi;
import io.github.piotr_janczukowicz.gitlab.api.ldap.GitLabLdapApi;
import io.github.piotr_janczukowicz.gitlab.api.ldapgrouplinks.GitLabGroupLdapGroupLinksApi;
import io.github.piotr_janczukowicz.gitlab.api.license.GitLabLicenseApi;
import io.github.piotr_janczukowicz.gitlab.api.linkedepics.GitLabGroupLinkedEpicsApi;
import io.github.piotr_janczukowicz.gitlab.api.markdown.GitLabMarkdownApi;
import io.github.piotr_janczukowicz.gitlab.api.markdownuploads.GitLabProjectMarkdownUploadsApi;
import io.github.piotr_janczukowicz.gitlab.api.mavenrepository.GitLabProjectMavenRepositoryApi;
import io.github.piotr_janczukowicz.gitlab.api.mcp.GitLabMcpApi;
import io.github.piotr_janczukowicz.gitlab.api.memberroles.GitLabGroupMemberRolesApi;
import io.github.piotr_janczukowicz.gitlab.api.members.GitLabMembersApi;
import io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals.GitLabProjectMergeRequestApprovalsApi;
import io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovalsettings.GitLabMergeRequestApprovalSettingsApi;
import io.github.piotr_janczukowicz.gitlab.api.mergerequestcontextcommits.GitLabProjectMergeRequestContextCommitsApi;
import io.github.piotr_janczukowicz.gitlab.api.mergerequests.GitLabMergeRequestsApi;
import io.github.piotr_janczukowicz.gitlab.api.mergetrains.GitLabProjectMergeTrainsApi;
import io.github.piotr_janczukowicz.gitlab.api.metadata.GitLabProjectMetadataApi;
import io.github.piotr_janczukowicz.gitlab.api.migrations.GitLabMigrationsApi;
import io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions.GitLabMobilePushSubscriptionsApi;
import io.github.piotr_janczukowicz.gitlab.api.modelregistry.GitLabProjectModelRegistryApi;
import io.github.piotr_janczukowicz.gitlab.api.namespaces.GitLabNamespacesApi;
import io.github.piotr_janczukowicz.gitlab.api.notes.GitLabNotesApi;
import io.github.piotr_janczukowicz.gitlab.api.notificationsettings.GitLabNotificationSettingsApi;
import io.github.piotr_janczukowicz.gitlab.api.npmrepository.GitLabProjectNpmRepositoryApi;
import io.github.piotr_janczukowicz.gitlab.api.nugetpackages.GitLabProjectNugetPackagesApi;
import io.github.piotr_janczukowicz.gitlab.api.offlinetransfers.GitLabOfflineTransfersApi;
import io.github.piotr_janczukowicz.gitlab.api.opensourcelicensetemplates.GitLabOpenSourceLicenseTemplatesApi;
import io.github.piotr_janczukowicz.gitlab.api.orbit.GitLabOrbitApi;
import io.github.piotr_janczukowicz.gitlab.api.organizations.GitLabOrganizationsApi;
import io.github.piotr_janczukowicz.gitlab.api.packages.GitLabProjectPackagesApi;
import io.github.piotr_janczukowicz.gitlab.api.pagesdomains.GitLabPagesDomainsApi;
import io.github.piotr_janczukowicz.gitlab.api.pagessettings.GitLabProjectPagesSettingsApi;
import io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens.GitLabPersonalAccessTokensApi;
import io.github.piotr_janczukowicz.gitlab.api.pipelines.GitLabProjectPipelinesApi;
import io.github.piotr_janczukowicz.gitlab.api.pipelineschedules.GitLabProjectPipelineSchedulesApi;
import io.github.piotr_janczukowicz.gitlab.api.pipelinetriggers.GitLabProjectPipelineTriggersApi;
import io.github.piotr_janczukowicz.gitlab.api.planlimits.GitLabPlanLimitsApi;
import io.github.piotr_janczukowicz.gitlab.api.projectaliases.GitLabProjectAliasesApi;
import io.github.piotr_janczukowicz.gitlab.api.projectbadges.GitLabProjectBadgesApi;
import io.github.piotr_janczukowicz.gitlab.api.projectcicdjobtokenscope.GitLabProjectCiCdJobTokenScopeApi;
import io.github.piotr_janczukowicz.gitlab.api.projectclusters.GitLabProjectClustersApi;
import io.github.piotr_janczukowicz.gitlab.api.projectforks.GitLabProjectForksApi;
import io.github.piotr_janczukowicz.gitlab.api.projectimport.GitLabProjectImportApi;
import io.github.piotr_janczukowicz.gitlab.api.projectimportexport.GitLabProjectImportExportApi;
import io.github.piotr_janczukowicz.gitlab.api.projectlevelsecurefiles.GitLabProjectLevelSecureFilesApi;
import io.github.piotr_janczukowicz.gitlab.api.projectlevelvariables.GitLabProjectLevelVariablesApi;
import io.github.piotr_janczukowicz.gitlab.api.projectmilestones.GitLabProjectMilestonesApi;
import io.github.piotr_janczukowicz.gitlab.api.projectpushrules.GitLabProjectPushRulesApi;
import io.github.piotr_janczukowicz.gitlab.api.projectrelationsexport.GitLabProjectRelationsExportApi;
import io.github.piotr_janczukowicz.gitlab.api.projectrepositorystoragemoves.GitLabProjectRepositoryStorageMovesApi;
import io.github.piotr_janczukowicz.gitlab.api.projects.GitLabProjectsApi;
import io.github.piotr_janczukowicz.gitlab.api.projectsecuritysettings.GitLabProjectSecuritySettingsApi;
import io.github.piotr_janczukowicz.gitlab.api.projectsnippets.GitLabProjectSnippetsApi;
import io.github.piotr_janczukowicz.gitlab.api.projectstarring.GitLabProjectStarringApi;
import io.github.piotr_janczukowicz.gitlab.api.projectstatistics.GitLabProjectStatisticsApi;
import io.github.piotr_janczukowicz.gitlab.api.projecttemplates.GitLabProjectTemplatesApi;
import io.github.piotr_janczukowicz.gitlab.api.projectvulnerabilities.GitLabProjectVulnerabilitiesApi;
import io.github.piotr_janczukowicz.gitlab.api.projectwebhooks.GitLabProjectWebhooksApi;
import io.github.piotr_janczukowicz.gitlab.api.projectwikis.GitLabProjectWikisApi;
import io.github.piotr_janczukowicz.gitlab.api.protectedbranches.GitLabProjectProtectedBranchesApi;
import io.github.piotr_janczukowicz.gitlab.api.protectedcontainerregistry.GitLabProjectProtectedContainerRegistryApi;
import io.github.piotr_janczukowicz.gitlab.api.protectedenvironments.GitLabProjectProtectedEnvironmentsApi;
import io.github.piotr_janczukowicz.gitlab.api.protectedpackages.GitLabProjectProtectedPackagesApi;
import io.github.piotr_janczukowicz.gitlab.api.protectedtags.GitLabProjectProtectedTagsApi;
import io.github.piotr_janczukowicz.gitlab.api.pullmirroring.GitLabProjectPullMirroringApi;
import io.github.piotr_janczukowicz.gitlab.api.pypipackages.GitLabProjectPypiPackagesApi;
import io.github.piotr_janczukowicz.gitlab.api.releaselinks.GitLabProjectReleaseLinksApi;
import io.github.piotr_janczukowicz.gitlab.api.releases.GitLabProjectReleasesApi;
import io.github.piotr_janczukowicz.gitlab.api.remotemirrors.GitLabProjectRemoteMirrorsApi;
import io.github.piotr_janczukowicz.gitlab.api.repositories.GitLabProjectRepositoriesApi;
import io.github.piotr_janczukowicz.gitlab.api.repositoryfiles.GitLabProjectRepositoryFilesApi;
import io.github.piotr_janczukowicz.gitlab.api.repositorysubmodules.GitLabProjectRepositorySubmodulesApi;
import io.github.piotr_janczukowicz.gitlab.api.resourcegroup.GitLabProjectResourceGroupApi;
import io.github.piotr_janczukowicz.gitlab.api.resourceiterationevents.GitLabProjectResourceIterationEventsApi;
import io.github.piotr_janczukowicz.gitlab.api.resourcelabelevents.GitLabResourceLabelEventsApi;
import io.github.piotr_janczukowicz.gitlab.api.resourcemilestoneevents.GitLabProjectResourceMilestoneEventsApi;
import io.github.piotr_janczukowicz.gitlab.api.resourcestateevents.GitLabResourceStateEventsApi;
import io.github.piotr_janczukowicz.gitlab.api.resourceweightevents.GitLabProjectResourceWeightEventsApi;
import io.github.piotr_janczukowicz.gitlab.api.rollouts.GitLabRolloutsApi;
import io.github.piotr_janczukowicz.gitlab.api.rubygems.GitLabProjectRubyGemsApi;
import io.github.piotr_janczukowicz.gitlab.api.runnercontrollers.GitLabRunnerControllersApi;
import io.github.piotr_janczukowicz.gitlab.api.runnercontrollertokens.GitLabRunnerControllerTokensApi;
import io.github.piotr_janczukowicz.gitlab.api.runners.GitLabRunnersApi;
import io.github.piotr_janczukowicz.gitlab.api.saml.GitLabGroupSamlApi;
import io.github.piotr_janczukowicz.gitlab.api.scim.GitLabGroupScimApi;
import io.github.piotr_janczukowicz.gitlab.api.search.GitLabSearchApi;
import io.github.piotr_janczukowicz.gitlab.api.searchadmin.GitLabSearchAdminApi;
import io.github.piotr_janczukowicz.gitlab.api.serviceaccounts.GitLabServiceAccountsApi;
import io.github.piotr_janczukowicz.gitlab.api.servicedata.GitLabServiceDataApi;
import io.github.piotr_janczukowicz.gitlab.api.settings.GitLabSettingsApi;
import io.github.piotr_janczukowicz.gitlab.api.sidekiq.GitLabSidekiqApi;
import io.github.piotr_janczukowicz.gitlab.api.sidekiqmetrics.GitLabSidekiqMetricsApi;
import io.github.piotr_janczukowicz.gitlab.api.sidekiqqueuesadministration.GitLabSidekiqQueuesAdministrationApi;
import io.github.piotr_janczukowicz.gitlab.api.snippetrepositorystoragemoves.GitLabSnippetRepositoryStorageMovesApi;
import io.github.piotr_janczukowicz.gitlab.api.softwarecompositionanalysis.GitLabSoftwareCompositionAnalysisApi;
import io.github.piotr_janczukowicz.gitlab.api.statistics.GitLabStatisticsApi;
import io.github.piotr_janczukowicz.gitlab.api.suggestions.GitLabSuggestionsApi;
import io.github.piotr_janczukowicz.gitlab.api.systemhooks.GitLabSystemHooksApi;
import io.github.piotr_janczukowicz.gitlab.api.tags.GitLabProjectTagsApi;
import io.github.piotr_janczukowicz.gitlab.api.terraformmodules.GitLabProjectTerraformModulesApi;
import io.github.piotr_janczukowicz.gitlab.api.terraformstate.GitLabProjectTerraformStateApi;
import io.github.piotr_janczukowicz.gitlab.api.todos.GitLabTodosApi;
import io.github.piotr_janczukowicz.gitlab.api.tokenexchange.GitLabTokenExchangeApi;
import io.github.piotr_janczukowicz.gitlab.api.tokeninformation.GitLabTokenInformationApi;
import io.github.piotr_janczukowicz.gitlab.api.topics.GitLabTopicsApi;
import io.github.piotr_janczukowicz.gitlab.api.unleash.GitLabUnleashApi;
import io.github.piotr_janczukowicz.gitlab.api.userapplications.GitLabUserApplicationsApi;
import io.github.piotr_janczukowicz.gitlab.api.useremailaddresses.GitLabUserEmailAddressesApi;
import io.github.piotr_janczukowicz.gitlab.api.userfollowandunfollow.GitLabUserFollowAndUnfollowApi;
import io.github.piotr_janczukowicz.gitlab.api.usermoderation.GitLabUserModerationApi;
import io.github.piotr_janczukowicz.gitlab.api.users.GitLabUsersApi;
import io.github.piotr_janczukowicz.gitlab.api.usersshandgpgkeys.GitLabUserSshAndGpgKeysApi;
import io.github.piotr_janczukowicz.gitlab.api.usertokens.GitLabUserTokensApi;
import io.github.piotr_janczukowicz.gitlab.api.validategitlabciymlfile.GitLabProjectValidateGitlabCiYmlFileApi;
import io.github.piotr_janczukowicz.gitlab.api.vscode.GitLabVsCodeApi;
import io.github.piotr_janczukowicz.gitlab.api.vulnerabilities.GitLabVulnerabilitiesApi;
import io.github.piotr_janczukowicz.gitlab.api.vulnerabilityfindings.GitLabProjectVulnerabilityFindingsApi;
import io.github.piotr_janczukowicz.gitlab.api.webcommits.GitLabWebCommitsApi;
import io.github.piotr_janczukowicz.gitlab.api.workitems.GitLabWorkItemsApi;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLab {

    private final LazyValue<GitLabAccessRequestsApi> accessRequests;
    private final LazyValue<GitLabAccessTokensApi> accessTokens;
    private final LazyValue<GitLabActiveContextApi> activeContext;
    private final LazyValue<GitLabAdvancedSearchRolloutApi> advancedSearchRollout;
    private final LazyValue<GitLabProjectAgentsApi> agents;
    private final LazyValue<GitLabProjectAlertManagementAlertsApi> alertManagementAlerts;
    private final LazyValue<GitLabAnalyticsApi> analytics;
    private final LazyValue<GitLabAppearanceApi> appearance;
    private final LazyValue<GitLabApplicationsApi> applications;
    private final LazyValue<GitLabProjectAttestationsApi> attestations;
    private final LazyValue<GitLabAuditEventsApi> auditEvents;
    private final LazyValue<GitLabAuthnApi> authn;
    private final LazyValue<GitLabAvatarApi> avatar;
    private final LazyValue<GitLabBatchedBackgroundMigrationsApi> batchedBackgroundMigrations;
    private final LazyValue<GitLabProjectBranchesApi> branches;
    private final LazyValue<GitLabBroadcastMessagesApi> broadcastMessages;
    private final LazyValue<GitLabProjectCargoPackagesApi> cargoPackages;
    private final LazyValue<GitLabCiCatalogApi> ciCatalog;
    private final LazyValue<GitLabClusterDiscoveryCertificateBasedDeprecatedApi>
            clusterDiscoveryCertificateBasedDeprecated;
    private final LazyValue<GitLabCodeReviewAnalyticsApi> codeReviewAnalytics;
    private final LazyValue<GitLabCodeSearchApi> codeSearch;
    private final LazyValue<GitLabCodeSnippetsApi> codeSnippets;
    private final LazyValue<GitLabCodeSuggestionsApi> codeSuggestions;
    private final LazyValue<GitLabProjectCommitsApi> commits;
    private final LazyValue<GitLabComplianceAndPolicySettingsApi> complianceAndPolicySettings;
    private final LazyValue<GitLabProjectComposerDistributionsApi> composerDistributions;
    private final LazyValue<GitLabProjectConanV1DistributionsApi> conanV1Distributions;
    private final LazyValue<GitLabProjectConanV2DistributionsApi> conanV2Distributions;
    private final LazyValue<GitLabProjectContainerRegistryApi> containerRegistry;
    private final LazyValue<GitLabProjectContainerRegistryProtectionTagRulesApi> containerRegistryProtectionTagRules;
    private final LazyValue<GitLabCustomAttributesApi> customAttributes;
    private final LazyValue<GitLabDatabaseDictionaryApi> databaseDictionary;
    private final LazyValue<GitLabDatabaseMigrationsApi> databaseMigrations;
    private final LazyValue<GitLabDataManagementApi> dataManagement;
    private final LazyValue<GitLabDebianDistributionsApi> debianDistributions;
    private final LazyValue<GitLabProjectDebianPackagesApi> debianPackages;
    private final LazyValue<GitLabProjectDependenciesApi> dependencies;
    private final LazyValue<GitLabDependencyListExportsApi> dependencyListExports;
    private final LazyValue<GitLabDependencyManagementApi> dependencyManagement;
    private final LazyValue<GitLabGroupDependencyProxyApi> dependencyProxy;
    private final LazyValue<GitLabDeployKeysApi> deployKeys;
    private final LazyValue<GitLabProjectDeploymentsApi> deployments;
    private final LazyValue<GitLabDeployTokensApi> deployTokens;
    private final LazyValue<GitLabDevOpsResearchAndAssessmentDoraMetricsApi> devOpsResearchAndAssessmentDoraMetrics;
    private final LazyValue<GitLabDiscussionsApi> discussions;
    private final LazyValue<GitLabDockerfileTemplatesApi> dockerfileTemplates;
    private final LazyValue<GitLabProjectDraftNotesApi> draftNotes;
    private final LazyValue<GitLabProjectEmojiReactionsApi> emojiReactions;
    private final LazyValue<GitLabEncryptionKeyRotationsApi> encryptionKeyRotations;
    private final LazyValue<GitLabProjectEnvironmentsApi> environments;
    private final LazyValue<GitLabGroupEpicIssuesApi> epicIssues;
    private final LazyValue<GitLabGroupEpicLinksApi> epicLinks;
    private final LazyValue<GitLabGroupEpicsApi> epics;
    private final LazyValue<GitLabProjectErrorTrackingApi> errorTracking;
    private final LazyValue<GitLabEventsApi> events;
    private final LazyValue<GitLabExperimentsApi> experiments;
    private final LazyValue<GitLabProjectExternalStatusChecksApi> externalStatusChecks;
    private final LazyValue<GitLabFeatureFlagsApi> featureFlags;
    private final LazyValue<GitLabProjectFeatureFlagUserListsApi> featureFlagUserLists;
    private final LazyValue<GitLabProjectFreezePeriodsApi> freezePeriods;
    private final LazyValue<GitLabGenericApi> generic;
    private final LazyValue<GitLabGeoApi> geo;
    private final LazyValue<GitLabGeoNodesApi> geoNodes;
    private final LazyValue<GitLabGeoSitesApi> geoSites;
    private final LazyValue<GitLabGitignoreTemplatesApi> gitignoreTemplates;
    private final LazyValue<GitLabCiCdYamlTemplatesApi> ciCdYamlTemplates;
    private final LazyValue<GitLabDuoApi> duo;
    private final LazyValue<GitLabDuoAgentPlatformFlowsApi> duoAgentPlatformFlows;
    private final LazyValue<GitLabDuoChatCompletionsApi> duoChatCompletions;
    private final LazyValue<GitLabGlqlApi> glql;
    private final LazyValue<GitLabProjectGoogleCloudIntegrationApi> googleCloudIntegration;
    private final LazyValue<GitLabProjectGoProxyApi> goProxy;
    private final LazyValue<GitLabGroupAndProjectMigrationByDirectTransferApi> groupAndProjectMigrationByDirectTransfer;
    private final LazyValue<GitLabGroupApplicationsApi> groupApplications;
    private final LazyValue<GitLabGroupBadgesApi> groupBadges;
    private final LazyValue<GitLabGroupEnterpriseUsersApi> groupEnterpriseUsers;
    private final LazyValue<GitLabGroupEpicBoardsApi> groupEpicBoards;
    private final LazyValue<GitLabGroupImportAndExportApi> groupImportAndExport;
    private final LazyValue<GitLabGroupIntegrationsApi> groupIntegrations;
    private final LazyValue<GitLabGroupIssueBoardsApi> groupIssueBoards;
    private final LazyValue<GitLabGroupIterationsApi> groupIterations;
    private final LazyValue<GitLabGroupLabelsApi> groupLabels;
    private final LazyValue<GitLabGroupLevelProtectedBranchesApi> groupLevelProtectedBranches;
    private final LazyValue<GitLabGroupLevelProtectedEnvironmentsApi> groupLevelProtectedEnvironments;
    private final LazyValue<GitLabGroupLevelVariablesApi> groupLevelVariables;
    private final LazyValue<GitLabGroupMarkdownUploadsApi> groupMarkdownUploads;
    private final LazyValue<GitLabGroupMilestonesApi> groupMilestones;
    private final LazyValue<GitLabGroupPlaceholderReassignmentsApi> groupPlaceholderReassignments;
    private final LazyValue<GitLabGroupPushRulesApi> groupPushRules;
    private final LazyValue<GitLabGroupReleasesApi> groupReleases;
    private final LazyValue<GitLabGroupRepositoryStorageMovesApi> groupRepositoryStorageMoves;
    private final LazyValue<GitLabGroupApi> groups;
    private final LazyValue<GitLabGroupSecuritySettingsApi> groupSecuritySettings;
    private final LazyValue<GitLabGroupSshCertificatesApi> groupSshCertificates;
    private final LazyValue<GitLabGroupWebhooksApi> groupWebhooks;
    private final LazyValue<GitLabGroupWikisApi> groupWikis;
    private final LazyValue<GitLabImportRepositoryFromBitbucketServerApi> importRepositoryFromBitbucketServer;
    private final LazyValue<GitLabImportRepositoryFromGitHubApi> importRepositoryFromGitHub;
    private final LazyValue<GitLabInstanceClustersApi> instanceClusters;
    private final LazyValue<GitLabInstanceLevelCiCdVariablesApi> instanceLevelCiCdVariables;
    private final LazyValue<GitLabProjectIntegrationsApi> integrations;
    private final LazyValue<GitLabInvitationsApi> invitations;
    private final LazyValue<GitLabProjectIssueBoardsApi> issueBoards;
    private final LazyValue<GitLabProjectIssueLinksApi> issueLinks;
    private final LazyValue<GitLabIssuesApi> issues;
    private final LazyValue<GitLabIssuesStatisticsApi> issuesStatistics;
    private final LazyValue<GitLabProjectIterationsApi> iterations;
    private final LazyValue<GitLabJiraConnectSubscriptionsApi> jiraConnectSubscriptions;
    private final LazyValue<GitLabJiraForgeInstallationApi> jiraForgeInstallation;
    private final LazyValue<GitLabJiraForgeSubscriptionsApi> jiraForgeSubscriptions;
    private final LazyValue<GitLabJiraForgeUserDelegationApi> jiraForgeUserDelegation;
    private final LazyValue<GitLabJobsApi> jobs;
    private final LazyValue<GitLabProjectJobsArtifactsApi> jobsArtifacts;
    private final LazyValue<GitLabKeysApi> keys;
    private final LazyValue<GitLabKnowledgeGraphApi> knowledgeGraph;
    private final LazyValue<GitLabProjectLabelsApi> labels;
    private final LazyValue<GitLabLdapApi> ldap;
    private final LazyValue<GitLabGroupLdapGroupLinksApi> ldapGroupLinks;
    private final LazyValue<GitLabLicenseApi> license;
    private final LazyValue<GitLabGroupLinkedEpicsApi> linkedEpics;
    private final LazyValue<GitLabMarkdownApi> markdown;
    private final LazyValue<GitLabProjectMarkdownUploadsApi> markdownUploads;
    private final LazyValue<GitLabProjectMavenRepositoryApi> mavenRepository;
    private final LazyValue<GitLabMcpApi> mcp;
    private final LazyValue<GitLabGroupMemberRolesApi> memberRoles;
    private final LazyValue<GitLabMembersApi> members;
    private final LazyValue<GitLabProjectMergeRequestApprovalsApi> mergeRequestApprovals;
    private final LazyValue<GitLabMergeRequestApprovalSettingsApi> mergeRequestApprovalSettings;
    private final LazyValue<GitLabProjectMergeRequestContextCommitsApi> mergeRequestContextCommits;
    private final LazyValue<GitLabMergeRequestsApi> mergeRequests;
    private final LazyValue<GitLabProjectMergeTrainsApi> mergeTrains;
    private final LazyValue<GitLabProjectMetadataApi> metadata;
    private final LazyValue<GitLabMigrationsApi> migrations;
    private final LazyValue<GitLabMobilePushSubscriptionsApi> mobilePushSubscriptions;
    private final LazyValue<GitLabProjectModelRegistryApi> modelRegistry;
    private final LazyValue<GitLabNamespacesApi> namespaces;
    private final LazyValue<GitLabNotesApi> notes;
    private final LazyValue<GitLabNotificationSettingsApi> notificationSettings;
    private final LazyValue<GitLabProjectNpmRepositoryApi> npmRepository;
    private final LazyValue<GitLabProjectNugetPackagesApi> nugetPackages;
    private final LazyValue<GitLabOfflineTransfersApi> offlineTransfers;
    private final LazyValue<GitLabOpenSourceLicenseTemplatesApi> openSourceLicenseTemplates;
    private final LazyValue<GitLabOrbitApi> orbit;
    private final LazyValue<GitLabOrganizationsApi> organizations;
    private final LazyValue<GitLabProjectPackagesApi> packages;
    private final LazyValue<GitLabPagesDomainsApi> pagesDomains;
    private final LazyValue<GitLabProjectPagesSettingsApi> pagesSettings;
    private final LazyValue<GitLabPersonalAccessTokensApi> personalAccessTokens;
    private final LazyValue<GitLabProjectPipelinesApi> pipelines;
    private final LazyValue<GitLabProjectPipelineSchedulesApi> pipelineSchedules;
    private final LazyValue<GitLabProjectPipelineTriggersApi> pipelineTriggers;
    private final LazyValue<GitLabPlanLimitsApi> planLimits;
    private final LazyValue<GitLabProjectAliasesApi> projectAliases;
    private final LazyValue<GitLabProjectBadgesApi> projectBadges;
    private final LazyValue<GitLabProjectCiCdJobTokenScopeApi> projectCiCdJobTokenScope;
    private final LazyValue<GitLabProjectClustersApi> projectClusters;
    private final LazyValue<GitLabProjectForksApi> projectForks;
    private final LazyValue<GitLabProjectImportApi> projectImport;
    private final LazyValue<GitLabProjectImportExportApi> projectImportExport;
    private final LazyValue<GitLabProjectLevelSecureFilesApi> projectLevelSecureFiles;
    private final LazyValue<GitLabProjectLevelVariablesApi> projectLevelVariables;
    private final LazyValue<GitLabProjectMilestonesApi> projectMilestones;
    private final LazyValue<GitLabProjectPushRulesApi> projectPushRules;
    private final LazyValue<GitLabProjectRelationsExportApi> projectRelationsExport;
    private final LazyValue<GitLabProjectRepositoryStorageMovesApi> projectRepositoryStorageMoves;
    private final LazyValue<GitLabProjectsApi> projects;
    private final LazyValue<GitLabProjectSecuritySettingsApi> projectSecuritySettings;
    private final LazyValue<GitLabProjectSnippetsApi> projectSnippets;
    private final LazyValue<GitLabProjectStarringApi> projectStarring;
    private final LazyValue<GitLabProjectStatisticsApi> projectStatistics;
    private final LazyValue<GitLabProjectTemplatesApi> projectTemplates;
    private final LazyValue<GitLabProjectVulnerabilitiesApi> projectVulnerabilities;
    private final LazyValue<GitLabProjectWebhooksApi> projectWebhooks;
    private final LazyValue<GitLabProjectWikisApi> projectWikis;
    private final LazyValue<GitLabProjectProtectedBranchesApi> protectedBranches;
    private final LazyValue<GitLabProjectProtectedContainerRegistryApi> protectedContainerRegistry;
    private final LazyValue<GitLabProjectProtectedEnvironmentsApi> protectedEnvironments;
    private final LazyValue<GitLabProjectProtectedPackagesApi> protectedPackages;
    private final LazyValue<GitLabProjectProtectedTagsApi> protectedTags;
    private final LazyValue<GitLabProjectPullMirroringApi> pullMirroring;
    private final LazyValue<GitLabProjectPypiPackagesApi> pypiPackages;
    private final LazyValue<GitLabProjectReleaseLinksApi> releaseLinks;
    private final LazyValue<GitLabProjectReleasesApi> releases;
    private final LazyValue<GitLabProjectRemoteMirrorsApi> remoteMirrors;
    private final LazyValue<GitLabProjectRepositoriesApi> repositories;
    private final LazyValue<GitLabProjectRepositoryFilesApi> repositoryFiles;
    private final LazyValue<GitLabProjectRepositorySubmodulesApi> repositorySubmodules;
    private final LazyValue<GitLabProjectResourceGroupApi> resourceGroup;
    private final LazyValue<GitLabProjectResourceIterationEventsApi> resourceIterationEvents;
    private final LazyValue<GitLabResourceLabelEventsApi> resourceLabelEvents;
    private final LazyValue<GitLabProjectResourceMilestoneEventsApi> resourceMilestoneEvents;
    private final LazyValue<GitLabResourceStateEventsApi> resourceStateEvents;
    private final LazyValue<GitLabProjectResourceWeightEventsApi> resourceWeightEvents;
    private final LazyValue<GitLabRolloutsApi> rollouts;
    private final LazyValue<GitLabProjectRubyGemsApi> rubyGems;
    private final LazyValue<GitLabRunnerControllersApi> runnerControllers;
    private final LazyValue<GitLabRunnerControllerTokensApi> runnerControllerTokens;
    private final LazyValue<GitLabRunnersApi> runners;
    private final LazyValue<GitLabGroupSamlApi> saml;
    private final LazyValue<GitLabGroupScimApi> scim;
    private final LazyValue<GitLabSearchApi> search;
    private final LazyValue<GitLabSearchAdminApi> searchAdmin;
    private final LazyValue<GitLabServiceAccountsApi> serviceAccounts;
    private final LazyValue<GitLabServiceDataApi> serviceData;
    private final LazyValue<GitLabSettingsApi> settings;
    private final LazyValue<GitLabSidekiqApi> sidekiq;
    private final LazyValue<GitLabSidekiqMetricsApi> sidekiqMetrics;
    private final LazyValue<GitLabSidekiqQueuesAdministrationApi> sidekiqQueuesAdministration;
    private final LazyValue<GitLabSnippetRepositoryStorageMovesApi> snippetRepositoryStorageMoves;
    private final LazyValue<GitLabSoftwareCompositionAnalysisApi> softwareCompositionAnalysis;
    private final LazyValue<GitLabStatisticsApi> statistics;
    private final LazyValue<GitLabSuggestionsApi> suggestions;
    private final LazyValue<GitLabSystemHooksApi> systemHooks;
    private final LazyValue<GitLabProjectTagsApi> tags;
    private final LazyValue<GitLabProjectTerraformModulesApi> terraformModules;
    private final LazyValue<GitLabProjectTerraformStateApi> terraformState;
    private final LazyValue<GitLabTodosApi> todos;
    private final LazyValue<GitLabTokenExchangeApi> tokenExchange;
    private final LazyValue<GitLabTokenInformationApi> tokenInformation;
    private final LazyValue<GitLabTopicsApi> topics;
    private final LazyValue<GitLabUnleashApi> unleash;
    private final LazyValue<GitLabUserApplicationsApi> userApplications;
    private final LazyValue<GitLabUserEmailAddressesApi> userEmailAddresses;
    private final LazyValue<GitLabUserFollowAndUnfollowApi> userFollowAndUnfollow;
    private final LazyValue<GitLabUserModerationApi> userModeration;
    private final LazyValue<GitLabUsersApi> users;
    private final LazyValue<GitLabUserSshAndGpgKeysApi> userSshAndGpgKeys;
    private final LazyValue<GitLabUserTokensApi> userTokens;
    private final LazyValue<GitLabProjectValidateGitlabCiYmlFileApi> validateGitlabCiYmlFile;
    private final LazyValue<GitLabVsCodeApi> vsCode;
    private final LazyValue<GitLabVulnerabilitiesApi> vulnerabilities;
    private final LazyValue<GitLabProjectVulnerabilityFindingsApi> vulnerabilityFindings;
    private final LazyValue<GitLabWebCommitsApi> webCommits;
    private final LazyValue<GitLabWorkItemsApi> workItems;

    @SuppressWarnings("PMD.NcssCount")
    public GitLab(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.accessRequests = new LazyValue<>(() -> new GitLabAccessRequestsApi(caller));
        this.accessTokens = new LazyValue<>(() -> new GitLabAccessTokensApi(caller));
        this.activeContext = new LazyValue<>(() -> new GitLabActiveContextApi(caller));
        this.advancedSearchRollout = new LazyValue<>(() -> new GitLabAdvancedSearchRolloutApi(caller));
        this.agents = new LazyValue<>(() -> new GitLabProjectAgentsApi(caller));
        this.alertManagementAlerts = new LazyValue<>(() -> new GitLabProjectAlertManagementAlertsApi(caller));
        this.analytics = new LazyValue<>(() -> new GitLabAnalyticsApi(caller));
        this.appearance = new LazyValue<>(() -> new GitLabAppearanceApi(caller));
        this.applications = new LazyValue<>(() -> new GitLabApplicationsApi(caller));
        this.attestations = new LazyValue<>(() -> new GitLabProjectAttestationsApi(caller));
        this.auditEvents = new LazyValue<>(() -> new GitLabAuditEventsApi(caller));
        this.authn = new LazyValue<>(() -> new GitLabAuthnApi(caller));
        this.avatar = new LazyValue<>(() -> new GitLabAvatarApi(caller));
        this.batchedBackgroundMigrations = new LazyValue<>(() -> new GitLabBatchedBackgroundMigrationsApi(caller));
        this.branches = new LazyValue<>(() -> new GitLabProjectBranchesApi(caller));
        this.broadcastMessages = new LazyValue<>(() -> new GitLabBroadcastMessagesApi(caller));
        this.cargoPackages = new LazyValue<>(() -> new GitLabProjectCargoPackagesApi(caller));
        this.ciCatalog = new LazyValue<>(() -> new GitLabCiCatalogApi(caller));
        this.clusterDiscoveryCertificateBasedDeprecated =
                new LazyValue<>(() -> new GitLabClusterDiscoveryCertificateBasedDeprecatedApi(caller));
        this.codeReviewAnalytics = new LazyValue<>(() -> new GitLabCodeReviewAnalyticsApi(caller));
        this.codeSearch = new LazyValue<>(() -> new GitLabCodeSearchApi(caller));
        this.codeSnippets = new LazyValue<>(() -> new GitLabCodeSnippetsApi(caller));
        this.codeSuggestions = new LazyValue<>(() -> new GitLabCodeSuggestionsApi(caller));
        this.commits = new LazyValue<>(() -> new GitLabProjectCommitsApi(caller));
        this.complianceAndPolicySettings = new LazyValue<>(() -> new GitLabComplianceAndPolicySettingsApi(caller));
        this.composerDistributions = new LazyValue<>(() -> new GitLabProjectComposerDistributionsApi(caller));
        this.conanV1Distributions = new LazyValue<>(() -> new GitLabProjectConanV1DistributionsApi(caller));
        this.conanV2Distributions = new LazyValue<>(() -> new GitLabProjectConanV2DistributionsApi(caller));
        this.containerRegistry = new LazyValue<>(() -> new GitLabProjectContainerRegistryApi(caller));
        this.containerRegistryProtectionTagRules =
                new LazyValue<>(() -> new GitLabProjectContainerRegistryProtectionTagRulesApi(caller));
        this.customAttributes = new LazyValue<>(() -> new GitLabCustomAttributesApi(caller));
        this.databaseDictionary = new LazyValue<>(() -> new GitLabDatabaseDictionaryApi(caller));
        this.databaseMigrations = new LazyValue<>(() -> new GitLabDatabaseMigrationsApi(caller));
        this.dataManagement = new LazyValue<>(() -> new GitLabDataManagementApi(caller));
        this.debianDistributions = new LazyValue<>(() -> new GitLabDebianDistributionsApi(caller));
        this.debianPackages = new LazyValue<>(() -> new GitLabProjectDebianPackagesApi(caller));
        this.dependencies = new LazyValue<>(() -> new GitLabProjectDependenciesApi(caller));
        this.dependencyListExports = new LazyValue<>(() -> new GitLabDependencyListExportsApi(caller));
        this.dependencyManagement = new LazyValue<>(() -> new GitLabDependencyManagementApi(caller));
        this.dependencyProxy = new LazyValue<>(() -> new GitLabGroupDependencyProxyApi(caller));
        this.deployKeys = new LazyValue<>(() -> new GitLabDeployKeysApi(caller));
        this.deployments = new LazyValue<>(() -> new GitLabProjectDeploymentsApi(caller));
        this.deployTokens = new LazyValue<>(() -> new GitLabDeployTokensApi(caller));
        this.devOpsResearchAndAssessmentDoraMetrics =
                new LazyValue<>(() -> new GitLabDevOpsResearchAndAssessmentDoraMetricsApi(caller));
        this.discussions = new LazyValue<>(() -> new GitLabDiscussionsApi(caller));
        this.dockerfileTemplates = new LazyValue<>(() -> new GitLabDockerfileTemplatesApi(caller));
        this.draftNotes = new LazyValue<>(() -> new GitLabProjectDraftNotesApi(caller));
        this.emojiReactions = new LazyValue<>(() -> new GitLabProjectEmojiReactionsApi(caller));
        this.encryptionKeyRotations = new LazyValue<>(() -> new GitLabEncryptionKeyRotationsApi(caller));
        this.environments = new LazyValue<>(() -> new GitLabProjectEnvironmentsApi(caller));
        this.epicIssues = new LazyValue<>(() -> new GitLabGroupEpicIssuesApi(caller));
        this.epicLinks = new LazyValue<>(() -> new GitLabGroupEpicLinksApi(caller));
        this.epics = new LazyValue<>(() -> new GitLabGroupEpicsApi(caller));
        this.errorTracking = new LazyValue<>(() -> new GitLabProjectErrorTrackingApi(caller));
        this.events = new LazyValue<>(() -> new GitLabEventsApi(caller));
        this.experiments = new LazyValue<>(() -> new GitLabExperimentsApi(caller));
        this.externalStatusChecks = new LazyValue<>(() -> new GitLabProjectExternalStatusChecksApi(caller));
        this.featureFlags = new LazyValue<>(() -> new GitLabFeatureFlagsApi(caller));
        this.featureFlagUserLists = new LazyValue<>(() -> new GitLabProjectFeatureFlagUserListsApi(caller));
        this.freezePeriods = new LazyValue<>(() -> new GitLabProjectFreezePeriodsApi(caller));
        this.generic = new LazyValue<>(() -> new GitLabGenericApi(caller));
        this.geo = new LazyValue<>(() -> new GitLabGeoApi(caller));
        this.geoNodes = new LazyValue<>(() -> new GitLabGeoNodesApi(caller));
        this.geoSites = new LazyValue<>(() -> new GitLabGeoSitesApi(caller));
        this.gitignoreTemplates = new LazyValue<>(() -> new GitLabGitignoreTemplatesApi(caller));
        this.ciCdYamlTemplates = new LazyValue<>(() -> new GitLabCiCdYamlTemplatesApi(caller));
        this.duo = new LazyValue<>(() -> new GitLabDuoApi(caller));
        this.duoAgentPlatformFlows = new LazyValue<>(() -> new GitLabDuoAgentPlatformFlowsApi(caller));
        this.duoChatCompletions = new LazyValue<>(() -> new GitLabDuoChatCompletionsApi(caller));
        this.glql = new LazyValue<>(() -> new GitLabGlqlApi(caller));
        this.googleCloudIntegration = new LazyValue<>(() -> new GitLabProjectGoogleCloudIntegrationApi(caller));
        this.goProxy = new LazyValue<>(() -> new GitLabProjectGoProxyApi(caller));
        this.groupAndProjectMigrationByDirectTransfer =
                new LazyValue<>(() -> new GitLabGroupAndProjectMigrationByDirectTransferApi(caller));
        this.groupApplications = new LazyValue<>(() -> new GitLabGroupApplicationsApi(caller));
        this.groupBadges = new LazyValue<>(() -> new GitLabGroupBadgesApi(caller));
        this.groupEnterpriseUsers = new LazyValue<>(() -> new GitLabGroupEnterpriseUsersApi(caller));
        this.groupEpicBoards = new LazyValue<>(() -> new GitLabGroupEpicBoardsApi(caller));
        this.groupImportAndExport = new LazyValue<>(() -> new GitLabGroupImportAndExportApi(caller));
        this.groupIntegrations = new LazyValue<>(() -> new GitLabGroupIntegrationsApi(caller));
        this.groupIssueBoards = new LazyValue<>(() -> new GitLabGroupIssueBoardsApi(caller));
        this.groupIterations = new LazyValue<>(() -> new GitLabGroupIterationsApi(caller));
        this.groupLabels = new LazyValue<>(() -> new GitLabGroupLabelsApi(caller));
        this.groupLevelProtectedBranches = new LazyValue<>(() -> new GitLabGroupLevelProtectedBranchesApi(caller));
        this.groupLevelProtectedEnvironments =
                new LazyValue<>(() -> new GitLabGroupLevelProtectedEnvironmentsApi(caller));
        this.groupLevelVariables = new LazyValue<>(() -> new GitLabGroupLevelVariablesApi(caller));
        this.groupMarkdownUploads = new LazyValue<>(() -> new GitLabGroupMarkdownUploadsApi(caller));
        this.groupMilestones = new LazyValue<>(() -> new GitLabGroupMilestonesApi(caller));
        this.groupPlaceholderReassignments = new LazyValue<>(() -> new GitLabGroupPlaceholderReassignmentsApi(caller));
        this.groupPushRules = new LazyValue<>(() -> new GitLabGroupPushRulesApi(caller));
        this.groupReleases = new LazyValue<>(() -> new GitLabGroupReleasesApi(caller));
        this.groupRepositoryStorageMoves = new LazyValue<>(() -> new GitLabGroupRepositoryStorageMovesApi(caller));
        this.groups = new LazyValue<>(() -> new GitLabGroupApi(caller));
        this.groupSecuritySettings = new LazyValue<>(() -> new GitLabGroupSecuritySettingsApi(caller));
        this.groupSshCertificates = new LazyValue<>(() -> new GitLabGroupSshCertificatesApi(caller));
        this.groupWebhooks = new LazyValue<>(() -> new GitLabGroupWebhooksApi(caller));
        this.groupWikis = new LazyValue<>(() -> new GitLabGroupWikisApi(caller));
        this.importRepositoryFromBitbucketServer =
                new LazyValue<>(() -> new GitLabImportRepositoryFromBitbucketServerApi(caller));
        this.importRepositoryFromGitHub = new LazyValue<>(() -> new GitLabImportRepositoryFromGitHubApi(caller));
        this.instanceClusters = new LazyValue<>(() -> new GitLabInstanceClustersApi(caller));
        this.instanceLevelCiCdVariables = new LazyValue<>(() -> new GitLabInstanceLevelCiCdVariablesApi(caller));
        this.integrations = new LazyValue<>(() -> new GitLabProjectIntegrationsApi(caller));
        this.invitations = new LazyValue<>(() -> new GitLabInvitationsApi(caller));
        this.issueBoards = new LazyValue<>(() -> new GitLabProjectIssueBoardsApi(caller));
        this.issueLinks = new LazyValue<>(() -> new GitLabProjectIssueLinksApi(caller));
        this.issues = new LazyValue<>(() -> new GitLabIssuesApi(caller));
        this.issuesStatistics = new LazyValue<>(() -> new GitLabIssuesStatisticsApi(caller));
        this.iterations = new LazyValue<>(() -> new GitLabProjectIterationsApi(caller));
        this.jiraConnectSubscriptions = new LazyValue<>(() -> new GitLabJiraConnectSubscriptionsApi(caller));
        this.jiraForgeInstallation = new LazyValue<>(() -> new GitLabJiraForgeInstallationApi(caller));
        this.jiraForgeSubscriptions = new LazyValue<>(() -> new GitLabJiraForgeSubscriptionsApi(caller));
        this.jiraForgeUserDelegation = new LazyValue<>(() -> new GitLabJiraForgeUserDelegationApi(caller));
        this.jobs = new LazyValue<>(() -> new GitLabJobsApi(caller));
        this.jobsArtifacts = new LazyValue<>(() -> new GitLabProjectJobsArtifactsApi(caller));
        this.keys = new LazyValue<>(() -> new GitLabKeysApi(caller));
        this.knowledgeGraph = new LazyValue<>(() -> new GitLabKnowledgeGraphApi(caller));
        this.labels = new LazyValue<>(() -> new GitLabProjectLabelsApi(caller));
        this.ldap = new LazyValue<>(() -> new GitLabLdapApi(caller));
        this.ldapGroupLinks = new LazyValue<>(() -> new GitLabGroupLdapGroupLinksApi(caller));
        this.license = new LazyValue<>(() -> new GitLabLicenseApi(caller));
        this.linkedEpics = new LazyValue<>(() -> new GitLabGroupLinkedEpicsApi(caller));
        this.markdown = new LazyValue<>(() -> new GitLabMarkdownApi(caller));
        this.markdownUploads = new LazyValue<>(() -> new GitLabProjectMarkdownUploadsApi(caller));
        this.mavenRepository = new LazyValue<>(() -> new GitLabProjectMavenRepositoryApi(caller));
        this.mcp = new LazyValue<>(() -> new GitLabMcpApi(caller));
        this.memberRoles = new LazyValue<>(() -> new GitLabGroupMemberRolesApi(caller));
        this.members = new LazyValue<>(() -> new GitLabMembersApi(caller));
        this.mergeRequestApprovals = new LazyValue<>(() -> new GitLabProjectMergeRequestApprovalsApi(caller));
        this.mergeRequestApprovalSettings = new LazyValue<>(() -> new GitLabMergeRequestApprovalSettingsApi(caller));
        this.mergeRequestContextCommits = new LazyValue<>(() -> new GitLabProjectMergeRequestContextCommitsApi(caller));
        this.mergeRequests = new LazyValue<>(() -> new GitLabMergeRequestsApi(caller));
        this.mergeTrains = new LazyValue<>(() -> new GitLabProjectMergeTrainsApi(caller));
        this.metadata = new LazyValue<>(() -> new GitLabProjectMetadataApi(caller));
        this.migrations = new LazyValue<>(() -> new GitLabMigrationsApi(caller));
        this.mobilePushSubscriptions = new LazyValue<>(() -> new GitLabMobilePushSubscriptionsApi(caller));
        this.modelRegistry = new LazyValue<>(() -> new GitLabProjectModelRegistryApi(caller));
        this.namespaces = new LazyValue<>(() -> new GitLabNamespacesApi(caller));
        this.notes = new LazyValue<>(() -> new GitLabNotesApi(caller));
        this.notificationSettings = new LazyValue<>(() -> new GitLabNotificationSettingsApi(caller));
        this.npmRepository = new LazyValue<>(() -> new GitLabProjectNpmRepositoryApi(caller));
        this.nugetPackages = new LazyValue<>(() -> new GitLabProjectNugetPackagesApi(caller));
        this.offlineTransfers = new LazyValue<>(() -> new GitLabOfflineTransfersApi(caller));
        this.openSourceLicenseTemplates = new LazyValue<>(() -> new GitLabOpenSourceLicenseTemplatesApi(caller));
        this.orbit = new LazyValue<>(() -> new GitLabOrbitApi(caller));
        this.organizations = new LazyValue<>(() -> new GitLabOrganizationsApi(caller));
        this.packages = new LazyValue<>(() -> new GitLabProjectPackagesApi(caller));
        this.pagesDomains = new LazyValue<>(() -> new GitLabPagesDomainsApi(caller));
        this.pagesSettings = new LazyValue<>(() -> new GitLabProjectPagesSettingsApi(caller));
        this.personalAccessTokens = new LazyValue<>(() -> new GitLabPersonalAccessTokensApi(caller));
        this.pipelines = new LazyValue<>(() -> new GitLabProjectPipelinesApi(caller));
        this.pipelineSchedules = new LazyValue<>(() -> new GitLabProjectPipelineSchedulesApi(caller));
        this.pipelineTriggers = new LazyValue<>(() -> new GitLabProjectPipelineTriggersApi(caller));
        this.planLimits = new LazyValue<>(() -> new GitLabPlanLimitsApi(caller));
        this.projectAliases = new LazyValue<>(() -> new GitLabProjectAliasesApi(caller));
        this.projectBadges = new LazyValue<>(() -> new GitLabProjectBadgesApi(caller));
        this.projectCiCdJobTokenScope = new LazyValue<>(() -> new GitLabProjectCiCdJobTokenScopeApi(caller));
        this.projectClusters = new LazyValue<>(() -> new GitLabProjectClustersApi(caller));
        this.projectForks = new LazyValue<>(() -> new GitLabProjectForksApi(caller));
        this.projectImport = new LazyValue<>(() -> new GitLabProjectImportApi(caller));
        this.projectImportExport = new LazyValue<>(() -> new GitLabProjectImportExportApi(caller));
        this.projectLevelSecureFiles = new LazyValue<>(() -> new GitLabProjectLevelSecureFilesApi(caller));
        this.projectLevelVariables = new LazyValue<>(() -> new GitLabProjectLevelVariablesApi(caller));
        this.projectMilestones = new LazyValue<>(() -> new GitLabProjectMilestonesApi(caller));
        this.projectPushRules = new LazyValue<>(() -> new GitLabProjectPushRulesApi(caller));
        this.projectRelationsExport = new LazyValue<>(() -> new GitLabProjectRelationsExportApi(caller));
        this.projectRepositoryStorageMoves = new LazyValue<>(() -> new GitLabProjectRepositoryStorageMovesApi(caller));
        this.projects = new LazyValue<>(() -> new GitLabProjectsApi(caller));
        this.projectSecuritySettings = new LazyValue<>(() -> new GitLabProjectSecuritySettingsApi(caller));
        this.projectSnippets = new LazyValue<>(() -> new GitLabProjectSnippetsApi(caller));
        this.projectStarring = new LazyValue<>(() -> new GitLabProjectStarringApi(caller));
        this.projectStatistics = new LazyValue<>(() -> new GitLabProjectStatisticsApi(caller));
        this.projectTemplates = new LazyValue<>(() -> new GitLabProjectTemplatesApi(caller));
        this.projectVulnerabilities = new LazyValue<>(() -> new GitLabProjectVulnerabilitiesApi(caller));
        this.projectWebhooks = new LazyValue<>(() -> new GitLabProjectWebhooksApi(caller));
        this.projectWikis = new LazyValue<>(() -> new GitLabProjectWikisApi(caller));
        this.protectedBranches = new LazyValue<>(() -> new GitLabProjectProtectedBranchesApi(caller));
        this.protectedContainerRegistry = new LazyValue<>(() -> new GitLabProjectProtectedContainerRegistryApi(caller));
        this.protectedEnvironments = new LazyValue<>(() -> new GitLabProjectProtectedEnvironmentsApi(caller));
        this.protectedPackages = new LazyValue<>(() -> new GitLabProjectProtectedPackagesApi(caller));
        this.protectedTags = new LazyValue<>(() -> new GitLabProjectProtectedTagsApi(caller));
        this.pullMirroring = new LazyValue<>(() -> new GitLabProjectPullMirroringApi(caller));
        this.pypiPackages = new LazyValue<>(() -> new GitLabProjectPypiPackagesApi(caller));
        this.releaseLinks = new LazyValue<>(() -> new GitLabProjectReleaseLinksApi(caller));
        this.releases = new LazyValue<>(() -> new GitLabProjectReleasesApi(caller));
        this.remoteMirrors = new LazyValue<>(() -> new GitLabProjectRemoteMirrorsApi(caller));
        this.repositories = new LazyValue<>(() -> new GitLabProjectRepositoriesApi(caller));
        this.repositoryFiles = new LazyValue<>(() -> new GitLabProjectRepositoryFilesApi(caller));
        this.repositorySubmodules = new LazyValue<>(() -> new GitLabProjectRepositorySubmodulesApi(caller));
        this.resourceGroup = new LazyValue<>(() -> new GitLabProjectResourceGroupApi(caller));
        this.resourceIterationEvents = new LazyValue<>(() -> new GitLabProjectResourceIterationEventsApi(caller));
        this.resourceLabelEvents = new LazyValue<>(() -> new GitLabResourceLabelEventsApi(caller));
        this.resourceMilestoneEvents = new LazyValue<>(() -> new GitLabProjectResourceMilestoneEventsApi(caller));
        this.resourceStateEvents = new LazyValue<>(() -> new GitLabResourceStateEventsApi(caller));
        this.resourceWeightEvents = new LazyValue<>(() -> new GitLabProjectResourceWeightEventsApi(caller));
        this.rollouts = new LazyValue<>(() -> new GitLabRolloutsApi(caller));
        this.rubyGems = new LazyValue<>(() -> new GitLabProjectRubyGemsApi(caller));
        this.runnerControllers = new LazyValue<>(() -> new GitLabRunnerControllersApi(caller));
        this.runnerControllerTokens = new LazyValue<>(() -> new GitLabRunnerControllerTokensApi(caller));
        this.runners = new LazyValue<>(() -> new GitLabRunnersApi(caller));
        this.saml = new LazyValue<>(() -> new GitLabGroupSamlApi(caller));
        this.scim = new LazyValue<>(() -> new GitLabGroupScimApi(caller));
        this.search = new LazyValue<>(() -> new GitLabSearchApi(caller));
        this.searchAdmin = new LazyValue<>(() -> new GitLabSearchAdminApi(caller));
        this.serviceAccounts = new LazyValue<>(() -> new GitLabServiceAccountsApi(caller));
        this.serviceData = new LazyValue<>(() -> new GitLabServiceDataApi(caller));
        this.settings = new LazyValue<>(() -> new GitLabSettingsApi(caller));
        this.sidekiq = new LazyValue<>(() -> new GitLabSidekiqApi(caller));
        this.sidekiqMetrics = new LazyValue<>(() -> new GitLabSidekiqMetricsApi(caller));
        this.sidekiqQueuesAdministration = new LazyValue<>(() -> new GitLabSidekiqQueuesAdministrationApi(caller));
        this.snippetRepositoryStorageMoves = new LazyValue<>(() -> new GitLabSnippetRepositoryStorageMovesApi(caller));
        this.softwareCompositionAnalysis = new LazyValue<>(() -> new GitLabSoftwareCompositionAnalysisApi(caller));
        this.statistics = new LazyValue<>(() -> new GitLabStatisticsApi(caller));
        this.suggestions = new LazyValue<>(() -> new GitLabSuggestionsApi(caller));
        this.systemHooks = new LazyValue<>(() -> new GitLabSystemHooksApi(caller));
        this.tags = new LazyValue<>(() -> new GitLabProjectTagsApi(caller));
        this.terraformModules = new LazyValue<>(() -> new GitLabProjectTerraformModulesApi(caller));
        this.terraformState = new LazyValue<>(() -> new GitLabProjectTerraformStateApi(caller));
        this.todos = new LazyValue<>(() -> new GitLabTodosApi(caller));
        this.tokenExchange = new LazyValue<>(() -> new GitLabTokenExchangeApi(caller));
        this.tokenInformation = new LazyValue<>(() -> new GitLabTokenInformationApi(caller));
        this.topics = new LazyValue<>(() -> new GitLabTopicsApi(caller));
        this.unleash = new LazyValue<>(() -> new GitLabUnleashApi(caller));
        this.userApplications = new LazyValue<>(() -> new GitLabUserApplicationsApi(caller));
        this.userEmailAddresses = new LazyValue<>(() -> new GitLabUserEmailAddressesApi(caller));
        this.userFollowAndUnfollow = new LazyValue<>(() -> new GitLabUserFollowAndUnfollowApi(caller));
        this.userModeration = new LazyValue<>(() -> new GitLabUserModerationApi(caller));
        this.users = new LazyValue<>(() -> new GitLabUsersApi(caller));
        this.userSshAndGpgKeys = new LazyValue<>(() -> new GitLabUserSshAndGpgKeysApi(caller));
        this.userTokens = new LazyValue<>(() -> new GitLabUserTokensApi(caller));
        this.validateGitlabCiYmlFile = new LazyValue<>(() -> new GitLabProjectValidateGitlabCiYmlFileApi(caller));
        this.vsCode = new LazyValue<>(() -> new GitLabVsCodeApi(caller));
        this.vulnerabilities = new LazyValue<>(() -> new GitLabVulnerabilitiesApi(caller));
        this.vulnerabilityFindings = new LazyValue<>(() -> new GitLabProjectVulnerabilityFindingsApi(caller));
        this.webCommits = new LazyValue<>(() -> new GitLabWebCommitsApi(caller));
        this.workItems = new LazyValue<>(() -> new GitLabWorkItemsApi(caller));
    }

    public static GitLab of(final GitLabClient client) {
        return new GitLab(GitLabCaller.of(client));
    }

    public GitLabAccessRequestsApi accessRequests() {
        return accessRequests.get();
    }

    public GitLabAccessTokensApi accessTokens() {
        return accessTokens.get();
    }

    public GitLabActiveContextApi activeContext() {
        return activeContext.get();
    }

    public GitLabAdvancedSearchRolloutApi advancedSearchRollout() {
        return advancedSearchRollout.get();
    }

    public GitLabProjectAgentsApi agents() {
        return agents.get();
    }

    public GitLabProjectAlertManagementAlertsApi alertManagementAlerts() {
        return alertManagementAlerts.get();
    }

    public GitLabAnalyticsApi analytics() {
        return analytics.get();
    }

    public GitLabAppearanceApi appearance() {
        return appearance.get();
    }

    public GitLabApplicationsApi applications() {
        return applications.get();
    }

    public GitLabProjectAttestationsApi attestations() {
        return attestations.get();
    }

    public GitLabAuditEventsApi auditEvents() {
        return auditEvents.get();
    }

    public GitLabAuthnApi authn() {
        return authn.get();
    }

    public GitLabAvatarApi avatar() {
        return avatar.get();
    }

    public GitLabBatchedBackgroundMigrationsApi batchedBackgroundMigrations() {
        return batchedBackgroundMigrations.get();
    }

    public GitLabProjectBranchesApi branches() {
        return branches.get();
    }

    public GitLabBroadcastMessagesApi broadcastMessages() {
        return broadcastMessages.get();
    }

    public GitLabProjectCargoPackagesApi cargoPackages() {
        return cargoPackages.get();
    }

    public GitLabCiCatalogApi ciCatalog() {
        return ciCatalog.get();
    }

    public GitLabClusterDiscoveryCertificateBasedDeprecatedApi clusterDiscoveryCertificateBasedDeprecated() {
        return clusterDiscoveryCertificateBasedDeprecated.get();
    }

    public GitLabCodeReviewAnalyticsApi codeReviewAnalytics() {
        return codeReviewAnalytics.get();
    }

    public GitLabCodeSearchApi codeSearch() {
        return codeSearch.get();
    }

    public GitLabCodeSnippetsApi codeSnippets() {
        return codeSnippets.get();
    }

    public GitLabCodeSuggestionsApi codeSuggestions() {
        return codeSuggestions.get();
    }

    public GitLabProjectCommitsApi commits() {
        return commits.get();
    }

    public GitLabComplianceAndPolicySettingsApi complianceAndPolicySettings() {
        return complianceAndPolicySettings.get();
    }

    public GitLabProjectComposerDistributionsApi composerDistributions() {
        return composerDistributions.get();
    }

    public GitLabProjectConanV1DistributionsApi conanV1Distributions() {
        return conanV1Distributions.get();
    }

    public GitLabProjectConanV2DistributionsApi conanV2Distributions() {
        return conanV2Distributions.get();
    }

    public GitLabProjectContainerRegistryApi containerRegistry() {
        return containerRegistry.get();
    }

    public GitLabProjectContainerRegistryProtectionTagRulesApi containerRegistryProtectionTagRules() {
        return containerRegistryProtectionTagRules.get();
    }

    public GitLabCustomAttributesApi customAttributes() {
        return customAttributes.get();
    }

    public GitLabDatabaseDictionaryApi databaseDictionary() {
        return databaseDictionary.get();
    }

    public GitLabDatabaseMigrationsApi databaseMigrations() {
        return databaseMigrations.get();
    }

    public GitLabDataManagementApi dataManagement() {
        return dataManagement.get();
    }

    public GitLabDebianDistributionsApi debianDistributions() {
        return debianDistributions.get();
    }

    public GitLabProjectDebianPackagesApi debianPackages() {
        return debianPackages.get();
    }

    public GitLabProjectDependenciesApi dependencies() {
        return dependencies.get();
    }

    public GitLabDependencyListExportsApi dependencyListExports() {
        return dependencyListExports.get();
    }

    public GitLabDependencyManagementApi dependencyManagement() {
        return dependencyManagement.get();
    }

    public GitLabGroupDependencyProxyApi dependencyProxy() {
        return dependencyProxy.get();
    }

    public GitLabDeployKeysApi deployKeys() {
        return deployKeys.get();
    }

    public GitLabProjectDeploymentsApi deployments() {
        return deployments.get();
    }

    public GitLabDeployTokensApi deployTokens() {
        return deployTokens.get();
    }

    public GitLabDevOpsResearchAndAssessmentDoraMetricsApi devOpsResearchAndAssessmentDoraMetrics() {
        return devOpsResearchAndAssessmentDoraMetrics.get();
    }

    public GitLabDiscussionsApi discussions() {
        return discussions.get();
    }

    public GitLabDockerfileTemplatesApi dockerfileTemplates() {
        return dockerfileTemplates.get();
    }

    public GitLabProjectDraftNotesApi draftNotes() {
        return draftNotes.get();
    }

    public GitLabProjectEmojiReactionsApi emojiReactions() {
        return emojiReactions.get();
    }

    public GitLabEncryptionKeyRotationsApi encryptionKeyRotations() {
        return encryptionKeyRotations.get();
    }

    public GitLabProjectEnvironmentsApi environments() {
        return environments.get();
    }

    public GitLabGroupEpicIssuesApi epicIssues() {
        return epicIssues.get();
    }

    public GitLabGroupEpicLinksApi epicLinks() {
        return epicLinks.get();
    }

    public GitLabGroupEpicsApi epics() {
        return epics.get();
    }

    public GitLabProjectErrorTrackingApi errorTracking() {
        return errorTracking.get();
    }

    public GitLabEventsApi events() {
        return events.get();
    }

    public GitLabExperimentsApi experiments() {
        return experiments.get();
    }

    public GitLabProjectExternalStatusChecksApi externalStatusChecks() {
        return externalStatusChecks.get();
    }

    public GitLabFeatureFlagsApi featureFlags() {
        return featureFlags.get();
    }

    public GitLabProjectFeatureFlagUserListsApi featureFlagUserLists() {
        return featureFlagUserLists.get();
    }

    public GitLabProjectFreezePeriodsApi freezePeriods() {
        return freezePeriods.get();
    }

    public GitLabGenericApi generic() {
        return generic.get();
    }

    public GitLabGeoApi geo() {
        return geo.get();
    }

    public GitLabGeoNodesApi geoNodes() {
        return geoNodes.get();
    }

    public GitLabGeoSitesApi geoSites() {
        return geoSites.get();
    }

    public GitLabGitignoreTemplatesApi gitignoreTemplates() {
        return gitignoreTemplates.get();
    }

    public GitLabCiCdYamlTemplatesApi ciCdYamlTemplates() {
        return ciCdYamlTemplates.get();
    }

    public GitLabDuoApi duo() {
        return duo.get();
    }

    public GitLabDuoAgentPlatformFlowsApi duoAgentPlatformFlows() {
        return duoAgentPlatformFlows.get();
    }

    public GitLabDuoChatCompletionsApi duoChatCompletions() {
        return duoChatCompletions.get();
    }

    public GitLabGlqlApi glql() {
        return glql.get();
    }

    public GitLabProjectGoogleCloudIntegrationApi googleCloudIntegration() {
        return googleCloudIntegration.get();
    }

    public GitLabProjectGoProxyApi goProxy() {
        return goProxy.get();
    }

    public GitLabGroupAndProjectMigrationByDirectTransferApi groupAndProjectMigrationByDirectTransfer() {
        return groupAndProjectMigrationByDirectTransfer.get();
    }

    public GitLabGroupApplicationsApi groupApplications() {
        return groupApplications.get();
    }

    public GitLabGroupBadgesApi groupBadges() {
        return groupBadges.get();
    }

    public GitLabGroupEnterpriseUsersApi groupEnterpriseUsers() {
        return groupEnterpriseUsers.get();
    }

    public GitLabGroupEpicBoardsApi groupEpicBoards() {
        return groupEpicBoards.get();
    }

    public GitLabGroupImportAndExportApi groupImportAndExport() {
        return groupImportAndExport.get();
    }

    public GitLabGroupIntegrationsApi groupIntegrations() {
        return groupIntegrations.get();
    }

    public GitLabGroupIssueBoardsApi groupIssueBoards() {
        return groupIssueBoards.get();
    }

    public GitLabGroupIterationsApi groupIterations() {
        return groupIterations.get();
    }

    public GitLabGroupLabelsApi groupLabels() {
        return groupLabels.get();
    }

    public GitLabGroupLevelProtectedBranchesApi groupLevelProtectedBranches() {
        return groupLevelProtectedBranches.get();
    }

    public GitLabGroupLevelProtectedEnvironmentsApi groupLevelProtectedEnvironments() {
        return groupLevelProtectedEnvironments.get();
    }

    public GitLabGroupLevelVariablesApi groupLevelVariables() {
        return groupLevelVariables.get();
    }

    public GitLabGroupMarkdownUploadsApi groupMarkdownUploads() {
        return groupMarkdownUploads.get();
    }

    public GitLabGroupMilestonesApi groupMilestones() {
        return groupMilestones.get();
    }

    public GitLabGroupPlaceholderReassignmentsApi groupPlaceholderReassignments() {
        return groupPlaceholderReassignments.get();
    }

    public GitLabGroupPushRulesApi groupPushRules() {
        return groupPushRules.get();
    }

    public GitLabGroupReleasesApi groupReleases() {
        return groupReleases.get();
    }

    public GitLabGroupRepositoryStorageMovesApi groupRepositoryStorageMoves() {
        return groupRepositoryStorageMoves.get();
    }

    public GitLabGroupApi groups() {
        return groups.get();
    }

    public GitLabGroupSecuritySettingsApi groupSecuritySettings() {
        return groupSecuritySettings.get();
    }

    public GitLabGroupSshCertificatesApi groupSshCertificates() {
        return groupSshCertificates.get();
    }

    public GitLabGroupWebhooksApi groupWebhooks() {
        return groupWebhooks.get();
    }

    public GitLabGroupWikisApi groupWikis() {
        return groupWikis.get();
    }

    public GitLabImportRepositoryFromBitbucketServerApi importRepositoryFromBitbucketServer() {
        return importRepositoryFromBitbucketServer.get();
    }

    public GitLabImportRepositoryFromGitHubApi importRepositoryFromGitHub() {
        return importRepositoryFromGitHub.get();
    }

    public GitLabInstanceClustersApi instanceClusters() {
        return instanceClusters.get();
    }

    public GitLabInstanceLevelCiCdVariablesApi instanceLevelCiCdVariables() {
        return instanceLevelCiCdVariables.get();
    }

    public GitLabProjectIntegrationsApi integrations() {
        return integrations.get();
    }

    public GitLabInvitationsApi invitations() {
        return invitations.get();
    }

    public GitLabProjectIssueBoardsApi issueBoards() {
        return issueBoards.get();
    }

    public GitLabProjectIssueLinksApi issueLinks() {
        return issueLinks.get();
    }

    public GitLabIssuesApi issues() {
        return issues.get();
    }

    public GitLabIssuesStatisticsApi issuesStatistics() {
        return issuesStatistics.get();
    }

    public GitLabProjectIterationsApi iterations() {
        return iterations.get();
    }

    public GitLabJiraConnectSubscriptionsApi jiraConnectSubscriptions() {
        return jiraConnectSubscriptions.get();
    }

    public GitLabJiraForgeInstallationApi jiraForgeInstallation() {
        return jiraForgeInstallation.get();
    }

    public GitLabJiraForgeSubscriptionsApi jiraForgeSubscriptions() {
        return jiraForgeSubscriptions.get();
    }

    public GitLabJiraForgeUserDelegationApi jiraForgeUserDelegation() {
        return jiraForgeUserDelegation.get();
    }

    public GitLabJobsApi jobs() {
        return jobs.get();
    }

    public GitLabProjectJobsArtifactsApi jobsArtifacts() {
        return jobsArtifacts.get();
    }

    public GitLabKeysApi keys() {
        return keys.get();
    }

    public GitLabKnowledgeGraphApi knowledgeGraph() {
        return knowledgeGraph.get();
    }

    public GitLabProjectLabelsApi labels() {
        return labels.get();
    }

    public GitLabLdapApi ldap() {
        return ldap.get();
    }

    public GitLabGroupLdapGroupLinksApi ldapGroupLinks() {
        return ldapGroupLinks.get();
    }

    public GitLabLicenseApi license() {
        return license.get();
    }

    public GitLabGroupLinkedEpicsApi linkedEpics() {
        return linkedEpics.get();
    }

    public GitLabMarkdownApi markdown() {
        return markdown.get();
    }

    public GitLabProjectMarkdownUploadsApi markdownUploads() {
        return markdownUploads.get();
    }

    public GitLabProjectMavenRepositoryApi mavenRepository() {
        return mavenRepository.get();
    }

    public GitLabMcpApi mcp() {
        return mcp.get();
    }

    public GitLabGroupMemberRolesApi memberRoles() {
        return memberRoles.get();
    }

    public GitLabMembersApi members() {
        return members.get();
    }

    public GitLabProjectMergeRequestApprovalsApi mergeRequestApprovals() {
        return mergeRequestApprovals.get();
    }

    public GitLabMergeRequestApprovalSettingsApi mergeRequestApprovalSettings() {
        return mergeRequestApprovalSettings.get();
    }

    public GitLabProjectMergeRequestContextCommitsApi mergeRequestContextCommits() {
        return mergeRequestContextCommits.get();
    }

    public GitLabMergeRequestsApi mergeRequests() {
        return mergeRequests.get();
    }

    public GitLabProjectMergeTrainsApi mergeTrains() {
        return mergeTrains.get();
    }

    public GitLabProjectMetadataApi metadata() {
        return metadata.get();
    }

    public GitLabMigrationsApi migrations() {
        return migrations.get();
    }

    public GitLabMobilePushSubscriptionsApi mobilePushSubscriptions() {
        return mobilePushSubscriptions.get();
    }

    public GitLabProjectModelRegistryApi modelRegistry() {
        return modelRegistry.get();
    }

    public GitLabNamespacesApi namespaces() {
        return namespaces.get();
    }

    public GitLabNotesApi notes() {
        return notes.get();
    }

    public GitLabNotificationSettingsApi notificationSettings() {
        return notificationSettings.get();
    }

    public GitLabProjectNpmRepositoryApi npmRepository() {
        return npmRepository.get();
    }

    public GitLabProjectNugetPackagesApi nugetPackages() {
        return nugetPackages.get();
    }

    public GitLabOfflineTransfersApi offlineTransfers() {
        return offlineTransfers.get();
    }

    public GitLabOpenSourceLicenseTemplatesApi openSourceLicenseTemplates() {
        return openSourceLicenseTemplates.get();
    }

    public GitLabOrbitApi orbit() {
        return orbit.get();
    }

    public GitLabOrganizationsApi organizations() {
        return organizations.get();
    }

    public GitLabProjectPackagesApi packages() {
        return packages.get();
    }

    public GitLabPagesDomainsApi pagesDomains() {
        return pagesDomains.get();
    }

    public GitLabProjectPagesSettingsApi pagesSettings() {
        return pagesSettings.get();
    }

    public GitLabPersonalAccessTokensApi personalAccessTokens() {
        return personalAccessTokens.get();
    }

    public GitLabProjectPipelinesApi pipelines() {
        return pipelines.get();
    }

    public GitLabProjectPipelineSchedulesApi pipelineSchedules() {
        return pipelineSchedules.get();
    }

    public GitLabProjectPipelineTriggersApi pipelineTriggers() {
        return pipelineTriggers.get();
    }

    public GitLabPlanLimitsApi planLimits() {
        return planLimits.get();
    }

    public GitLabProjectAliasesApi projectAliases() {
        return projectAliases.get();
    }

    public GitLabProjectBadgesApi projectBadges() {
        return projectBadges.get();
    }

    public GitLabProjectCiCdJobTokenScopeApi projectCiCdJobTokenScope() {
        return projectCiCdJobTokenScope.get();
    }

    public GitLabProjectClustersApi projectClusters() {
        return projectClusters.get();
    }

    public GitLabProjectForksApi projectForks() {
        return projectForks.get();
    }

    public GitLabProjectImportApi projectImport() {
        return projectImport.get();
    }

    public GitLabProjectImportExportApi projectImportExport() {
        return projectImportExport.get();
    }

    public GitLabProjectLevelSecureFilesApi projectLevelSecureFiles() {
        return projectLevelSecureFiles.get();
    }

    public GitLabProjectLevelVariablesApi projectLevelVariables() {
        return projectLevelVariables.get();
    }

    public GitLabProjectMilestonesApi projectMilestones() {
        return projectMilestones.get();
    }

    public GitLabProjectPushRulesApi projectPushRules() {
        return projectPushRules.get();
    }

    public GitLabProjectRelationsExportApi projectRelationsExport() {
        return projectRelationsExport.get();
    }

    public GitLabProjectRepositoryStorageMovesApi projectRepositoryStorageMoves() {
        return projectRepositoryStorageMoves.get();
    }

    public GitLabProjectsApi projects() {
        return projects.get();
    }

    public GitLabProjectSecuritySettingsApi projectSecuritySettings() {
        return projectSecuritySettings.get();
    }

    public GitLabProjectSnippetsApi projectSnippets() {
        return projectSnippets.get();
    }

    public GitLabProjectStarringApi projectStarring() {
        return projectStarring.get();
    }

    public GitLabProjectStatisticsApi projectStatistics() {
        return projectStatistics.get();
    }

    public GitLabProjectTemplatesApi projectTemplates() {
        return projectTemplates.get();
    }

    public GitLabProjectVulnerabilitiesApi projectVulnerabilities() {
        return projectVulnerabilities.get();
    }

    public GitLabProjectWebhooksApi projectWebhooks() {
        return projectWebhooks.get();
    }

    public GitLabProjectWikisApi projectWikis() {
        return projectWikis.get();
    }

    public GitLabProjectProtectedBranchesApi protectedBranches() {
        return protectedBranches.get();
    }

    public GitLabProjectProtectedContainerRegistryApi protectedContainerRegistry() {
        return protectedContainerRegistry.get();
    }

    public GitLabProjectProtectedEnvironmentsApi protectedEnvironments() {
        return protectedEnvironments.get();
    }

    public GitLabProjectProtectedPackagesApi protectedPackages() {
        return protectedPackages.get();
    }

    public GitLabProjectProtectedTagsApi protectedTags() {
        return protectedTags.get();
    }

    public GitLabProjectPullMirroringApi pullMirroring() {
        return pullMirroring.get();
    }

    public GitLabProjectPypiPackagesApi pypiPackages() {
        return pypiPackages.get();
    }

    public GitLabProjectReleaseLinksApi releaseLinks() {
        return releaseLinks.get();
    }

    public GitLabProjectReleasesApi releases() {
        return releases.get();
    }

    public GitLabProjectRemoteMirrorsApi remoteMirrors() {
        return remoteMirrors.get();
    }

    public GitLabProjectRepositoriesApi repositories() {
        return repositories.get();
    }

    public GitLabProjectRepositoryFilesApi repositoryFiles() {
        return repositoryFiles.get();
    }

    public GitLabProjectRepositorySubmodulesApi repositorySubmodules() {
        return repositorySubmodules.get();
    }

    public GitLabProjectResourceGroupApi resourceGroup() {
        return resourceGroup.get();
    }

    public GitLabProjectResourceIterationEventsApi resourceIterationEvents() {
        return resourceIterationEvents.get();
    }

    public GitLabResourceLabelEventsApi resourceLabelEvents() {
        return resourceLabelEvents.get();
    }

    public GitLabProjectResourceMilestoneEventsApi resourceMilestoneEvents() {
        return resourceMilestoneEvents.get();
    }

    public GitLabResourceStateEventsApi resourceStateEvents() {
        return resourceStateEvents.get();
    }

    public GitLabProjectResourceWeightEventsApi resourceWeightEvents() {
        return resourceWeightEvents.get();
    }

    public GitLabRolloutsApi rollouts() {
        return rollouts.get();
    }

    public GitLabProjectRubyGemsApi rubyGems() {
        return rubyGems.get();
    }

    public GitLabRunnerControllersApi runnerControllers() {
        return runnerControllers.get();
    }

    public GitLabRunnerControllerTokensApi runnerControllerTokens() {
        return runnerControllerTokens.get();
    }

    public GitLabRunnersApi runners() {
        return runners.get();
    }

    public GitLabGroupSamlApi saml() {
        return saml.get();
    }

    public GitLabGroupScimApi scim() {
        return scim.get();
    }

    public GitLabSearchApi search() {
        return search.get();
    }

    public GitLabSearchAdminApi searchAdmin() {
        return searchAdmin.get();
    }

    public GitLabServiceAccountsApi serviceAccounts() {
        return serviceAccounts.get();
    }

    public GitLabServiceDataApi serviceData() {
        return serviceData.get();
    }

    public GitLabSettingsApi settings() {
        return settings.get();
    }

    public GitLabSidekiqApi sidekiq() {
        return sidekiq.get();
    }

    public GitLabSidekiqMetricsApi sidekiqMetrics() {
        return sidekiqMetrics.get();
    }

    public GitLabSidekiqQueuesAdministrationApi sidekiqQueuesAdministration() {
        return sidekiqQueuesAdministration.get();
    }

    public GitLabSnippetRepositoryStorageMovesApi snippetRepositoryStorageMoves() {
        return snippetRepositoryStorageMoves.get();
    }

    public GitLabSoftwareCompositionAnalysisApi softwareCompositionAnalysis() {
        return softwareCompositionAnalysis.get();
    }

    public GitLabStatisticsApi statistics() {
        return statistics.get();
    }

    public GitLabSuggestionsApi suggestions() {
        return suggestions.get();
    }

    public GitLabSystemHooksApi systemHooks() {
        return systemHooks.get();
    }

    public GitLabProjectTagsApi tags() {
        return tags.get();
    }

    public GitLabProjectTerraformModulesApi terraformModules() {
        return terraformModules.get();
    }

    public GitLabProjectTerraformStateApi terraformState() {
        return terraformState.get();
    }

    public GitLabTodosApi todos() {
        return todos.get();
    }

    public GitLabTokenExchangeApi tokenExchange() {
        return tokenExchange.get();
    }

    public GitLabTokenInformationApi tokenInformation() {
        return tokenInformation.get();
    }

    public GitLabTopicsApi topics() {
        return topics.get();
    }

    public GitLabUnleashApi unleash() {
        return unleash.get();
    }

    public GitLabUserApplicationsApi userApplications() {
        return userApplications.get();
    }

    public GitLabUserEmailAddressesApi userEmailAddresses() {
        return userEmailAddresses.get();
    }

    public GitLabUserFollowAndUnfollowApi userFollowAndUnfollow() {
        return userFollowAndUnfollow.get();
    }

    public GitLabUserModerationApi userModeration() {
        return userModeration.get();
    }

    public GitLabUsersApi users() {
        return users.get();
    }

    public GitLabUserSshAndGpgKeysApi userSshAndGpgKeys() {
        return userSshAndGpgKeys.get();
    }

    public GitLabUserTokensApi userTokens() {
        return userTokens.get();
    }

    public GitLabProjectValidateGitlabCiYmlFileApi validateGitlabCiYmlFile() {
        return validateGitlabCiYmlFile.get();
    }

    public GitLabVsCodeApi vsCode() {
        return vsCode.get();
    }

    public GitLabVulnerabilitiesApi vulnerabilities() {
        return vulnerabilities.get();
    }

    public GitLabProjectVulnerabilityFindingsApi vulnerabilityFindings() {
        return vulnerabilityFindings.get();
    }

    public GitLabWebCommitsApi webCommits() {
        return webCommits.get();
    }

    public GitLabWorkItemsApi workItems() {
        return workItems.get();
    }
}
