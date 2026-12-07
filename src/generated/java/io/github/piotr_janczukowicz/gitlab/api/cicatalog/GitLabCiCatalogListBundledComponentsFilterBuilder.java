package io.github.piotr_janczukowicz.gitlab.api.cicatalog;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiCatalogListBundledComponentsFilterBuilder {

    private String cursor;
    private GitLabCiCatalogListBundledComponentsOrderBy orderBy;
    private GitLabCiCatalogListBundledComponentsSort sort;

    private GitLabCiCatalogListBundledComponentsFilterBuilder() {}

    public static GitLabCiCatalogListBundledComponentsFilterBuilder builder() {
        return new GitLabCiCatalogListBundledComponentsFilterBuilder();
    }

    public static GitLabCiCatalogListBundledComponentsFilterBuilder builder(final GitLabCiCatalogListBundledComponentsFilter from) {
        return new GitLabCiCatalogListBundledComponentsFilterBuilder()
                .cursor(from.cursor())
                .orderBy(from.orderBy())
                .sort(from.sort());
    }

    public GitLabCiCatalogListBundledComponentsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabCiCatalogListBundledComponentsFilterBuilder orderBy(final GitLabCiCatalogListBundledComponentsOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabCiCatalogListBundledComponentsFilterBuilder sort(final GitLabCiCatalogListBundledComponentsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabCiCatalogListBundledComponentsFilter build() {
        return new GitLabCiCatalogListBundledComponentsFilter(cursor, orderBy, sort);
    }
}
