package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectGetMlMlflowApiMlflowRunsGetFilterBuilder {

    private String runId;
    private String runUuid;

    private GitLabProjectGetMlMlflowApiMlflowRunsGetFilterBuilder() {}

    public static GitLabProjectGetMlMlflowApiMlflowRunsGetFilterBuilder builder() {
        return new GitLabProjectGetMlMlflowApiMlflowRunsGetFilterBuilder();
    }

    public static GitLabProjectGetMlMlflowApiMlflowRunsGetFilterBuilder builder(final GitLabProjectGetMlMlflowApiMlflowRunsGetFilter from) {
        return new GitLabProjectGetMlMlflowApiMlflowRunsGetFilterBuilder()
                .runId(from.runId())
                .runUuid(from.runUuid());
    }

    public GitLabProjectGetMlMlflowApiMlflowRunsGetFilterBuilder runId(final String runId) {
        this.runId = runId;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowRunsGetFilterBuilder runUuid(final String runUuid) {
        this.runUuid = runUuid;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowRunsGetFilter build() {
        return new GitLabProjectGetMlMlflowApiMlflowRunsGetFilter(runId, runUuid);
    }
}
