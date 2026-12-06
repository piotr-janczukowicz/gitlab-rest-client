package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositoriesBatchBlobFileBuilder {

    private String path;
    private String ref;

    private GitLabProjectRepositoriesBatchBlobFileBuilder() {}

    public static GitLabProjectRepositoriesBatchBlobFileBuilder builder() {
        return new GitLabProjectRepositoriesBatchBlobFileBuilder();
    }

    public static GitLabProjectRepositoriesBatchBlobFileBuilder builder(final GitLabProjectRepositoriesBatchBlobFile from) {
        return new GitLabProjectRepositoriesBatchBlobFileBuilder()
                .path(from.path())
                .ref(from.ref());
    }

    public GitLabProjectRepositoriesBatchBlobFileBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabProjectRepositoriesBatchBlobFileBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectRepositoriesBatchBlobFile build() {
        return new GitLabProjectRepositoriesBatchBlobFile(path, ref);
    }
}
