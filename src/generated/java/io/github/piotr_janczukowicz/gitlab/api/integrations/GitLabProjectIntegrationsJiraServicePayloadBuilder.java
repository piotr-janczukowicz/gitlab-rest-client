package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectIntegrationsJiraServicePayloadBuilder {

    private String url;
    private String apiUrl;
    private Integer jiraAuthType;
    private String username;
    private String password;
    private String jiraIssueRegex;
    private String jiraIssuePrefix;
    private String jiraIssueTransitionId;
    private String issuesEnabled;
    private List<String> projectKeys;
    private Boolean vulnerabilitiesEnabled;
    private String vulnerabilitiesIssuetype;
    private String projectKey;
    private Boolean customizeJiraIssueEnabled;
    private Boolean jiraCheckEnabled;
    private Boolean jiraExistsCheckEnabled;
    private Boolean jiraAssigneeCheckEnabled;
    private Boolean jiraStatusCheckEnabled;
    private String jiraAllowedStatusesAsString;
    private Boolean commentOnEventEnabled;
    private Boolean commitEvents;
    private Boolean mergeRequestsEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsJiraServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsJiraServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsJiraServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsJiraServicePayloadBuilder builder(final GitLabProjectIntegrationsJiraServicePayload from) {
        return new GitLabProjectIntegrationsJiraServicePayloadBuilder()
                .url(from.url())
                .apiUrl(from.apiUrl())
                .jiraAuthType(from.jiraAuthType())
                .username(from.username())
                .password(from.password())
                .jiraIssueRegex(from.jiraIssueRegex())
                .jiraIssuePrefix(from.jiraIssuePrefix())
                .jiraIssueTransitionId(from.jiraIssueTransitionId())
                .issuesEnabled(from.issuesEnabled())
                .projectKeys(from.projectKeys())
                .vulnerabilitiesEnabled(from.vulnerabilitiesEnabled())
                .vulnerabilitiesIssuetype(from.vulnerabilitiesIssuetype())
                .projectKey(from.projectKey())
                .customizeJiraIssueEnabled(from.customizeJiraIssueEnabled())
                .jiraCheckEnabled(from.jiraCheckEnabled())
                .jiraExistsCheckEnabled(from.jiraExistsCheckEnabled())
                .jiraAssigneeCheckEnabled(from.jiraAssigneeCheckEnabled())
                .jiraStatusCheckEnabled(from.jiraStatusCheckEnabled())
                .jiraAllowedStatusesAsString(from.jiraAllowedStatusesAsString())
                .commentOnEventEnabled(from.commentOnEventEnabled())
                .commitEvents(from.commitEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder jiraAuthType(final Integer jiraAuthType) {
        this.jiraAuthType = jiraAuthType;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder jiraIssueRegex(final String jiraIssueRegex) {
        this.jiraIssueRegex = jiraIssueRegex;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder jiraIssuePrefix(final String jiraIssuePrefix) {
        this.jiraIssuePrefix = jiraIssuePrefix;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder jiraIssueTransitionId(final String jiraIssueTransitionId) {
        this.jiraIssueTransitionId = jiraIssueTransitionId;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder issuesEnabled(final String issuesEnabled) {
        this.issuesEnabled = issuesEnabled;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder projectKeys(final List<String> projectKeys) {
        this.projectKeys = projectKeys;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder vulnerabilitiesEnabled(final Boolean vulnerabilitiesEnabled) {
        this.vulnerabilitiesEnabled = vulnerabilitiesEnabled;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder vulnerabilitiesIssuetype(final String vulnerabilitiesIssuetype) {
        this.vulnerabilitiesIssuetype = vulnerabilitiesIssuetype;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder projectKey(final String projectKey) {
        this.projectKey = projectKey;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder customizeJiraIssueEnabled(final Boolean customizeJiraIssueEnabled) {
        this.customizeJiraIssueEnabled = customizeJiraIssueEnabled;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder jiraCheckEnabled(final Boolean jiraCheckEnabled) {
        this.jiraCheckEnabled = jiraCheckEnabled;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder jiraExistsCheckEnabled(final Boolean jiraExistsCheckEnabled) {
        this.jiraExistsCheckEnabled = jiraExistsCheckEnabled;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder jiraAssigneeCheckEnabled(final Boolean jiraAssigneeCheckEnabled) {
        this.jiraAssigneeCheckEnabled = jiraAssigneeCheckEnabled;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder jiraStatusCheckEnabled(final Boolean jiraStatusCheckEnabled) {
        this.jiraStatusCheckEnabled = jiraStatusCheckEnabled;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder jiraAllowedStatusesAsString(final String jiraAllowedStatusesAsString) {
        this.jiraAllowedStatusesAsString = jiraAllowedStatusesAsString;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder commentOnEventEnabled(final Boolean commentOnEventEnabled) {
        this.commentOnEventEnabled = commentOnEventEnabled;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder commitEvents(final Boolean commitEvents) {
        this.commitEvents = commitEvents;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsJiraServicePayload build() {
        return new GitLabProjectIntegrationsJiraServicePayload(url, apiUrl, jiraAuthType, username, password, jiraIssueRegex, jiraIssuePrefix, jiraIssueTransitionId, issuesEnabled, projectKeys, vulnerabilitiesEnabled, vulnerabilitiesIssuetype, projectKey, customizeJiraIssueEnabled, jiraCheckEnabled, jiraExistsCheckEnabled, jiraAssigneeCheckEnabled, jiraStatusCheckEnabled, jiraAllowedStatusesAsString, commentOnEventEnabled, commitEvents, mergeRequestsEvents, useInheritedSettings);
    }
}
