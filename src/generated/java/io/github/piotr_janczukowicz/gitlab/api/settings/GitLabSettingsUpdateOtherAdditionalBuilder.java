package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateOtherAdditionalBuilder {

    private String cubeApiBaseUrl;
    private String cubeApiKey;
    private String toolApprovalForSessionEnabled;
    private String toolApprovalForSessionAvailability;
    private String foundationalAgentsDefaultEnabled;
    private String foundationalAgentsStatuses;
    private String epicMoveListLimit;
    private String policyStoreExperimentEnabled;
    private String fetchObservabilityAlertsFromCloud;
    private String elasticMigrationWorkerEnabled;
    private String displayGitlabCreditsUserData;
    private String vacProjectIdsRaw;
    private Integer participantWalkSecondsLimit;
    private Integer repositoryReadRequestLimit;
    private Integer repositoryReadRequestLimitUnauthenticated;
    private Integer repositoryReadRequestLimitUnauthenticatedPerNamespace;
    private Boolean aiGovernanceEnabled;
    private Boolean aiAuditEventsStorageEnabled;
    private Boolean aiGovernanceDapDashboardEnabled;
    private Boolean aiGovernanceExternalAgentsDashboardEnabled;
    private Boolean aiGovernanceMcpAuditingEnabled;
    private Integer valueStreamStageMetricsLimit;
    private Integer bitbucketServerImportLimit;
    private Integer giteaImportLimit;
    private Integer vulnerabilityBulkDismissPerMinuteLimit;
    private Integer vulnerabilityBulkDismissPerHourLimit;
    private Integer vulnerabilitySeverityOverridePerMinuteLimit;
    private Integer vulnerabilitySeverityOverridePerHourLimit;
    private Integer thirdPartyAgentsDirectAccessLimit;
    private Integer workItemLinkCreateLimit;
    private GitLabSettingsUpdateMldsa44Ed25519KeyRestriction mldsa44Ed25519KeyRestriction;
    private Integer dependencyFirewallCacheEvaluationLimit;
    private Integer dependencyFirewallEvaluationLimit;

    private GitLabSettingsUpdateOtherAdditionalBuilder() {}

    public static GitLabSettingsUpdateOtherAdditionalBuilder builder() {
        return new GitLabSettingsUpdateOtherAdditionalBuilder();
    }

    public static GitLabSettingsUpdateOtherAdditionalBuilder builder(final GitLabSettingsUpdateOtherAdditional from) {
        return new GitLabSettingsUpdateOtherAdditionalBuilder()
                .cubeApiBaseUrl(from.cubeApiBaseUrl())
                .cubeApiKey(from.cubeApiKey())
                .toolApprovalForSessionEnabled(from.toolApprovalForSessionEnabled())
                .toolApprovalForSessionAvailability(from.toolApprovalForSessionAvailability())
                .foundationalAgentsDefaultEnabled(from.foundationalAgentsDefaultEnabled())
                .foundationalAgentsStatuses(from.foundationalAgentsStatuses())
                .epicMoveListLimit(from.epicMoveListLimit())
                .policyStoreExperimentEnabled(from.policyStoreExperimentEnabled())
                .fetchObservabilityAlertsFromCloud(from.fetchObservabilityAlertsFromCloud())
                .elasticMigrationWorkerEnabled(from.elasticMigrationWorkerEnabled())
                .displayGitlabCreditsUserData(from.displayGitlabCreditsUserData())
                .vacProjectIdsRaw(from.vacProjectIdsRaw())
                .participantWalkSecondsLimit(from.participantWalkSecondsLimit())
                .repositoryReadRequestLimit(from.repositoryReadRequestLimit())
                .repositoryReadRequestLimitUnauthenticated(from.repositoryReadRequestLimitUnauthenticated())
                .repositoryReadRequestLimitUnauthenticatedPerNamespace(from.repositoryReadRequestLimitUnauthenticatedPerNamespace())
                .aiGovernanceEnabled(from.aiGovernanceEnabled())
                .aiAuditEventsStorageEnabled(from.aiAuditEventsStorageEnabled())
                .aiGovernanceDapDashboardEnabled(from.aiGovernanceDapDashboardEnabled())
                .aiGovernanceExternalAgentsDashboardEnabled(from.aiGovernanceExternalAgentsDashboardEnabled())
                .aiGovernanceMcpAuditingEnabled(from.aiGovernanceMcpAuditingEnabled())
                .valueStreamStageMetricsLimit(from.valueStreamStageMetricsLimit())
                .bitbucketServerImportLimit(from.bitbucketServerImportLimit())
                .giteaImportLimit(from.giteaImportLimit())
                .vulnerabilityBulkDismissPerMinuteLimit(from.vulnerabilityBulkDismissPerMinuteLimit())
                .vulnerabilityBulkDismissPerHourLimit(from.vulnerabilityBulkDismissPerHourLimit())
                .vulnerabilitySeverityOverridePerMinuteLimit(from.vulnerabilitySeverityOverridePerMinuteLimit())
                .vulnerabilitySeverityOverridePerHourLimit(from.vulnerabilitySeverityOverridePerHourLimit())
                .thirdPartyAgentsDirectAccessLimit(from.thirdPartyAgentsDirectAccessLimit())
                .workItemLinkCreateLimit(from.workItemLinkCreateLimit())
                .mldsa44Ed25519KeyRestriction(from.mldsa44Ed25519KeyRestriction())
                .dependencyFirewallCacheEvaluationLimit(from.dependencyFirewallCacheEvaluationLimit())
                .dependencyFirewallEvaluationLimit(from.dependencyFirewallEvaluationLimit());
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder cubeApiBaseUrl(final String cubeApiBaseUrl) {
        this.cubeApiBaseUrl = cubeApiBaseUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder cubeApiKey(final String cubeApiKey) {
        this.cubeApiKey = cubeApiKey;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder toolApprovalForSessionEnabled(final String toolApprovalForSessionEnabled) {
        this.toolApprovalForSessionEnabled = toolApprovalForSessionEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder toolApprovalForSessionAvailability(final String toolApprovalForSessionAvailability) {
        this.toolApprovalForSessionAvailability = toolApprovalForSessionAvailability;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder foundationalAgentsDefaultEnabled(final String foundationalAgentsDefaultEnabled) {
        this.foundationalAgentsDefaultEnabled = foundationalAgentsDefaultEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder foundationalAgentsStatuses(final String foundationalAgentsStatuses) {
        this.foundationalAgentsStatuses = foundationalAgentsStatuses;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder epicMoveListLimit(final String epicMoveListLimit) {
        this.epicMoveListLimit = epicMoveListLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder policyStoreExperimentEnabled(final String policyStoreExperimentEnabled) {
        this.policyStoreExperimentEnabled = policyStoreExperimentEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder fetchObservabilityAlertsFromCloud(final String fetchObservabilityAlertsFromCloud) {
        this.fetchObservabilityAlertsFromCloud = fetchObservabilityAlertsFromCloud;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder elasticMigrationWorkerEnabled(final String elasticMigrationWorkerEnabled) {
        this.elasticMigrationWorkerEnabled = elasticMigrationWorkerEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder displayGitlabCreditsUserData(final String displayGitlabCreditsUserData) {
        this.displayGitlabCreditsUserData = displayGitlabCreditsUserData;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder vacProjectIdsRaw(final String vacProjectIdsRaw) {
        this.vacProjectIdsRaw = vacProjectIdsRaw;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder participantWalkSecondsLimit(final Integer participantWalkSecondsLimit) {
        this.participantWalkSecondsLimit = participantWalkSecondsLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder repositoryReadRequestLimit(final Integer repositoryReadRequestLimit) {
        this.repositoryReadRequestLimit = repositoryReadRequestLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder repositoryReadRequestLimitUnauthenticated(final Integer repositoryReadRequestLimitUnauthenticated) {
        this.repositoryReadRequestLimitUnauthenticated = repositoryReadRequestLimitUnauthenticated;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder repositoryReadRequestLimitUnauthenticatedPerNamespace(final Integer repositoryReadRequestLimitUnauthenticatedPerNamespace) {
        this.repositoryReadRequestLimitUnauthenticatedPerNamespace = repositoryReadRequestLimitUnauthenticatedPerNamespace;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder aiGovernanceEnabled(final Boolean aiGovernanceEnabled) {
        this.aiGovernanceEnabled = aiGovernanceEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder aiAuditEventsStorageEnabled(final Boolean aiAuditEventsStorageEnabled) {
        this.aiAuditEventsStorageEnabled = aiAuditEventsStorageEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder aiGovernanceDapDashboardEnabled(final Boolean aiGovernanceDapDashboardEnabled) {
        this.aiGovernanceDapDashboardEnabled = aiGovernanceDapDashboardEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder aiGovernanceExternalAgentsDashboardEnabled(final Boolean aiGovernanceExternalAgentsDashboardEnabled) {
        this.aiGovernanceExternalAgentsDashboardEnabled = aiGovernanceExternalAgentsDashboardEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder aiGovernanceMcpAuditingEnabled(final Boolean aiGovernanceMcpAuditingEnabled) {
        this.aiGovernanceMcpAuditingEnabled = aiGovernanceMcpAuditingEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder valueStreamStageMetricsLimit(final Integer valueStreamStageMetricsLimit) {
        this.valueStreamStageMetricsLimit = valueStreamStageMetricsLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder bitbucketServerImportLimit(final Integer bitbucketServerImportLimit) {
        this.bitbucketServerImportLimit = bitbucketServerImportLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder giteaImportLimit(final Integer giteaImportLimit) {
        this.giteaImportLimit = giteaImportLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder vulnerabilityBulkDismissPerMinuteLimit(final Integer vulnerabilityBulkDismissPerMinuteLimit) {
        this.vulnerabilityBulkDismissPerMinuteLimit = vulnerabilityBulkDismissPerMinuteLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder vulnerabilityBulkDismissPerHourLimit(final Integer vulnerabilityBulkDismissPerHourLimit) {
        this.vulnerabilityBulkDismissPerHourLimit = vulnerabilityBulkDismissPerHourLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder vulnerabilitySeverityOverridePerMinuteLimit(final Integer vulnerabilitySeverityOverridePerMinuteLimit) {
        this.vulnerabilitySeverityOverridePerMinuteLimit = vulnerabilitySeverityOverridePerMinuteLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder vulnerabilitySeverityOverridePerHourLimit(final Integer vulnerabilitySeverityOverridePerHourLimit) {
        this.vulnerabilitySeverityOverridePerHourLimit = vulnerabilitySeverityOverridePerHourLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder thirdPartyAgentsDirectAccessLimit(final Integer thirdPartyAgentsDirectAccessLimit) {
        this.thirdPartyAgentsDirectAccessLimit = thirdPartyAgentsDirectAccessLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder workItemLinkCreateLimit(final Integer workItemLinkCreateLimit) {
        this.workItemLinkCreateLimit = workItemLinkCreateLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder mldsa44Ed25519KeyRestriction(final GitLabSettingsUpdateMldsa44Ed25519KeyRestriction mldsa44Ed25519KeyRestriction) {
        this.mldsa44Ed25519KeyRestriction = mldsa44Ed25519KeyRestriction;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder dependencyFirewallCacheEvaluationLimit(final Integer dependencyFirewallCacheEvaluationLimit) {
        this.dependencyFirewallCacheEvaluationLimit = dependencyFirewallCacheEvaluationLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditionalBuilder dependencyFirewallEvaluationLimit(final Integer dependencyFirewallEvaluationLimit) {
        this.dependencyFirewallEvaluationLimit = dependencyFirewallEvaluationLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherAdditional build() {
        return new GitLabSettingsUpdateOtherAdditional(cubeApiBaseUrl, cubeApiKey, toolApprovalForSessionEnabled, toolApprovalForSessionAvailability, foundationalAgentsDefaultEnabled, foundationalAgentsStatuses, epicMoveListLimit, policyStoreExperimentEnabled, fetchObservabilityAlertsFromCloud, elasticMigrationWorkerEnabled, displayGitlabCreditsUserData, vacProjectIdsRaw, participantWalkSecondsLimit, repositoryReadRequestLimit, repositoryReadRequestLimitUnauthenticated, repositoryReadRequestLimitUnauthenticatedPerNamespace, aiGovernanceEnabled, aiAuditEventsStorageEnabled, aiGovernanceDapDashboardEnabled, aiGovernanceExternalAgentsDashboardEnabled, aiGovernanceMcpAuditingEnabled, valueStreamStageMetricsLimit, bitbucketServerImportLimit, giteaImportLimit, vulnerabilityBulkDismissPerMinuteLimit, vulnerabilityBulkDismissPerHourLimit, vulnerabilitySeverityOverridePerMinuteLimit, vulnerabilitySeverityOverridePerHourLimit, thirdPartyAgentsDirectAccessLimit, workItemLinkCreateLimit, mldsa44Ed25519KeyRestriction, dependencyFirewallCacheEvaluationLimit, dependencyFirewallEvaluationLimit);
    }
}
