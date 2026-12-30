package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlMlflowGetRunBuilder {

    private GitLabMlMlflowRun run;

    private GitLabMlMlflowGetRunBuilder() {}

    public static GitLabMlMlflowGetRunBuilder builder() {
        return new GitLabMlMlflowGetRunBuilder();
    }

    public static GitLabMlMlflowGetRunBuilder builder(final GitLabMlMlflowGetRun from) {
        return new GitLabMlMlflowGetRunBuilder()
                .run(from.run());
    }

    public GitLabMlMlflowGetRunBuilder run(final GitLabMlMlflowRun run) {
        this.run = run;
        return this;
    }

    public GitLabMlMlflowGetRun build() {
        return new GitLabMlMlflowGetRun(run);
    }
}
