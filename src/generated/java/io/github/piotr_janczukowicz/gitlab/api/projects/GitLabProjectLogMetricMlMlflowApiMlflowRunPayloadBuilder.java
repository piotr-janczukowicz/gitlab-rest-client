package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadBuilder {

    private String runId;
    private String key;
    private double value;
    private Instant timestamp;
    private Integer step;

    private GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadBuilder() {}

    public static GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadBuilder builder() {
        return new GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadBuilder();
    }

    public static GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadBuilder builder(final GitLabProjectLogMetricMlMlflowApiMlflowRunPayload from) {
        return new GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadBuilder()
                .runId(from.runId())
                .key(from.key())
                .value(from.value())
                .timestamp(from.timestamp())
                .step(from.step());
    }

    public GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadBuilder runId(final String runId) {
        this.runId = runId;
        return this;
    }

    public GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadBuilder value(final double value) {
        this.value = value;
        return this;
    }

    public GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadBuilder timestamp(final Instant timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadBuilder step(final Integer step) {
        this.step = step;
        return this;
    }

    public GitLabProjectLogMetricMlMlflowApiMlflowRunPayload build() {
        return new GitLabProjectLogMetricMlMlflowApiMlflowRunPayload(runId, key, value, timestamp, step);
    }
}
