package io.github.piotr_janczukowicz.gitlab.api.jobsartifacts;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectJobsArtifactsListTreeFilterBuilder {

    private String path;
    private Boolean recursive;
    private String jobToken;

    private GitLabProjectJobsArtifactsListTreeFilterBuilder() {}

    public static GitLabProjectJobsArtifactsListTreeFilterBuilder builder() {
        return new GitLabProjectJobsArtifactsListTreeFilterBuilder();
    }

    public static GitLabProjectJobsArtifactsListTreeFilterBuilder builder(final GitLabProjectJobsArtifactsListTreeFilter from) {
        return new GitLabProjectJobsArtifactsListTreeFilterBuilder()
                .path(from.path())
                .recursive(from.recursive())
                .jobToken(from.jobToken());
    }

    public GitLabProjectJobsArtifactsListTreeFilterBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabProjectJobsArtifactsListTreeFilterBuilder recursive(final Boolean recursive) {
        this.recursive = recursive;
        return this;
    }

    public GitLabProjectJobsArtifactsListTreeFilterBuilder jobToken(final String jobToken) {
        this.jobToken = jobToken;
        return this;
    }

    public GitLabProjectJobsArtifactsListTreeFilter build() {
        return new GitLabProjectJobsArtifactsListTreeFilter(path, recursive, jobToken);
    }
}
