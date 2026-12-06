package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder {

    private String runId;
    private String metricKey;
    private Integer maxResults;
    private String pageToken;

    private GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder() {}

    public static GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder builder() {
        return new GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder();
    }

    public static GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder builder(final GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilter from) {
        return new GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder()
                .runId(from.runId())
                .metricKey(from.metricKey())
                .maxResults(from.maxResults())
                .pageToken(from.pageToken());
    }

    public GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder runId(final String runId) {
        this.runId = runId;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder metricKey(final String metricKey) {
        this.metricKey = metricKey;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder maxResults(final Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder pageToken(final String pageToken) {
        this.pageToken = pageToken;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilter build() {
        return new GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilter(runId, metricKey, maxResults, pageToken);
    }
}
