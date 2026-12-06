package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectNotesListWikiPagesNotesFilterBuilder {

    private GitLabProjectNotesListWikiPagesNotesOrderBy orderBy;
    private GitLabProjectNotesListWikiPagesNotesSort sort;
    private GitLabProjectNotesListWikiPagesNotesActivityFilter activityFilter;

    private GitLabProjectNotesListWikiPagesNotesFilterBuilder() {}

    public static GitLabProjectNotesListWikiPagesNotesFilterBuilder builder() {
        return new GitLabProjectNotesListWikiPagesNotesFilterBuilder();
    }

    public static GitLabProjectNotesListWikiPagesNotesFilterBuilder builder(final GitLabProjectNotesListWikiPagesNotesFilter from) {
        return new GitLabProjectNotesListWikiPagesNotesFilterBuilder()
                .orderBy(from.orderBy())
                .sort(from.sort())
                .activityFilter(from.activityFilter());
    }

    public GitLabProjectNotesListWikiPagesNotesFilterBuilder orderBy(final GitLabProjectNotesListWikiPagesNotesOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectNotesListWikiPagesNotesFilterBuilder sort(final GitLabProjectNotesListWikiPagesNotesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectNotesListWikiPagesNotesFilterBuilder activityFilter(final GitLabProjectNotesListWikiPagesNotesActivityFilter activityFilter) {
        this.activityFilter = activityFilter;
        return this;
    }

    public GitLabProjectNotesListWikiPagesNotesFilter build() {
        return new GitLabProjectNotesListWikiPagesNotesFilter(orderBy, sort, activityFilter);
    }
}
