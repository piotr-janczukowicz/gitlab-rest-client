package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiJobRequestRunnerInfoBuilder {

    private String uuid;
    private String timeout;
    private String runnerSessionUrl;

    private GitLabCiJobRequestRunnerInfoBuilder() {}

    public static GitLabCiJobRequestRunnerInfoBuilder builder() {
        return new GitLabCiJobRequestRunnerInfoBuilder();
    }

    public static GitLabCiJobRequestRunnerInfoBuilder builder(final GitLabCiJobRequestRunnerInfo from) {
        return new GitLabCiJobRequestRunnerInfoBuilder()
                .uuid(from.uuid())
                .timeout(from.timeout())
                .runnerSessionUrl(from.runnerSessionUrl());
    }

    public GitLabCiJobRequestRunnerInfoBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitLabCiJobRequestRunnerInfoBuilder timeout(final String timeout) {
        this.timeout = timeout;
        return this;
    }

    public GitLabCiJobRequestRunnerInfoBuilder runnerSessionUrl(final String runnerSessionUrl) {
        this.runnerSessionUrl = runnerSessionUrl;
        return this;
    }

    public GitLabCiJobRequestRunnerInfo build() {
        return new GitLabCiJobRequestRunnerInfo(uuid, timeout, runnerSessionUrl);
    }
}
