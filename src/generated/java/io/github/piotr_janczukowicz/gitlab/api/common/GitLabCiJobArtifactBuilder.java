package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiJobArtifactBuilder {

    private GitLabCiJobArtifactFileType fileType;
    private Long size;
    private String filename;
    private GitLabCiJobArtifactFileFormat fileFormat;

    private GitLabCiJobArtifactBuilder() {}

    public static GitLabCiJobArtifactBuilder builder() {
        return new GitLabCiJobArtifactBuilder();
    }

    public static GitLabCiJobArtifactBuilder builder(final GitLabCiJobArtifact from) {
        return new GitLabCiJobArtifactBuilder()
                .fileType(from.fileType())
                .size(from.size())
                .filename(from.filename())
                .fileFormat(from.fileFormat());
    }

    public GitLabCiJobArtifactBuilder fileType(final GitLabCiJobArtifactFileType fileType) {
        this.fileType = fileType;
        return this;
    }

    public GitLabCiJobArtifactBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitLabCiJobArtifactBuilder filename(final String filename) {
        this.filename = filename;
        return this;
    }

    public GitLabCiJobArtifactBuilder fileFormat(final GitLabCiJobArtifactFileFormat fileFormat) {
        this.fileFormat = fileFormat;
        return this;
    }

    public GitLabCiJobArtifact build() {
        return new GitLabCiJobArtifact(fileType, size, filename, fileFormat);
    }
}
