package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabMlMlflowMetricBuilder {

    private String key;
    private Double value;
    private Instant timestamp;
    private Integer step;

    private GitLabMlMlflowMetricBuilder() {}

    public static GitLabMlMlflowMetricBuilder builder() {
        return new GitLabMlMlflowMetricBuilder();
    }

    public static GitLabMlMlflowMetricBuilder builder(final GitLabMlMlflowMetric from) {
        return new GitLabMlMlflowMetricBuilder()
                .key(from.key())
                .value(from.value())
                .timestamp(from.timestamp())
                .step(from.step());
    }

    public GitLabMlMlflowMetricBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabMlMlflowMetricBuilder value(final Double value) {
        this.value = value;
        return this;
    }

    public GitLabMlMlflowMetricBuilder timestamp(final Instant timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public GitLabMlMlflowMetricBuilder step(final Integer step) {
        this.step = step;
        return this;
    }

    public GitLabMlMlflowMetric build() {
        return new GitLabMlMlflowMetric(key, value, timestamp, step);
    }
}
