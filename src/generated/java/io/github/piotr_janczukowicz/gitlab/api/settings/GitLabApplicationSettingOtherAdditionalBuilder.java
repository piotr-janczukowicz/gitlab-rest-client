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
                .aiGovernanceMcpAuditingEnabled(from.aiGovernanceMcpAuditingEnabled());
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

    public GitLabApplicationSettingOtherAdditional build() {
        return new GitLabApplicationSettingOtherAdditional(repositoryReadRequestLimit, repositoryReadRequestLimitUnauthenticated, repositoryReadRequestLimitUnauthenticatedPerNamespace, participantWalkSecondsLimit, aiGovernanceEnabled, aiAuditEventsStorageEnabled, aiGovernanceDapDashboardEnabled, aiGovernanceExternalAgentsDashboardEnabled, aiGovernanceMcpAuditingEnabled);
    }
}
