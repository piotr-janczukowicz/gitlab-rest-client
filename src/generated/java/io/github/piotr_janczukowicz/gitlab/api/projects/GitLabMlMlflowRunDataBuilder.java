package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMlMlflowRunDataBuilder {

    private List<GitLabMlMlflowMetric> metrics;
    private List<GitLabMlMlflowKeyValue> params;
    private List<GitLabMlMlflowKeyValue> tags;

    private GitLabMlMlflowRunDataBuilder() {}

    public static GitLabMlMlflowRunDataBuilder builder() {
        return new GitLabMlMlflowRunDataBuilder();
    }

    public static GitLabMlMlflowRunDataBuilder builder(final GitLabMlMlflowRunData from) {
        return new GitLabMlMlflowRunDataBuilder()
                .metrics(from.metrics())
                .params(from.params())
                .tags(from.tags());
    }

    public GitLabMlMlflowRunDataBuilder metrics(final List<GitLabMlMlflowMetric> metrics) {
        this.metrics = metrics;
        return this;
    }

    public GitLabMlMlflowRunDataBuilder params(final List<GitLabMlMlflowKeyValue> params) {
        this.params = params;
        return this;
    }

    public GitLabMlMlflowRunDataBuilder tags(final List<GitLabMlMlflowKeyValue> tags) {
        this.tags = tags;
        return this;
    }

    public GitLabMlMlflowRunData build() {
        return new GitLabMlMlflowRunData(metrics, params, tags);
    }
}
