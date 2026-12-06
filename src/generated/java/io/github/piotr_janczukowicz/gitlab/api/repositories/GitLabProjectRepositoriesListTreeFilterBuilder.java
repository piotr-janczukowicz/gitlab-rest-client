package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositoriesListTreeFilterBuilder {

    private String ref;
    private String path;
    private Boolean recursive;
    private Boolean withLastCommit;
    private String pageToken;

    private GitLabProjectRepositoriesListTreeFilterBuilder() {}

    public static GitLabProjectRepositoriesListTreeFilterBuilder builder() {
        return new GitLabProjectRepositoriesListTreeFilterBuilder();
    }

    public static GitLabProjectRepositoriesListTreeFilterBuilder builder(final GitLabProjectRepositoriesListTreeFilter from) {
        return new GitLabProjectRepositoriesListTreeFilterBuilder()
                .ref(from.ref())
                .path(from.path())
                .recursive(from.recursive())
                .withLastCommit(from.withLastCommit())
                .pageToken(from.pageToken());
    }

    public GitLabProjectRepositoriesListTreeFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectRepositoriesListTreeFilterBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabProjectRepositoriesListTreeFilterBuilder recursive(final Boolean recursive) {
        this.recursive = recursive;
        return this;
    }

    public GitLabProjectRepositoriesListTreeFilterBuilder withLastCommit(final Boolean withLastCommit) {
        this.withLastCommit = withLastCommit;
        return this;
    }

    public GitLabProjectRepositoriesListTreeFilterBuilder pageToken(final String pageToken) {
        this.pageToken = pageToken;
        return this;
    }

    public GitLabProjectRepositoriesListTreeFilter build() {
        return new GitLabProjectRepositoriesListTreeFilter(ref, path, recursive, withLastCommit, pageToken);
    }
}
