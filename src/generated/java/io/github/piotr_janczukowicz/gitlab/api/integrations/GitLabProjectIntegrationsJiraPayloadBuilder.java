package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectIntegrationsJiraPayloadBuilder {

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

    private GitLabProjectIntegrationsJiraPayloadBuilder() {}

    public static GitLabProjectIntegrationsJiraPayloadBuilder builder() {
        return new GitLabProjectIntegrationsJiraPayloadBuilder();
    }

    public static GitLabProjectIntegrationsJiraPayloadBuilder builder(final GitLabProjectIntegrationsJiraPayload from) {
        return new GitLabProjectIntegrationsJiraPayloadBuilder()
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

    public GitLabProjectIntegrationsJiraPayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder jiraAuthType(final Integer jiraAuthType) {
        this.jiraAuthType = jiraAuthType;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder jiraIssueRegex(final String jiraIssueRegex) {
        this.jiraIssueRegex = jiraIssueRegex;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder jiraIssuePrefix(final String jiraIssuePrefix) {
        this.jiraIssuePrefix = jiraIssuePrefix;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder jiraIssueTransitionId(final String jiraIssueTransitionId) {
        this.jiraIssueTransitionId = jiraIssueTransitionId;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder issuesEnabled(final String issuesEnabled) {
        this.issuesEnabled = issuesEnabled;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder projectKeys(final List<String> projectKeys) {
        this.projectKeys = projectKeys;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder vulnerabilitiesEnabled(final Boolean vulnerabilitiesEnabled) {
        this.vulnerabilitiesEnabled = vulnerabilitiesEnabled;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder vulnerabilitiesIssuetype(final String vulnerabilitiesIssuetype) {
        this.vulnerabilitiesIssuetype = vulnerabilitiesIssuetype;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder projectKey(final String projectKey) {
        this.projectKey = projectKey;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder customizeJiraIssueEnabled(final Boolean customizeJiraIssueEnabled) {
        this.customizeJiraIssueEnabled = customizeJiraIssueEnabled;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder jiraCheckEnabled(final Boolean jiraCheckEnabled) {
        this.jiraCheckEnabled = jiraCheckEnabled;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder jiraExistsCheckEnabled(final Boolean jiraExistsCheckEnabled) {
        this.jiraExistsCheckEnabled = jiraExistsCheckEnabled;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder jiraAssigneeCheckEnabled(final Boolean jiraAssigneeCheckEnabled) {
        this.jiraAssigneeCheckEnabled = jiraAssigneeCheckEnabled;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder jiraStatusCheckEnabled(final Boolean jiraStatusCheckEnabled) {
        this.jiraStatusCheckEnabled = jiraStatusCheckEnabled;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder jiraAllowedStatusesAsString(final String jiraAllowedStatusesAsString) {
        this.jiraAllowedStatusesAsString = jiraAllowedStatusesAsString;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder commentOnEventEnabled(final Boolean commentOnEventEnabled) {
        this.commentOnEventEnabled = commentOnEventEnabled;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder commitEvents(final Boolean commitEvents) {
        this.commitEvents = commitEvents;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsJiraPayload build() {
        return new GitLabProjectIntegrationsJiraPayload(url, apiUrl, jiraAuthType, username, password, jiraIssueRegex, jiraIssuePrefix, jiraIssueTransitionId, issuesEnabled, projectKeys, vulnerabilitiesEnabled, vulnerabilitiesIssuetype, projectKey, customizeJiraIssueEnabled, jiraCheckEnabled, jiraExistsCheckEnabled, jiraAssigneeCheckEnabled, jiraStatusCheckEnabled, jiraAllowedStatusesAsString, commentOnEventEnabled, commitEvents, mergeRequestsEvents, useInheritedSettings);
    }
}
