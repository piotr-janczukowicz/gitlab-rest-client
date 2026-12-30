package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingOtherAdditional(
        @Nullable Integer repositoryReadRequestLimit,
        @Nullable Integer repositoryReadRequestLimitUnauthenticated,
        @Nullable Integer repositoryReadRequestLimitUnauthenticatedPerNamespace,
        @Nullable String participantWalkSecondsLimit,
        @Nullable Boolean aiGovernanceEnabled,
        @Nullable Boolean aiAuditEventsStorageEnabled,
        @Nullable Boolean aiGovernanceDapDashboardEnabled,
        @Nullable Boolean aiGovernanceExternalAgentsDashboardEnabled,
        @Nullable Boolean aiGovernanceMcpAuditingEnabled,
        @Nullable String valueStreamStageMetricsLimit,
        @Nullable String bitbucketServerImportLimit,
        @Nullable String giteaImportLimit,
        @Nullable String vulnerabilityBulkDismissPerMinuteLimit,
        @Nullable String vulnerabilityBulkDismissPerHourLimit,
        @Nullable String vulnerabilitySeverityOverridePerMinuteLimit,
        @Nullable String vulnerabilitySeverityOverridePerHourLimit,
        @Nullable String thirdPartyAgentsDirectAccessLimit,
        @Nullable String mldsa44Ed25519KeyRestriction,
        @Nullable String workItemLinkCreateLimit,
        @Nullable String dependencyFirewallCacheEvaluationLimit,
        @Nullable String dependencyFirewallEvaluationLimit) {}
