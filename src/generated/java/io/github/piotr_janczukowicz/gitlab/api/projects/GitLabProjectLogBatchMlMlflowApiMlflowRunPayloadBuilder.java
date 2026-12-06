package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectLogBatchMlMlflowApiMlflowRunPayloadBuilder {

    private String runId;
    private List<GitLabProjectLogBatchMlMlflowApiMlflowRunMetric> metrics;
    private List<GitLabProjectLogBatchMlMlflowApiMlflowRunParam> params;
    private List<GitLabProjectLogBatchMlMlflowApiMlflowRunTag> tags;

    private GitLabProjectLogBatchMlMlflowApiMlflowRunPayloadBuilder() {}

    public static GitLabProjectLogBatchMlMlflowApiMlflowRunPayloadBuilder builder() {
        return new GitLabProjectLogBatchMlMlflowApiMlflowRunPayloadBuilder();
    }

    public static GitLabProjectLogBatchMlMlflowApiMlflowRunPayloadBuilder builder(final GitLabProjectLogBatchMlMlflowApiMlflowRunPayload from) {
        return new GitLabProjectLogBatchMlMlflowApiMlflowRunPayloadBuilder()
                .runId(from.runId())
                .metrics(from.metrics())
                .params(from.params())
                .tags(from.tags());
    }

    public GitLabProjectLogBatchMlMlflowApiMlflowRunPayloadBuilder runId(final String runId) {
        this.runId = runId;
        return this;
    }

    public GitLabProjectLogBatchMlMlflowApiMlflowRunPayloadBuilder metrics(final List<GitLabProjectLogBatchMlMlflowApiMlflowRunMetric> metrics) {
        this.metrics = metrics;
        return this;
    }

    public GitLabProjectLogBatchMlMlflowApiMlflowRunPayloadBuilder params(final List<GitLabProjectLogBatchMlMlflowApiMlflowRunParam> params) {
        this.params = params;
        return this;
    }

    public GitLabProjectLogBatchMlMlflowApiMlflowRunPayloadBuilder tags(final List<GitLabProjectLogBatchMlMlflowApiMlflowRunTag> tags) {
        this.tags = tags;
        return this;
    }

    public GitLabProjectLogBatchMlMlflowApiMlflowRunPayload build() {
        return new GitLabProjectLogBatchMlMlflowApiMlflowRunPayload(runId, metrics, params, tags);
    }
}
