package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectGetMlMlflowApiMlflowArtifactsArtifactsFilterBuilder {

    private String path;

    private GitLabProjectGetMlMlflowApiMlflowArtifactsArtifactsFilterBuilder() {}

    public static GitLabProjectGetMlMlflowApiMlflowArtifactsArtifactsFilterBuilder builder() {
        return new GitLabProjectGetMlMlflowApiMlflowArtifactsArtifactsFilterBuilder();
    }

    public static GitLabProjectGetMlMlflowApiMlflowArtifactsArtifactsFilterBuilder builder(final GitLabProjectGetMlMlflowApiMlflowArtifactsArtifactsFilter from) {
        return new GitLabProjectGetMlMlflowApiMlflowArtifactsArtifactsFilterBuilder()
                .path(from.path());
    }

    public GitLabProjectGetMlMlflowApiMlflowArtifactsArtifactsFilterBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowArtifactsArtifactsFilter build() {
        return new GitLabProjectGetMlMlflowApiMlflowArtifactsArtifactsFilter(path);
    }
}
