package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMlMlflowGetMetricHistoryBuilder {

    private List<GitLabMlMlflowMetric> metrics;
    private String nextPageToken;

    private GitLabMlMlflowGetMetricHistoryBuilder() {}

    public static GitLabMlMlflowGetMetricHistoryBuilder builder() {
        return new GitLabMlMlflowGetMetricHistoryBuilder();
    }

    public static GitLabMlMlflowGetMetricHistoryBuilder builder(final GitLabMlMlflowGetMetricHistory from) {
        return new GitLabMlMlflowGetMetricHistoryBuilder()
                .metrics(from.metrics())
                .nextPageToken(from.nextPageToken());
    }

    public GitLabMlMlflowGetMetricHistoryBuilder metrics(final List<GitLabMlMlflowMetric> metrics) {
        this.metrics = metrics;
        return this;
    }

    public GitLabMlMlflowGetMetricHistoryBuilder nextPageToken(final String nextPageToken) {
        this.nextPageToken = nextPageToken;
        return this;
    }

    public GitLabMlMlflowGetMetricHistory build() {
        return new GitLabMlMlflowGetMetricHistory(metrics, nextPageToken);
    }
}
