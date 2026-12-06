package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectNotesListIssuesNotesFilterBuilder {

    private GitLabProjectNotesListIssuesNotesOrderBy orderBy;
    private GitLabProjectNotesListIssuesNotesSort sort;
    private GitLabProjectNotesListIssuesNotesActivityFilter activityFilter;

    private GitLabProjectNotesListIssuesNotesFilterBuilder() {}

    public static GitLabProjectNotesListIssuesNotesFilterBuilder builder() {
        return new GitLabProjectNotesListIssuesNotesFilterBuilder();
    }

    public static GitLabProjectNotesListIssuesNotesFilterBuilder builder(final GitLabProjectNotesListIssuesNotesFilter from) {
        return new GitLabProjectNotesListIssuesNotesFilterBuilder()
                .orderBy(from.orderBy())
                .sort(from.sort())
                .activityFilter(from.activityFilter());
    }

    public GitLabProjectNotesListIssuesNotesFilterBuilder orderBy(final GitLabProjectNotesListIssuesNotesOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectNotesListIssuesNotesFilterBuilder sort(final GitLabProjectNotesListIssuesNotesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectNotesListIssuesNotesFilterBuilder activityFilter(final GitLabProjectNotesListIssuesNotesActivityFilter activityFilter) {
        this.activityFilter = activityFilter;
        return this;
    }

    public GitLabProjectNotesListIssuesNotesFilter build() {
        return new GitLabProjectNotesListIssuesNotesFilter(orderBy, sort, activityFilter);
    }
}
