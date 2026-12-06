package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlMlflowRunBuilder {

    private GitLabMlMlflowRunInfo info;
    private GitLabMlMlflowRunData data;

    private GitLabMlMlflowRunBuilder() {}

    public static GitLabMlMlflowRunBuilder builder() {
        return new GitLabMlMlflowRunBuilder();
    }

    public static GitLabMlMlflowRunBuilder builder(final GitLabMlMlflowRun from) {
        return new GitLabMlMlflowRunBuilder()
                .info(from.info())
                .data(from.data());
    }

    public GitLabMlMlflowRunBuilder info(final GitLabMlMlflowRunInfo info) {
        this.info = info;
        return this;
    }

    public GitLabMlMlflowRunBuilder data(final GitLabMlMlflowRunData data) {
        this.data = data;
        return this;
    }

    public GitLabMlMlflowRun build() {
        return new GitLabMlMlflowRun(info, data);
    }
}
