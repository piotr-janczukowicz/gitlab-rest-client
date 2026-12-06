package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectNotesListSnippetsNotesFilterBuilder {

    private GitLabProjectNotesListSnippetsNotesOrderBy orderBy;
    private GitLabProjectNotesListSnippetsNotesSort sort;
    private GitLabProjectNotesListSnippetsNotesActivityFilter activityFilter;

    private GitLabProjectNotesListSnippetsNotesFilterBuilder() {}

    public static GitLabProjectNotesListSnippetsNotesFilterBuilder builder() {
        return new GitLabProjectNotesListSnippetsNotesFilterBuilder();
    }

    public static GitLabProjectNotesListSnippetsNotesFilterBuilder builder(final GitLabProjectNotesListSnippetsNotesFilter from) {
        return new GitLabProjectNotesListSnippetsNotesFilterBuilder()
                .orderBy(from.orderBy())
                .sort(from.sort())
                .activityFilter(from.activityFilter());
    }

    public GitLabProjectNotesListSnippetsNotesFilterBuilder orderBy(final GitLabProjectNotesListSnippetsNotesOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectNotesListSnippetsNotesFilterBuilder sort(final GitLabProjectNotesListSnippetsNotesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectNotesListSnippetsNotesFilterBuilder activityFilter(final GitLabProjectNotesListSnippetsNotesActivityFilter activityFilter) {
        this.activityFilter = activityFilter;
        return this;
    }

    public GitLabProjectNotesListSnippetsNotesFilter build() {
        return new GitLabProjectNotesListSnippetsNotesFilter(orderBy, sort, activityFilter);
    }
}
