package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupNotesListEpicsNotesFilterBuilder {

    private GitLabGroupNotesListEpicsNotesOrderBy orderBy;
    private GitLabGroupNotesListEpicsNotesSort sort;
    private GitLabGroupNotesListEpicsNotesActivityFilter activityFilter;

    private GitLabGroupNotesListEpicsNotesFilterBuilder() {}

    public static GitLabGroupNotesListEpicsNotesFilterBuilder builder() {
        return new GitLabGroupNotesListEpicsNotesFilterBuilder();
    }

    public static GitLabGroupNotesListEpicsNotesFilterBuilder builder(final GitLabGroupNotesListEpicsNotesFilter from) {
        return new GitLabGroupNotesListEpicsNotesFilterBuilder()
                .orderBy(from.orderBy())
                .sort(from.sort())
                .activityFilter(from.activityFilter());
    }

    public GitLabGroupNotesListEpicsNotesFilterBuilder orderBy(final GitLabGroupNotesListEpicsNotesOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabGroupNotesListEpicsNotesFilterBuilder sort(final GitLabGroupNotesListEpicsNotesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupNotesListEpicsNotesFilterBuilder activityFilter(final GitLabGroupNotesListEpicsNotesActivityFilter activityFilter) {
        this.activityFilter = activityFilter;
        return this;
    }

    public GitLabGroupNotesListEpicsNotesFilter build() {
        return new GitLabGroupNotesListEpicsNotesFilter(orderBy, sort, activityFilter);
    }
}
