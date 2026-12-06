package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiJobArtifactFileBuilder {

    private String filename;
    private Long size;

    private GitLabCiJobArtifactFileBuilder() {}

    public static GitLabCiJobArtifactFileBuilder builder() {
        return new GitLabCiJobArtifactFileBuilder();
    }

    public static GitLabCiJobArtifactFileBuilder builder(final GitLabCiJobArtifactFile from) {
        return new GitLabCiJobArtifactFileBuilder()
                .filename(from.filename())
                .size(from.size());
    }

    public GitLabCiJobArtifactFileBuilder filename(final String filename) {
        this.filename = filename;
        return this;
    }

    public GitLabCiJobArtifactFileBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitLabCiJobArtifactFile build() {
        return new GitLabCiJobArtifactFile(filename, size);
    }
}
