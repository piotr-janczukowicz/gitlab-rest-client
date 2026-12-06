package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositoryFilesGetRawFilterBuilder {

    private String ref;
    private Boolean lfs;

    private GitLabProjectRepositoryFilesGetRawFilterBuilder() {}

    public static GitLabProjectRepositoryFilesGetRawFilterBuilder builder() {
        return new GitLabProjectRepositoryFilesGetRawFilterBuilder();
    }

    public static GitLabProjectRepositoryFilesGetRawFilterBuilder builder(final GitLabProjectRepositoryFilesGetRawFilter from) {
        return new GitLabProjectRepositoryFilesGetRawFilterBuilder()
                .ref(from.ref())
                .lfs(from.lfs());
    }

    public GitLabProjectRepositoryFilesGetRawFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectRepositoryFilesGetRawFilterBuilder lfs(final Boolean lfs) {
        this.lfs = lfs;
        return this;
    }

    public GitLabProjectRepositoryFilesGetRawFilter build() {
        return new GitLabProjectRepositoryFilesGetRawFilter(ref, lfs);
    }
}
