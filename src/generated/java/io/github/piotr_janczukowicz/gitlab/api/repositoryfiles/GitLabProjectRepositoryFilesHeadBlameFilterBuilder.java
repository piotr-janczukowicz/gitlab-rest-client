package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositoryFilesHeadBlameFilterBuilder {

    private String ref;

    private GitLabProjectRepositoryFilesHeadBlameFilterBuilder() {}

    public static GitLabProjectRepositoryFilesHeadBlameFilterBuilder builder() {
        return new GitLabProjectRepositoryFilesHeadBlameFilterBuilder();
    }

    public static GitLabProjectRepositoryFilesHeadBlameFilterBuilder builder(final GitLabProjectRepositoryFilesHeadBlameFilter from) {
        return new GitLabProjectRepositoryFilesHeadBlameFilterBuilder()
                .ref(from.ref());
    }

    public GitLabProjectRepositoryFilesHeadBlameFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectRepositoryFilesHeadBlameFilter build() {
        return new GitLabProjectRepositoryFilesHeadBlameFilter(ref);
    }
}
