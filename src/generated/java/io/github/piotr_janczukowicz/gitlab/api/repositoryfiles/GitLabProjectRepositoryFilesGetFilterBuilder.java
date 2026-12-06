package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositoryFilesGetFilterBuilder {

    private String ref;

    private GitLabProjectRepositoryFilesGetFilterBuilder() {}

    public static GitLabProjectRepositoryFilesGetFilterBuilder builder() {
        return new GitLabProjectRepositoryFilesGetFilterBuilder();
    }

    public static GitLabProjectRepositoryFilesGetFilterBuilder builder(final GitLabProjectRepositoryFilesGetFilter from) {
        return new GitLabProjectRepositoryFilesGetFilterBuilder()
                .ref(from.ref());
    }

    public GitLabProjectRepositoryFilesGetFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectRepositoryFilesGetFilter build() {
        return new GitLabProjectRepositoryFilesGetFilter(ref);
    }
}
