package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlMlflowUpdateRunBuilder {

    private GitLabMlMlflowRunInfo runInfo;

    private GitLabMlMlflowUpdateRunBuilder() {}

    public static GitLabMlMlflowUpdateRunBuilder builder() {
        return new GitLabMlMlflowUpdateRunBuilder();
    }

    public static GitLabMlMlflowUpdateRunBuilder builder(final GitLabMlMlflowUpdateRun from) {
        return new GitLabMlMlflowUpdateRunBuilder()
                .runInfo(from.runInfo());
    }

    public GitLabMlMlflowUpdateRunBuilder runInfo(final GitLabMlMlflowRunInfo runInfo) {
        this.runInfo = runInfo;
        return this;
    }

    public GitLabMlMlflowUpdateRun build() {
        return new GitLabMlMlflowUpdateRun(runInfo);
    }
}
