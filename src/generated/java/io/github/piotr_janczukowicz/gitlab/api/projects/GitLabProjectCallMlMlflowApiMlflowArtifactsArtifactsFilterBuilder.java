package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCallMlMlflowApiMlflowArtifactsArtifactsFilterBuilder {

    private String path;

    private GitLabProjectCallMlMlflowApiMlflowArtifactsArtifactsFilterBuilder() {}

    public static GitLabProjectCallMlMlflowApiMlflowArtifactsArtifactsFilterBuilder builder() {
        return new GitLabProjectCallMlMlflowApiMlflowArtifactsArtifactsFilterBuilder();
    }

    public static GitLabProjectCallMlMlflowApiMlflowArtifactsArtifactsFilterBuilder builder(final GitLabProjectCallMlMlflowApiMlflowArtifactsArtifactsFilter from) {
        return new GitLabProjectCallMlMlflowApiMlflowArtifactsArtifactsFilterBuilder()
                .path(from.path());
    }

    public GitLabProjectCallMlMlflowApiMlflowArtifactsArtifactsFilterBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabProjectCallMlMlflowApiMlflowArtifactsArtifactsFilter build() {
        return new GitLabProjectCallMlMlflowApiMlflowArtifactsArtifactsFilter(path);
    }
}
