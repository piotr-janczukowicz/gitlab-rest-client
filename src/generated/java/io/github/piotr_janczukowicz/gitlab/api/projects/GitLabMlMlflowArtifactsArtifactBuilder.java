package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlMlflowArtifactsArtifactBuilder {

    private String path;
    private Long fileSize;
    private Boolean isDir;

    private GitLabMlMlflowArtifactsArtifactBuilder() {}

    public static GitLabMlMlflowArtifactsArtifactBuilder builder() {
        return new GitLabMlMlflowArtifactsArtifactBuilder();
    }

    public static GitLabMlMlflowArtifactsArtifactBuilder builder(final GitLabMlMlflowArtifactsArtifact from) {
        return new GitLabMlMlflowArtifactsArtifactBuilder()
                .path(from.path())
                .fileSize(from.fileSize())
                .isDir(from.isDir());
    }

    public GitLabMlMlflowArtifactsArtifactBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabMlMlflowArtifactsArtifactBuilder fileSize(final Long fileSize) {
        this.fileSize = fileSize;
        return this;
    }

    public GitLabMlMlflowArtifactsArtifactBuilder isDir(final Boolean isDir) {
        this.isDir = isDir;
        return this;
    }

    public GitLabMlMlflowArtifactsArtifact build() {
        return new GitLabMlMlflowArtifactsArtifact(path, fileSize, isDir);
    }
}
