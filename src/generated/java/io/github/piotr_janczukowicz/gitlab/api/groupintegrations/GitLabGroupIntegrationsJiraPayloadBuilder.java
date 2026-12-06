package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupIntegrationsJiraPayloadBuilder {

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

    private GitLabGroupIntegrationsJiraPayloadBuilder() {}

    public static GitLabGroupIntegrationsJiraPayloadBuilder builder() {
        return new GitLabGroupIntegrationsJiraPayloadBuilder();
    }

    public static GitLabGroupIntegrationsJiraPayloadBuilder builder(final GitLabGroupIntegrationsJiraPayload from) {
        return new GitLabGroupIntegrationsJiraPayloadBuilder()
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

    public GitLabGroupIntegrationsJiraPayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder jiraAuthType(final Integer jiraAuthType) {
        this.jiraAuthType = jiraAuthType;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder jiraIssueRegex(final String jiraIssueRegex) {
        this.jiraIssueRegex = jiraIssueRegex;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder jiraIssuePrefix(final String jiraIssuePrefix) {
        this.jiraIssuePrefix = jiraIssuePrefix;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder jiraIssueTransitionId(final String jiraIssueTransitionId) {
        this.jiraIssueTransitionId = jiraIssueTransitionId;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder issuesEnabled(final String issuesEnabled) {
        this.issuesEnabled = issuesEnabled;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder projectKeys(final List<String> projectKeys) {
        this.projectKeys = projectKeys;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder vulnerabilitiesEnabled(final Boolean vulnerabilitiesEnabled) {
        this.vulnerabilitiesEnabled = vulnerabilitiesEnabled;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder vulnerabilitiesIssuetype(final String vulnerabilitiesIssuetype) {
        this.vulnerabilitiesIssuetype = vulnerabilitiesIssuetype;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder projectKey(final String projectKey) {
        this.projectKey = projectKey;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder customizeJiraIssueEnabled(final Boolean customizeJiraIssueEnabled) {
        this.customizeJiraIssueEnabled = customizeJiraIssueEnabled;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder jiraCheckEnabled(final Boolean jiraCheckEnabled) {
        this.jiraCheckEnabled = jiraCheckEnabled;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder jiraExistsCheckEnabled(final Boolean jiraExistsCheckEnabled) {
        this.jiraExistsCheckEnabled = jiraExistsCheckEnabled;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder jiraAssigneeCheckEnabled(final Boolean jiraAssigneeCheckEnabled) {
        this.jiraAssigneeCheckEnabled = jiraAssigneeCheckEnabled;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder jiraStatusCheckEnabled(final Boolean jiraStatusCheckEnabled) {
        this.jiraStatusCheckEnabled = jiraStatusCheckEnabled;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder jiraAllowedStatusesAsString(final String jiraAllowedStatusesAsString) {
        this.jiraAllowedStatusesAsString = jiraAllowedStatusesAsString;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder commentOnEventEnabled(final Boolean commentOnEventEnabled) {
        this.commentOnEventEnabled = commentOnEventEnabled;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder commitEvents(final Boolean commitEvents) {
        this.commitEvents = commitEvents;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsJiraPayload build() {
        return new GitLabGroupIntegrationsJiraPayload(url, apiUrl, jiraAuthType, username, password, jiraIssueRegex, jiraIssuePrefix, jiraIssueTransitionId, issuesEnabled, projectKeys, vulnerabilitiesEnabled, vulnerabilitiesIssuetype, projectKey, customizeJiraIssueEnabled, jiraCheckEnabled, jiraExistsCheckEnabled, jiraAssigneeCheckEnabled, jiraStatusCheckEnabled, jiraAllowedStatusesAsString, commentOnEventEnabled, commitEvents, mergeRequestsEvents, useInheritedSettings);
    }
}
