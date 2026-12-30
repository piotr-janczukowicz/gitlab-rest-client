package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateOtherAdditional(
        @Nullable String cubeApiBaseUrl,
        @Nullable String cubeApiKey,
        @Nullable String toolApprovalForSessionEnabled,
        @Nullable String toolApprovalForSessionAvailability,
        @Nullable String foundationalAgentsDefaultEnabled,
        @Nullable String foundationalAgentsStatuses,
        @Nullable String epicMoveListLimit,
        @Nullable String policyStoreExperimentEnabled,
        @Nullable String fetchObservabilityAlertsFromCloud,
        @Nullable String elasticMigrationWorkerEnabled,
        @Nullable String displayGitlabCreditsUserData,
        @Nullable String vacProjectIdsRaw,
        @Nullable Integer participantWalkSecondsLimit,
        @Nullable Integer repositoryReadRequestLimit,
        @Nullable Integer repositoryReadRequestLimitUnauthenticated,
        @Nullable Integer repositoryReadRequestLimitUnauthenticatedPerNamespace,
        @Nullable Boolean aiGovernanceEnabled,
        @Nullable Boolean aiAuditEventsStorageEnabled,
        @Nullable Boolean aiGovernanceDapDashboardEnabled,
        @Nullable Boolean aiGovernanceExternalAgentsDashboardEnabled,
        @Nullable Boolean aiGovernanceMcpAuditingEnabled,
        @Nullable Integer valueStreamStageMetricsLimit,
        @Nullable Integer bitbucketServerImportLimit,
        @Nullable Integer giteaImportLimit,
        @Nullable Integer vulnerabilityBulkDismissPerMinuteLimit,
        @Nullable Integer vulnerabilityBulkDismissPerHourLimit,
        @Nullable Integer vulnerabilitySeverityOverridePerMinuteLimit,
        @Nullable Integer vulnerabilitySeverityOverridePerHourLimit,
        @Nullable Integer thirdPartyAgentsDirectAccessLimit,
        @Nullable Integer workItemLinkCreateLimit,
        @Nullable GitLabSettingsUpdateMldsa44Ed25519KeyRestriction mldsa44Ed25519KeyRestriction,
        @Nullable Integer dependencyFirewallCacheEvaluationLimit,
        @Nullable Integer dependencyFirewallEvaluationLimit) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code cubeApiKey} redacted
     */
    @Override
    public String toString() {
        return "GitLabSettingsUpdateOtherAdditional[cubeApiBaseUrl=" + cubeApiBaseUrl
                + ", cubeApiKey=<redacted>, toolApprovalForSessionEnabled=" + toolApprovalForSessionEnabled
                + ", toolApprovalForSessionAvailability=" + toolApprovalForSessionAvailability
                + ", foundationalAgentsDefaultEnabled=" + foundationalAgentsDefaultEnabled
                + ", foundationalAgentsStatuses=" + foundationalAgentsStatuses + ", epicMoveListLimit="
                + epicMoveListLimit + ", policyStoreExperimentEnabled=" + policyStoreExperimentEnabled
                + ", fetchObservabilityAlertsFromCloud=" + fetchObservabilityAlertsFromCloud
                + ", elasticMigrationWorkerEnabled=" + elasticMigrationWorkerEnabled + ", displayGitlabCreditsUserData="
                + displayGitlabCreditsUserData + ", vacProjectIdsRaw=" + vacProjectIdsRaw
                + ", participantWalkSecondsLimit=" + participantWalkSecondsLimit + ", repositoryReadRequestLimit="
                + repositoryReadRequestLimit + ", repositoryReadRequestLimitUnauthenticated="
                + repositoryReadRequestLimitUnauthenticated + ", repositoryReadRequestLimitUnauthenticatedPerNamespace="
                + repositoryReadRequestLimitUnauthenticatedPerNamespace + ", aiGovernanceEnabled=" + aiGovernanceEnabled
                + ", aiAuditEventsStorageEnabled=" + aiAuditEventsStorageEnabled + ", aiGovernanceDapDashboardEnabled="
                + aiGovernanceDapDashboardEnabled + ", aiGovernanceExternalAgentsDashboardEnabled="
                + aiGovernanceExternalAgentsDashboardEnabled + ", aiGovernanceMcpAuditingEnabled="
                + aiGovernanceMcpAuditingEnabled + ", valueStreamStageMetricsLimit=" + valueStreamStageMetricsLimit
                + ", bitbucketServerImportLimit=" + bitbucketServerImportLimit + ", giteaImportLimit="
                + giteaImportLimit + ", vulnerabilityBulkDismissPerMinuteLimit="
                + vulnerabilityBulkDismissPerMinuteLimit + ", vulnerabilityBulkDismissPerHourLimit="
                + vulnerabilityBulkDismissPerHourLimit + ", vulnerabilitySeverityOverridePerMinuteLimit="
                + vulnerabilitySeverityOverridePerMinuteLimit + ", vulnerabilitySeverityOverridePerHourLimit="
                + vulnerabilitySeverityOverridePerHourLimit + ", thirdPartyAgentsDirectAccessLimit="
                + thirdPartyAgentsDirectAccessLimit + ", workItemLinkCreateLimit=" + workItemLinkCreateLimit
                + ", mldsa44Ed25519KeyRestriction=" + mldsa44Ed25519KeyRestriction
                + ", dependencyFirewallCacheEvaluationLimit=" + dependencyFirewallCacheEvaluationLimit
                + ", dependencyFirewallEvaluationLimit=" + dependencyFirewallEvaluationLimit + "]";
    }
}
