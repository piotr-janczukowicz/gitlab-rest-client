package io.github.piotr_janczukowicz.gitlab.api.jobsartifacts;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectJobsArtifactsCallFilterBuilder {

    private String jobToken;

    private GitLabProjectJobsArtifactsCallFilterBuilder() {}

    public static GitLabProjectJobsArtifactsCallFilterBuilder builder() {
        return new GitLabProjectJobsArtifactsCallFilterBuilder();
    }

    public static GitLabProjectJobsArtifactsCallFilterBuilder builder(final GitLabProjectJobsArtifactsCallFilter from) {
        return new GitLabProjectJobsArtifactsCallFilterBuilder()
                .jobToken(from.jobToken());
    }

    public GitLabProjectJobsArtifactsCallFilterBuilder jobToken(final String jobToken) {
        this.jobToken = jobToken;
        return this;
    }

    public GitLabProjectJobsArtifactsCallFilter build() {
        return new GitLabProjectJobsArtifactsCallFilter(jobToken);
    }
}
