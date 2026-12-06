package io.github.piotr_janczukowicz.gitlab.api.tags;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectTagsListFilterBuilder {

    private GitLabProjectTagsListSort sort;
    private GitLabProjectTagsListOrderBy orderBy;
    private String search;
    private String pageToken;

    private GitLabProjectTagsListFilterBuilder() {}

    public static GitLabProjectTagsListFilterBuilder builder() {
        return new GitLabProjectTagsListFilterBuilder();
    }

    public static GitLabProjectTagsListFilterBuilder builder(final GitLabProjectTagsListFilter from) {
        return new GitLabProjectTagsListFilterBuilder()
                .sort(from.sort())
                .orderBy(from.orderBy())
                .search(from.search())
                .pageToken(from.pageToken());
    }

    public GitLabProjectTagsListFilterBuilder sort(final GitLabProjectTagsListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectTagsListFilterBuilder orderBy(final GitLabProjectTagsListOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectTagsListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectTagsListFilterBuilder pageToken(final String pageToken) {
        this.pageToken = pageToken;
        return this;
    }

    public GitLabProjectTagsListFilter build() {
        return new GitLabProjectTagsListFilter(sort, orderBy, search, pageToken);
    }
}
