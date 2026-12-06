package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectNotesListRequestsNotesFilterBuilder {

    private GitLabProjectNotesListRequestsNotesOrderBy orderBy;
    private GitLabProjectNotesListRequestsNotesSort sort;
    private GitLabProjectNotesListRequestsNotesActivityFilter activityFilter;

    private GitLabProjectNotesListRequestsNotesFilterBuilder() {}

    public static GitLabProjectNotesListRequestsNotesFilterBuilder builder() {
        return new GitLabProjectNotesListRequestsNotesFilterBuilder();
    }

    public static GitLabProjectNotesListRequestsNotesFilterBuilder builder(final GitLabProjectNotesListRequestsNotesFilter from) {
        return new GitLabProjectNotesListRequestsNotesFilterBuilder()
                .orderBy(from.orderBy())
                .sort(from.sort())
                .activityFilter(from.activityFilter());
    }

    public GitLabProjectNotesListRequestsNotesFilterBuilder orderBy(final GitLabProjectNotesListRequestsNotesOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectNotesListRequestsNotesFilterBuilder sort(final GitLabProjectNotesListRequestsNotesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectNotesListRequestsNotesFilterBuilder activityFilter(final GitLabProjectNotesListRequestsNotesActivityFilter activityFilter) {
        this.activityFilter = activityFilter;
        return this;
    }

    public GitLabProjectNotesListRequestsNotesFilter build() {
        return new GitLabProjectNotesListRequestsNotesFilter(orderBy, sort, activityFilter);
    }
}
