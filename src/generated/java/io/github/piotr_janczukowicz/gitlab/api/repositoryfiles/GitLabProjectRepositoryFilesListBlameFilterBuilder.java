package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositoryFilesListBlameFilterBuilder {

    private String ref;
    private int rangeStart;
    private int rangeEnd;

    private GitLabProjectRepositoryFilesListBlameFilterBuilder() {}

    public static GitLabProjectRepositoryFilesListBlameFilterBuilder builder() {
        return new GitLabProjectRepositoryFilesListBlameFilterBuilder();
    }

    public static GitLabProjectRepositoryFilesListBlameFilterBuilder builder(final GitLabProjectRepositoryFilesListBlameFilter from) {
        return new GitLabProjectRepositoryFilesListBlameFilterBuilder()
                .ref(from.ref())
                .rangeStart(from.rangeStart())
                .rangeEnd(from.rangeEnd());
    }

    public GitLabProjectRepositoryFilesListBlameFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectRepositoryFilesListBlameFilterBuilder rangeStart(final int rangeStart) {
        this.rangeStart = rangeStart;
        return this;
    }

    public GitLabProjectRepositoryFilesListBlameFilterBuilder rangeEnd(final int rangeEnd) {
        this.rangeEnd = rangeEnd;
        return this;
    }

    public GitLabProjectRepositoryFilesListBlameFilter build() {
        return new GitLabProjectRepositoryFilesListBlameFilter(ref, rangeStart, rangeEnd);
    }
}
