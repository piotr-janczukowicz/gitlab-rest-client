package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsJiraServicePayload(
        String url,
        @Nullable String apiUrl,
        @Nullable Integer jiraAuthType,
        @Nullable String username,
        String password,
        @Nullable String jiraIssueRegex,
        @Nullable String jiraIssuePrefix,
        @Nullable String jiraIssueTransitionId,
        @Nullable String issuesEnabled,
        @Nullable List<String> projectKeys,
        @Nullable Boolean vulnerabilitiesEnabled,
        @Nullable String vulnerabilitiesIssuetype,
        @Nullable String projectKey,
        @Nullable Boolean customizeJiraIssueEnabled,
        @Nullable Boolean jiraCheckEnabled,
        @Nullable Boolean jiraExistsCheckEnabled,
        @Nullable Boolean jiraAssigneeCheckEnabled,
        @Nullable Boolean jiraStatusCheckEnabled,
        @Nullable String jiraAllowedStatusesAsString,
        @Nullable Boolean commentOnEventEnabled,
        @Nullable Boolean commitEvents,
        @Nullable Boolean mergeRequestsEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsJiraServicePayload {
        requireNonNull(url, "url");
        requireNonNull(password, "password");
        projectKeys = ListUtils.copy(projectKeys);
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code password} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectIntegrationsJiraServicePayload[url=" + url + ", apiUrl=" + apiUrl + ", jiraAuthType="
                + jiraAuthType + ", username=" + username + ", password=<redacted>, jiraIssueRegex=" + jiraIssueRegex
                + ", jiraIssuePrefix=" + jiraIssuePrefix + ", jiraIssueTransitionId=" + jiraIssueTransitionId
                + ", issuesEnabled=" + issuesEnabled + ", projectKeys=" + projectKeys + ", vulnerabilitiesEnabled="
                + vulnerabilitiesEnabled + ", vulnerabilitiesIssuetype=" + vulnerabilitiesIssuetype + ", projectKey="
                + projectKey + ", customizeJiraIssueEnabled=" + customizeJiraIssueEnabled + ", jiraCheckEnabled="
                + jiraCheckEnabled + ", jiraExistsCheckEnabled=" + jiraExistsCheckEnabled
                + ", jiraAssigneeCheckEnabled=" + jiraAssigneeCheckEnabled + ", jiraStatusCheckEnabled="
                + jiraStatusCheckEnabled + ", jiraAllowedStatusesAsString=" + jiraAllowedStatusesAsString
                + ", commentOnEventEnabled=" + commentOnEventEnabled + ", commitEvents=" + commitEvents
                + ", mergeRequestsEvents=" + mergeRequestsEvents + ", useInheritedSettings=" + useInheritedSettings
                + "]";
    }
}
