package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import java.util.List;
import java.util.Map;

public final class GroupIntegrationsCatalogFixtures {

    private GroupIntegrationsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupGoogleCloudArtifactRegistryPayload groupGoogleCloudArtifactRegistryPayload() {
        return GitLabGroupGoogleCloudArtifactRegistryPayloadBuilder.builder()
                .artifactRegistryProjectId("artifact_registry_project_id")
                .artifactRegistryRepositories("artifact_registry_repositories")
                .artifactRegistryLocation("artifact_registry_location")
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupGoogleCloudWorkloadIdentityFederationPayload
            groupGoogleCloudWorkloadIdentityFederationPayload() {
        return GitLabGroupGoogleCloudWorkloadIdentityFederationPayloadBuilder.builder()
                .workloadIdentityFederationProjectId("workload_identity_federation_project_id")
                .workloadIdentityFederationProjectNumber("workload_identity_federation_project_number")
                .workloadIdentityPoolId("workload_identity_pool_id")
                .workloadIdentityPoolProviderId("workload_identity_pool_provider_id")
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsAppleAppStorePayload groupIntegrationsAppleAppStorePayload() {
        return GitLabGroupIntegrationsAppleAppStorePayloadBuilder.builder()
                .appStoreIssuerId("app_store_issuer_id")
                .appStoreKeyId("app_store_key_id")
                .appStorePrivateKeyFileName("app_store_private_key_file_name")
                .appStorePrivateKey("app_store_private_key")
                .appStoreProtectedRefs(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsAsanaPayload groupIntegrationsAsanaPayload() {
        return GitLabGroupIntegrationsAsanaPayloadBuilder.builder()
                .apiKey("api_key")
                .restrictToBranch("restrict_to_branch")
                .pushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsAssemblaPayload groupIntegrationsAssemblaPayload() {
        return GitLabGroupIntegrationsAssemblaPayloadBuilder.builder()
                .token("token")
                .subdomain("subdomain")
                .pushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsBambooPayload groupIntegrationsBambooPayload() {
        return GitLabGroupIntegrationsBambooPayloadBuilder.builder()
                .enableSslVerification(true)
                .bambooUrl("bamboo_url")
                .buildKey("build_key")
                .username("username")
                .password("password")
                .pushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsBugzillaPayload groupIntegrationsBugzillaPayload() {
        return GitLabGroupIntegrationsBugzillaPayloadBuilder.builder()
                .projectUrl("project_url")
                .issuesUrl("issues_url")
                .newIssueUrl("new_issue_url")
                .pushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsBuildkitePayload groupIntegrationsBuildkitePayload() {
        return GitLabGroupIntegrationsBuildkitePayloadBuilder.builder()
                .projectUrl("project_url")
                .token("token")
                .enableSslVerification(true)
                .pushEvents(true)
                .mergeRequestsEvents(true)
                .tagPushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsCampfirePayload groupIntegrationsCampfirePayload() {
        return GitLabGroupIntegrationsCampfirePayloadBuilder.builder()
                .token("token")
                .subdomain("subdomain")
                .room("room")
                .pushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsClickupPayload groupIntegrationsClickupPayload() {
        return GitLabGroupIntegrationsClickupPayloadBuilder.builder()
                .projectUrl("project_url")
                .issuesUrl("issues_url")
                .pushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsConfluencePayload groupIntegrationsConfluencePayload() {
        return GitLabGroupIntegrationsConfluencePayloadBuilder.builder()
                .confluenceUrl("confluence_url")
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsCustomIssueTrackerPayload groupIntegrationsCustomIssueTrackerPayload() {
        return GitLabGroupIntegrationsCustomIssueTrackerPayloadBuilder.builder()
                .projectUrl("project_url")
                .issuesUrl("issues_url")
                .newIssueUrl("new_issue_url")
                .pushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsDatadogPayload groupIntegrationsDatadogPayload() {
        return GitLabGroupIntegrationsDatadogPayloadBuilder.builder()
                .datadogSite("datadog_site")
                .apiUrl("api_url")
                .apiKey("api_key")
                .datadogCiVisibility(true)
                .archiveTraceEvents(true)
                .datadogExcludePipelineVariables(true)
                .datadogService("datadog_service")
                .datadogEnv("datadog_env")
                .datadogTags("datadog_tags")
                .pipelineEvents(true)
                .buildEvents(true)
                .pushEvents(true)
                .mergeRequestsEvents(true)
                .noteEvents(true)
                .tagPushEvents(true)
                .subgroupEvents(true)
                .projectEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsDiffblueCoverPayload groupIntegrationsDiffblueCoverPayload() {
        return GitLabGroupIntegrationsDiffblueCoverPayloadBuilder.builder()
                .diffblueLicenseKey("diffblue_license_key")
                .diffblueAccessTokenName("diffblue_access_token_name")
                .diffblueAccessTokenSecret("diffblue_access_token_secret")
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsDiscordPayload groupIntegrationsDiscordPayload() {
        return GitLabGroupIntegrationsDiscordPayloadBuilder.builder()
                .webhook("webhook")
                .notifyOnlyBrokenPipelines(true)
                .notifyOnlyWhenPipelineStatusChanges(true)
                .branchesToBeNotified("branches_to_be_notified")
                .pushChannel("push_channel")
                .issueChannel("issue_channel")
                .incidentChannel("incident_channel")
                .alertChannel("alert_channel")
                .confidentialIssueChannel("confidential_issue_channel")
                .mergeRequestChannel("merge_request_channel")
                .noteChannel("note_channel")
                .confidentialNoteChannel("confidential_note_channel")
                .tagPushChannel("tag_push_channel")
                .deploymentChannel("deployment_channel")
                .pipelineChannel("pipeline_channel")
                .wikiPageChannel("wiki_page_channel")
                .vulnerabilityChannel("vulnerability_channel")
                .pushEvents(true)
                .issuesEvents(true)
                .confidentialIssuesEvents(true)
                .workItemEvents(true)
                .confidentialWorkItemEvents(true)
                .mergeRequestsEvents(true)
                .noteEvents(true)
                .confidentialNoteEvents(true)
                .tagPushEvents(true)
                .pipelineEvents(true)
                .wikiPageEvents(true)
                .deploymentEvents(true)
                .useInheritedSettings(true)
                .filter(Map.of("key", "value"))
                .build();
    }

    public static GitLabGroupIntegrationsDroneCiPayload groupIntegrationsDroneCiPayload() {
        return GitLabGroupIntegrationsDroneCiPayloadBuilder.builder()
                .enableSslVerification(true)
                .droneUrl("drone_url")
                .token("token")
                .pushEvents(true)
                .mergeRequestsEvents(true)
                .tagPushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsEmailsOnPushPayload groupIntegrationsEmailsOnPushPayload() {
        return GitLabGroupIntegrationsEmailsOnPushPayloadBuilder.builder()
                .sendFromCommitterEmail(true)
                .disableDiffs(true)
                .branchesToBeNotified("branches_to_be_notified")
                .recipients("recipients")
                .pushEvents(true)
                .tagPushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsEwmPayload groupIntegrationsEwmPayload() {
        return GitLabGroupIntegrationsEwmPayloadBuilder.builder()
                .projectUrl("project_url")
                .issuesUrl("issues_url")
                .newIssueUrl("new_issue_url")
                .pushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsExternalWikiPayload groupIntegrationsExternalWikiPayload() {
        return GitLabGroupIntegrationsExternalWikiPayloadBuilder.builder()
                .externalWikiUrl("external_wiki_url")
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsGitGuardianPayload groupIntegrationsGitGuardianPayload() {
        return GitLabGroupIntegrationsGitGuardianPayloadBuilder.builder()
                .apiUrl("api_url")
                .token("token")
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsGithubPayload groupIntegrationsGithubPayload() {
        return GitLabGroupIntegrationsGithubPayloadBuilder.builder()
                .token("token")
                .repositoryUrl("repository_url")
                .staticContext(true)
                .pipelineEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsGitlabSlackApplicationPayload
            groupIntegrationsGitlabSlackApplicationPayload() {
        return GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder.builder()
                .channel("channel")
                .notifyOnlyBrokenPipelines(true)
                .notifyOnlyWhenPipelineStatusChanges(true)
                .branchesToBeNotified("branches_to_be_notified")
                .labelsToBeNotified("labels_to_be_notified")
                .labelsToBeNotifiedBehavior("labels_to_be_notified_behavior")
                .pushChannel("push_channel")
                .issueChannel("issue_channel")
                .incidentChannel("incident_channel")
                .alertChannel("alert_channel")
                .confidentialIssueChannel("confidential_issue_channel")
                .mergeRequestChannel("merge_request_channel")
                .noteChannel("note_channel")
                .confidentialNoteChannel("confidential_note_channel")
                .tagPushChannel("tag_push_channel")
                .deploymentChannel("deployment_channel")
                .pipelineChannel("pipeline_channel")
                .wikiPageChannel("wiki_page_channel")
                .vulnerabilityChannel("vulnerability_channel")
                .pushEvents(true)
                .issuesEvents(true)
                .confidentialIssuesEvents(true)
                .mergeRequestsEvents(true)
                .noteEvents(true)
                .confidentialNoteEvents(true)
                .tagPushEvents(true)
                .pipelineEvents(true)
                .wikiPageEvents(true)
                .deploymentEvents(true)
                .incidentEvents(true)
                .workItemEvents(true)
                .confidentialWorkItemEvents(true)
                .vulnerabilityEvents(true)
                .alertEvents(true)
                .useInheritedSettings(true)
                .filter(Map.of("key", "value"))
                .build();
    }

    public static GitLabGroupIntegrationsGooglePlayPayload groupIntegrationsGooglePlayPayload() {
        return GitLabGroupIntegrationsGooglePlayPayloadBuilder.builder()
                .packageName("package_name")
                .serviceAccountKeyFileName("service_account_key_file_name")
                .serviceAccountKey("service_account_key")
                .googlePlayProtectedRefs(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsHangoutsChatPayload groupIntegrationsHangoutsChatPayload() {
        return GitLabGroupIntegrationsHangoutsChatPayloadBuilder.builder()
                .webhook("webhook")
                .notifyOnlyBrokenPipelines(true)
                .notifyOnlyWhenPipelineStatusChanges(true)
                .branchesToBeNotified("branches_to_be_notified")
                .pushEvents(true)
                .issuesEvents(true)
                .confidentialIssuesEvents(true)
                .workItemEvents(true)
                .confidentialWorkItemEvents(true)
                .mergeRequestsEvents(true)
                .noteEvents(true)
                .confidentialNoteEvents(true)
                .tagPushEvents(true)
                .pipelineEvents(true)
                .wikiPageEvents(true)
                .useInheritedSettings(true)
                .filter(Map.of("key", "value"))
                .build();
    }

    public static GitLabGroupIntegrationsHarborPayload groupIntegrationsHarborPayload() {
        return GitLabGroupIntegrationsHarborPayloadBuilder.builder()
                .url("url")
                .projectName("project_name")
                .username("username")
                .password("password")
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsIrkerPayload groupIntegrationsIrkerPayload() {
        return GitLabGroupIntegrationsIrkerPayloadBuilder.builder()
                .serverHost("server_host")
                .serverPort(1)
                .defaultIrcUri("default_irc_uri")
                .recipients("recipients")
                .colorizeMessages(true)
                .pushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsJenkinsPayload groupIntegrationsJenkinsPayload() {
        return GitLabGroupIntegrationsJenkinsPayloadBuilder.builder()
                .enableSslVerification(true)
                .jenkinsUrl("jenkins_url")
                .projectName("project_name")
                .username("username")
                .password("password")
                .pushEvents(true)
                .mergeRequestsEvents(true)
                .tagPushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsJiraCloudAppPayload groupIntegrationsJiraCloudAppPayload() {
        return GitLabGroupIntegrationsJiraCloudAppPayloadBuilder.builder()
                .jiraCloudAppServiceIds("jira_cloud_app_service_ids")
                .jiraCloudAppEnableDeploymentGating(true)
                .jiraCloudAppDeploymentGatingEnvironments("jira_cloud_app_deployment_gating_environments")
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsJiraPayload groupIntegrationsJiraPayload() {
        return GitLabGroupIntegrationsJiraPayloadBuilder.builder()
                .url("url")
                .apiUrl("api_url")
                .jiraAuthType(1)
                .username("username")
                .password("password")
                .jiraIssueRegex("jira_issue_regex")
                .jiraIssuePrefix("jira_issue_prefix")
                .jiraIssueTransitionId("jira_issue_transition_id")
                .issuesEnabled("issues_enabled")
                .projectKeys(List.of("project_key"))
                .vulnerabilitiesEnabled(true)
                .vulnerabilitiesIssuetype("vulnerabilities_issuetype")
                .projectKey("project_key")
                .customizeJiraIssueEnabled(true)
                .jiraCheckEnabled(true)
                .jiraExistsCheckEnabled(true)
                .jiraAssigneeCheckEnabled(true)
                .jiraStatusCheckEnabled(true)
                .jiraAllowedStatusesAsString("jira_allowed_statuses_as_string")
                .commentOnEventEnabled(true)
                .commitEvents(true)
                .mergeRequestsEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsLinearPayload groupIntegrationsLinearPayload() {
        return GitLabGroupIntegrationsLinearPayloadBuilder.builder()
                .workspaceUrl("workspace_url")
                .pushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsMatrixPayload groupIntegrationsMatrixPayload() {
        return GitLabGroupIntegrationsMatrixPayloadBuilder.builder()
                .hostname("hostname")
                .token("token")
                .room("room")
                .notifyOnlyBrokenPipelines(true)
                .notifyOnlyWhenPipelineStatusChanges(true)
                .branchesToBeNotified("branches_to_be_notified")
                .pushEvents(true)
                .issuesEvents(true)
                .confidentialIssuesEvents(true)
                .mergeRequestsEvents(true)
                .noteEvents(true)
                .confidentialNoteEvents(true)
                .tagPushEvents(true)
                .pipelineEvents(true)
                .wikiPageEvents(true)
                .incidentEvents(true)
                .workItemEvents(true)
                .confidentialWorkItemEvents(true)
                .vulnerabilityEvents(true)
                .useInheritedSettings(true)
                .filter(Map.of("key", "value"))
                .build();
    }

    public static GitLabGroupIntegrationsMattermostPayload groupIntegrationsMattermostPayload() {
        return GitLabGroupIntegrationsMattermostPayloadBuilder.builder()
                .webhook("webhook")
                .username("username")
                .channel("channel")
                .notifyOnlyBrokenPipelines(true)
                .notifyOnlyWhenPipelineStatusChanges(true)
                .branchesToBeNotified("branches_to_be_notified")
                .labelsToBeNotified("labels_to_be_notified")
                .labelsToBeNotifiedBehavior("labels_to_be_notified_behavior")
                .pushChannel("push_channel")
                .issueChannel("issue_channel")
                .incidentChannel("incident_channel")
                .alertChannel("alert_channel")
                .confidentialIssueChannel("confidential_issue_channel")
                .mergeRequestChannel("merge_request_channel")
                .noteChannel("note_channel")
                .confidentialNoteChannel("confidential_note_channel")
                .tagPushChannel("tag_push_channel")
                .deploymentChannel("deployment_channel")
                .pipelineChannel("pipeline_channel")
                .wikiPageChannel("wiki_page_channel")
                .vulnerabilityChannel("vulnerability_channel")
                .pushEvents(true)
                .issuesEvents(true)
                .confidentialIssuesEvents(true)
                .mergeRequestsEvents(true)
                .noteEvents(true)
                .confidentialNoteEvents(true)
                .tagPushEvents(true)
                .pipelineEvents(true)
                .wikiPageEvents(true)
                .deploymentEvents(true)
                .incidentEvents(true)
                .workItemEvents(true)
                .confidentialWorkItemEvents(true)
                .vulnerabilityEvents(true)
                .useInheritedSettings(true)
                .filter(Map.of("key", "value"))
                .build();
    }

    public static GitLabGroupIntegrationsMattermostSlashCommandsPayload
            groupIntegrationsMattermostSlashCommandsPayload() {
        return GitLabGroupIntegrationsMattermostSlashCommandsPayloadBuilder.builder()
                .token("token")
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsMicrosoftTeamsPayload groupIntegrationsMicrosoftTeamsPayload() {
        return GitLabGroupIntegrationsMicrosoftTeamsPayloadBuilder.builder()
                .webhook("webhook")
                .notifyOnlyBrokenPipelines(true)
                .notifyOnlyWhenPipelineStatusChanges(true)
                .branchesToBeNotified("branches_to_be_notified")
                .pushEvents(true)
                .issuesEvents(true)
                .confidentialIssuesEvents(true)
                .workItemEvents(true)
                .confidentialWorkItemEvents(true)
                .mergeRequestsEvents(true)
                .noteEvents(true)
                .confidentialNoteEvents(true)
                .tagPushEvents(true)
                .pipelineEvents(true)
                .wikiPageEvents(true)
                .useInheritedSettings(true)
                .filter(Map.of("key", "value"))
                .build();
    }

    public static GitLabGroupIntegrationsMockCiPayload groupIntegrationsMockCiPayload() {
        return GitLabGroupIntegrationsMockCiPayloadBuilder.builder()
                .enableSslVerification(true)
                .mockServiceUrl("mock_service_url")
                .pushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsMockMonitoringPayload groupIntegrationsMockMonitoringPayload() {
        return GitLabGroupIntegrationsMockMonitoringPayloadBuilder.builder()
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsPackagistPayload groupIntegrationsPackagistPayload() {
        return GitLabGroupIntegrationsPackagistPayloadBuilder.builder()
                .username("username")
                .token("token")
                .server("server")
                .pushEvents(true)
                .mergeRequestsEvents(true)
                .tagPushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsPhorgePayload groupIntegrationsPhorgePayload() {
        return GitLabGroupIntegrationsPhorgePayloadBuilder.builder()
                .projectUrl("project_url")
                .issuesUrl("issues_url")
                .pushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsPipelinesEmailPayload groupIntegrationsPipelinesEmailPayload() {
        return GitLabGroupIntegrationsPipelinesEmailPayloadBuilder.builder()
                .recipients("recipients")
                .notifyOnlyBrokenPipelines(true)
                .notifyOnlyWhenPipelineStatusChanges(true)
                .notifyOnlyDefaultBranch(true)
                .branchesToBeNotified("branches_to_be_notified")
                .notifyChildPipelines(true)
                .pipelineEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsPivotaltrackerPayload groupIntegrationsPivotaltrackerPayload() {
        return GitLabGroupIntegrationsPivotaltrackerPayloadBuilder.builder()
                .token("token")
                .restrictToBranch("restrict_to_branch")
                .pushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsPumblePayload groupIntegrationsPumblePayload() {
        return GitLabGroupIntegrationsPumblePayloadBuilder.builder()
                .webhook("webhook")
                .notifyOnlyBrokenPipelines(true)
                .notifyOnlyWhenPipelineStatusChanges(true)
                .branchesToBeNotified("branches_to_be_notified")
                .pushEvents(true)
                .issuesEvents(true)
                .confidentialIssuesEvents(true)
                .workItemEvents(true)
                .confidentialWorkItemEvents(true)
                .mergeRequestsEvents(true)
                .noteEvents(true)
                .confidentialNoteEvents(true)
                .tagPushEvents(true)
                .pipelineEvents(true)
                .wikiPageEvents(true)
                .useInheritedSettings(true)
                .filter(Map.of("key", "value"))
                .build();
    }

    public static GitLabGroupIntegrationsPushoverPayload groupIntegrationsPushoverPayload() {
        return GitLabGroupIntegrationsPushoverPayloadBuilder.builder()
                .apiKey("api_key")
                .userKey("user_key")
                .device("device")
                .priority("priority")
                .sound("sound")
                .pushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsRedminePayload groupIntegrationsRedminePayload() {
        return GitLabGroupIntegrationsRedminePayloadBuilder.builder()
                .projectUrl("project_url")
                .issuesUrl("issues_url")
                .newIssueUrl("new_issue_url")
                .pushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsSlackPayload groupIntegrationsSlackPayload() {
        return GitLabGroupIntegrationsSlackPayloadBuilder.builder()
                .webhook("webhook")
                .username("username")
                .channel("channel")
                .notifyOnlyBrokenPipelines(true)
                .notifyOnlyWhenPipelineStatusChanges(true)
                .branchesToBeNotified("branches_to_be_notified")
                .labelsToBeNotified("labels_to_be_notified")
                .labelsToBeNotifiedBehavior("labels_to_be_notified_behavior")
                .pushChannel("push_channel")
                .issueChannel("issue_channel")
                .incidentChannel("incident_channel")
                .alertChannel("alert_channel")
                .confidentialIssueChannel("confidential_issue_channel")
                .mergeRequestChannel("merge_request_channel")
                .noteChannel("note_channel")
                .confidentialNoteChannel("confidential_note_channel")
                .tagPushChannel("tag_push_channel")
                .deploymentChannel("deployment_channel")
                .pipelineChannel("pipeline_channel")
                .wikiPageChannel("wiki_page_channel")
                .vulnerabilityChannel("vulnerability_channel")
                .pushEvents(true)
                .issuesEvents(true)
                .confidentialIssuesEvents(true)
                .mergeRequestsEvents(true)
                .noteEvents(true)
                .confidentialNoteEvents(true)
                .tagPushEvents(true)
                .pipelineEvents(true)
                .wikiPageEvents(true)
                .deploymentEvents(true)
                .incidentEvents(true)
                .workItemEvents(true)
                .confidentialWorkItemEvents(true)
                .vulnerabilityEvents(true)
                .alertEvents(true)
                .useInheritedSettings(true)
                .filter(Map.of("key", "value"))
                .build();
    }

    public static GitLabGroupIntegrationsSquashTmPayload groupIntegrationsSquashTmPayload() {
        return GitLabGroupIntegrationsSquashTmPayloadBuilder.builder()
                .url("url")
                .token("token")
                .issuesEvents(true)
                .confidentialIssuesEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsTeamcityPayload groupIntegrationsTeamcityPayload() {
        return GitLabGroupIntegrationsTeamcityPayloadBuilder.builder()
                .enableSslVerification(true)
                .teamcityUrl("teamcity_url")
                .buildType("build_type")
                .username("username")
                .password("password")
                .pushEvents(true)
                .mergeRequestsEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsTelegramPayload groupIntegrationsTelegramPayload() {
        return GitLabGroupIntegrationsTelegramPayloadBuilder.builder()
                .hostname("hostname")
                .token("token")
                .room("room")
                .thread("thread")
                .notifyOnlyBrokenPipelines(true)
                .notifyOnlyWhenPipelineStatusChanges(true)
                .branchesToBeNotified("branches_to_be_notified")
                .disableLinkPreviews(true)
                .pushEvents(true)
                .issuesEvents(true)
                .confidentialIssuesEvents(true)
                .mergeRequestsEvents(true)
                .noteEvents(true)
                .confidentialNoteEvents(true)
                .tagPushEvents(true)
                .pipelineEvents(true)
                .wikiPageEvents(true)
                .incidentEvents(true)
                .workItemEvents(true)
                .confidentialWorkItemEvents(true)
                .vulnerabilityEvents(true)
                .useInheritedSettings(true)
                .filter(Map.of("key", "value"))
                .build();
    }

    public static GitLabGroupIntegrationsUnifyCircuitPayload groupIntegrationsUnifyCircuitPayload() {
        return GitLabGroupIntegrationsUnifyCircuitPayloadBuilder.builder()
                .webhook("webhook")
                .notifyOnlyBrokenPipelines(true)
                .notifyOnlyWhenPipelineStatusChanges(true)
                .branchesToBeNotified("branches_to_be_notified")
                .pushEvents(true)
                .issuesEvents(true)
                .confidentialIssuesEvents(true)
                .workItemEvents(true)
                .confidentialWorkItemEvents(true)
                .mergeRequestsEvents(true)
                .noteEvents(true)
                .confidentialNoteEvents(true)
                .tagPushEvents(true)
                .pipelineEvents(true)
                .wikiPageEvents(true)
                .useInheritedSettings(true)
                .filter(Map.of("key", "value"))
                .build();
    }

    public static GitLabGroupIntegrationsWebexTeamsPayload groupIntegrationsWebexTeamsPayload() {
        return GitLabGroupIntegrationsWebexTeamsPayloadBuilder.builder()
                .webhook("webhook")
                .notifyOnlyBrokenPipelines(true)
                .notifyOnlyWhenPipelineStatusChanges(true)
                .branchesToBeNotified("branches_to_be_notified")
                .pushEvents(true)
                .issuesEvents(true)
                .confidentialIssuesEvents(true)
                .workItemEvents(true)
                .confidentialWorkItemEvents(true)
                .mergeRequestsEvents(true)
                .noteEvents(true)
                .confidentialNoteEvents(true)
                .tagPushEvents(true)
                .pipelineEvents(true)
                .wikiPageEvents(true)
                .useInheritedSettings(true)
                .filter(Map.of("key", "value"))
                .build();
    }

    public static GitLabGroupIntegrationsWorkdayPayload groupIntegrationsWorkdayPayload() {
        return GitLabGroupIntegrationsWorkdayPayloadBuilder.builder()
                .peopleReportUrl("people_report_url")
                .workforceUnitsReportUrl("workforce_units_report_url")
                .tokenUrl("token_url")
                .clientId("client_id")
                .clientSecret("client_secret")
                .refreshToken("refresh_token")
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsYoutrackPayload groupIntegrationsYoutrackPayload() {
        return GitLabGroupIntegrationsYoutrackPayloadBuilder.builder()
                .projectUrl("project_url")
                .issuesUrl("issues_url")
                .pushEvents(true)
                .useInheritedSettings(true)
                .build();
    }

    public static GitLabGroupIntegrationsZentaoPayload groupIntegrationsZentaoPayload() {
        return GitLabGroupIntegrationsZentaoPayloadBuilder.builder()
                .url("url")
                .apiUrl("api_url")
                .apiToken("api_token")
                .zentaoProductXid("zentao_product_xid")
                .useInheritedSettings(true)
                .build();
    }
}
