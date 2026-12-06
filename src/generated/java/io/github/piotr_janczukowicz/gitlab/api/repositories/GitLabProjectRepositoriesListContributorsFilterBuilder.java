package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositoriesListContributorsFilterBuilder {

    private String ref;
    private GitLabProjectRepositoriesListContributorsOrderBy orderBy;
    private GitLabProjectRepositoriesListContributorsSort sort;

    private GitLabProjectRepositoriesListContributorsFilterBuilder() {}

    public static GitLabProjectRepositoriesListContributorsFilterBuilder builder() {
        return new GitLabProjectRepositoriesListContributorsFilterBuilder();
    }

    public static GitLabProjectRepositoriesListContributorsFilterBuilder builder(final GitLabProjectRepositoriesListContributorsFilter from) {
        return new GitLabProjectRepositoriesListContributorsFilterBuilder()
                .ref(from.ref())
                .orderBy(from.orderBy())
                .sort(from.sort());
    }

    public GitLabProjectRepositoriesListContributorsFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectRepositoriesListContributorsFilterBuilder orderBy(final GitLabProjectRepositoriesListContributorsOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectRepositoriesListContributorsFilterBuilder sort(final GitLabProjectRepositoriesListContributorsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectRepositoriesListContributorsFilter build() {
        return new GitLabProjectRepositoriesListContributorsFilter(ref, orderBy, sort);
    }
}
