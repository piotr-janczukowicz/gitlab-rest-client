package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupNotesListWikiPagesNotesFilterBuilder {

    private GitLabGroupNotesListWikiPagesNotesOrderBy orderBy;
    private GitLabGroupNotesListWikiPagesNotesSort sort;
    private GitLabGroupNotesListWikiPagesNotesActivityFilter activityFilter;

    private GitLabGroupNotesListWikiPagesNotesFilterBuilder() {}

    public static GitLabGroupNotesListWikiPagesNotesFilterBuilder builder() {
        return new GitLabGroupNotesListWikiPagesNotesFilterBuilder();
    }

    public static GitLabGroupNotesListWikiPagesNotesFilterBuilder builder(final GitLabGroupNotesListWikiPagesNotesFilter from) {
        return new GitLabGroupNotesListWikiPagesNotesFilterBuilder()
                .orderBy(from.orderBy())
                .sort(from.sort())
                .activityFilter(from.activityFilter());
    }

    public GitLabGroupNotesListWikiPagesNotesFilterBuilder orderBy(final GitLabGroupNotesListWikiPagesNotesOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabGroupNotesListWikiPagesNotesFilterBuilder sort(final GitLabGroupNotesListWikiPagesNotesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupNotesListWikiPagesNotesFilterBuilder activityFilter(final GitLabGroupNotesListWikiPagesNotesActivityFilter activityFilter) {
        this.activityFilter = activityFilter;
        return this;
    }

    public GitLabGroupNotesListWikiPagesNotesFilter build() {
        return new GitLabGroupNotesListWikiPagesNotesFilter(orderBy, sort, activityFilter);
    }
}
