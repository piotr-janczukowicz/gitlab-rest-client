package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationSettingOtherAdditionalBuilder {

    private Integer repositoryReadRequestLimit;
    private Integer repositoryReadRequestLimitUnauthenticated;
    private Integer repositoryReadRequestLimitUnauthenticatedPerNamespace;
    private String participantWalkSecondsLimit;
    private Boolean aiGovernanceEnabled;
    private Boolean aiAuditEventsStorageEnabled;
    private Boolean aiGovernanceDapDashboardEnabled;
    private Boolean aiGovernanceExternalAgentsDashboardEnabled;
    private Boolean aiGovernanceMcpAuditingEnabled;
    private String valueStreamStageMetricsLimit;
    private String bitbucketServerImportLimit;
    private String giteaImportLimit;
    private String vulnerabilityBulkDismissPerMinuteLimit;
    private String vulnerabilityBulkDismissPerHourLimit;
    private String vulnerabilitySeverityOverridePerMinuteLimit;
    private String vulnerabilitySeverityOverridePerHourLimit;
    private String thirdPartyAgentsDirectAccessLimit;

    private GitLabApplicationSettingOtherAdditionalBuilder() {}

    public static GitLabApplicationSettingOtherAdditionalBuilder builder() {
        return new GitLabApplicationSettingOtherAdditionalBuilder();
    }

    public static GitLabApplicationSettingOtherAdditionalBuilder builder(final GitLabApplicationSettingOtherAdditional from) {
        return new GitLabApplicationSettingOtherAdditionalBuilder()
                .repositoryReadRequestLimit(from.repositoryReadRequestLimit())
                .repositoryReadRequestLimitUnauthenticated(from.repositoryReadRequestLimitUnauthenticated())
                .repositoryReadRequestLimitUnauthenticatedPerNamespace(from.repositoryReadRequestLimitUnauthenticatedPerNamespace())
                .participantWalkSecondsLimit(from.participantWalkSecondsLimit())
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
                .thirdPartyAgentsDirectAccessLimit(from.thirdPartyAgentsDirectAccessLimit());
    }

    public GitLabApplicationSettingOtherAdditionalBuilder repositoryReadRequestLimit(final Integer repositoryReadRequestLimit) {
        this.repositoryReadRequestLimit = repositoryReadRequestLimit;
        return this;
    }

    public GitLabApplicationSettingOtherAdditionalBuilder repositoryReadRequestLimitUnauthenticated(final Integer repositoryReadRequestLimitUnauthenticated) {
        this.repositoryReadRequestLimitUnauthenticated = repositoryReadRequestLimitUnauthenticated;
        return this;
    }

    public GitLabApplicationSettingOtherAdditionalBuilder repositoryReadRequestLimitUnauthenticatedPerNamespace(final Integer repositoryReadRequestLimitUnauthenticatedPerNamespace) {
        this.repositoryReadRequestLimitUnauthenticatedPerNamespace = repositoryReadRequestLimitUnauthenticatedPerNamespace;
        return this;
    }

    public GitLabApplicationSettingOtherAdditionalBuilder participantWalkSecondsLimit(final String participantWalkSecondsLimit) {
        this.participantWalkSecondsLimit = participantWalkSecondsLimit;
        return this;
    }

    public GitLabApplicationSettingOtherAdditionalBuilder aiGovernanceEnabled(final Boolean aiGovernanceEnabled) {
        this.aiGovernanceEnabled = aiGovernanceEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherAdditionalBuilder aiAuditEventsStorageEnabled(final Boolean aiAuditEventsStorageEnabled) {
        this.aiAuditEventsStorageEnabled = aiAuditEventsStorageEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherAdditionalBuilder aiGovernanceDapDashboardEnabled(final Boolean aiGovernanceDapDashboardEnabled) {
        this.aiGovernanceDapDashboardEnabled = aiGovernanceDapDashboardEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherAdditionalBuilder aiGovernanceExternalAgentsDashboardEnabled(final Boolean aiGovernanceExternalAgentsDashboardEnabled) {
        this.aiGovernanceExternalAgentsDashboardEnabled = aiGovernanceExternalAgentsDashboardEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherAdditionalBuilder aiGovernanceMcpAuditingEnabled(final Boolean aiGovernanceMcpAuditingEnabled) {
        this.aiGovernanceMcpAuditingEnabled = aiGovernanceMcpAuditingEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherAdditionalBuilder valueStreamStageMetricsLimit(final String valueStreamStageMetricsLimit) {
        this.valueStreamStageMetricsLimit = valueStreamStageMetricsLimit;
        return this;
    }

    public GitLabApplicationSettingOtherAdditionalBuilder bitbucketServerImportLimit(final String bitbucketServerImportLimit) {
        this.bitbucketServerImportLimit = bitbucketServerImportLimit;
        return this;
    }

    public GitLabApplicationSettingOtherAdditionalBuilder giteaImportLimit(final String giteaImportLimit) {
        this.giteaImportLimit = giteaImportLimit;
        return this;
    }

    public GitLabApplicationSettingOtherAdditionalBuilder vulnerabilityBulkDismissPerMinuteLimit(final String vulnerabilityBulkDismissPerMinuteLimit) {
        this.vulnerabilityBulkDismissPerMinuteLimit = vulnerabilityBulkDismissPerMinuteLimit;
        return this;
    }

    public GitLabApplicationSettingOtherAdditionalBuilder vulnerabilityBulkDismissPerHourLimit(final String vulnerabilityBulkDismissPerHourLimit) {
        this.vulnerabilityBulkDismissPerHourLimit = vulnerabilityBulkDismissPerHourLimit;
        return this;
    }

    public GitLabApplicationSettingOtherAdditionalBuilder vulnerabilitySeverityOverridePerMinuteLimit(final String vulnerabilitySeverityOverridePerMinuteLimit) {
        this.vulnerabilitySeverityOverridePerMinuteLimit = vulnerabilitySeverityOverridePerMinuteLimit;
        return this;
    }

    public GitLabApplicationSettingOtherAdditionalBuilder vulnerabilitySeverityOverridePerHourLimit(final String vulnerabilitySeverityOverridePerHourLimit) {
        this.vulnerabilitySeverityOverridePerHourLimit = vulnerabilitySeverityOverridePerHourLimit;
        return this;
    }

    public GitLabApplicationSettingOtherAdditionalBuilder thirdPartyAgentsDirectAccessLimit(final String thirdPartyAgentsDirectAccessLimit) {
        this.thirdPartyAgentsDirectAccessLimit = thirdPartyAgentsDirectAccessLimit;
        return this;
    }

    public GitLabApplicationSettingOtherAdditional build() {
        return new GitLabApplicationSettingOtherAdditional(repositoryReadRequestLimit, repositoryReadRequestLimitUnauthenticated, repositoryReadRequestLimitUnauthenticatedPerNamespace, participantWalkSecondsLimit, aiGovernanceEnabled, aiAuditEventsStorageEnabled, aiGovernanceDapDashboardEnabled, aiGovernanceExternalAgentsDashboardEnabled, aiGovernanceMcpAuditingEnabled, valueStreamStageMetricsLimit, bitbucketServerImportLimit, giteaImportLimit, vulnerabilityBulkDismissPerMinuteLimit, vulnerabilityBulkDismissPerHourLimit, vulnerabilitySeverityOverridePerMinuteLimit, vulnerabilitySeverityOverridePerHourLimit, thirdPartyAgentsDirectAccessLimit);
    }
}
