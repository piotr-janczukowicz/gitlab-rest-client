package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMlMlflowArtifactsArtifactsListBuilder {

    private List<GitLabMlMlflowArtifactsArtifact> files;

    private GitLabMlMlflowArtifactsArtifactsListBuilder() {}

    public static GitLabMlMlflowArtifactsArtifactsListBuilder builder() {
        return new GitLabMlMlflowArtifactsArtifactsListBuilder();
    }

    public static GitLabMlMlflowArtifactsArtifactsListBuilder builder(final GitLabMlMlflowArtifactsArtifactsList from) {
        return new GitLabMlMlflowArtifactsArtifactsListBuilder()
                .files(from.files());
    }

    public GitLabMlMlflowArtifactsArtifactsListBuilder files(final List<GitLabMlMlflowArtifactsArtifact> files) {
        this.files = files;
        return this;
    }

    public GitLabMlMlflowArtifactsArtifactsList build() {
        return new GitLabMlMlflowArtifactsArtifactsList(files);
    }
}
