package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectLogBatchMlMlflowApiMlflowRunMetricBuilder {

    private String key;
    private double value;
    private Instant timestamp;
    private Integer step;

    private GitLabProjectLogBatchMlMlflowApiMlflowRunMetricBuilder() {}

    public static GitLabProjectLogBatchMlMlflowApiMlflowRunMetricBuilder builder() {
        return new GitLabProjectLogBatchMlMlflowApiMlflowRunMetricBuilder();
    }

    public static GitLabProjectLogBatchMlMlflowApiMlflowRunMetricBuilder builder(final GitLabProjectLogBatchMlMlflowApiMlflowRunMetric from) {
        return new GitLabProjectLogBatchMlMlflowApiMlflowRunMetricBuilder()
                .key(from.key())
                .value(from.value())
                .timestamp(from.timestamp())
                .step(from.step());
    }

    public GitLabProjectLogBatchMlMlflowApiMlflowRunMetricBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectLogBatchMlMlflowApiMlflowRunMetricBuilder value(final double value) {
        this.value = value;
        return this;
    }

    public GitLabProjectLogBatchMlMlflowApiMlflowRunMetricBuilder timestamp(final Instant timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public GitLabProjectLogBatchMlMlflowApiMlflowRunMetricBuilder step(final Integer step) {
        this.step = step;
        return this;
    }

    public GitLabProjectLogBatchMlMlflowApiMlflowRunMetric build() {
        return new GitLabProjectLogBatchMlMlflowApiMlflowRunMetric(key, value, timestamp, step);
    }
}
