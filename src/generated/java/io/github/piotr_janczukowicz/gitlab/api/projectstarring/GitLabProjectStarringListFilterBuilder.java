package io.github.piotr_janczukowicz.gitlab.api.projectstarring;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectStarringListFilterBuilder {

    private String search;

    private GitLabProjectStarringListFilterBuilder() {}

    public static GitLabProjectStarringListFilterBuilder builder() {
        return new GitLabProjectStarringListFilterBuilder();
    }

    public static GitLabProjectStarringListFilterBuilder builder(final GitLabProjectStarringListFilter from) {
        return new GitLabProjectStarringListFilterBuilder()
                .search(from.search());
    }

    public GitLabProjectStarringListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectStarringListFilter build() {
        return new GitLabProjectStarringListFilter(search);
    }
}
