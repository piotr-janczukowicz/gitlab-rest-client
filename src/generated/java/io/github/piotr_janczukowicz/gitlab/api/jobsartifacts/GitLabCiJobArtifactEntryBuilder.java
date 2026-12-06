package io.github.piotr_janczukowicz.gitlab.api.jobsartifacts;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiJobArtifactEntryBuilder {

    private String name;
    private String path;
    private GitLabCiJobArtifactEntryType type;
    private Long size;
    private String mode;

    private GitLabCiJobArtifactEntryBuilder() {}

    public static GitLabCiJobArtifactEntryBuilder builder() {
        return new GitLabCiJobArtifactEntryBuilder();
    }

    public static GitLabCiJobArtifactEntryBuilder builder(final GitLabCiJobArtifactEntry from) {
        return new GitLabCiJobArtifactEntryBuilder()
                .name(from.name())
                .path(from.path())
                .type(from.type())
                .size(from.size())
                .mode(from.mode());
    }

    public GitLabCiJobArtifactEntryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiJobArtifactEntryBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabCiJobArtifactEntryBuilder type(final GitLabCiJobArtifactEntryType type) {
        this.type = type;
        return this;
    }

    public GitLabCiJobArtifactEntryBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitLabCiJobArtifactEntryBuilder mode(final String mode) {
        this.mode = mode;
        return this;
    }

    public GitLabCiJobArtifactEntry build() {
        return new GitLabCiJobArtifactEntry(name, path, type, size, mode);
    }
}
