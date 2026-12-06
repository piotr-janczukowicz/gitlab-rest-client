package io.github.piotr_janczukowicz.gitlab.api.projectvulnerabilities;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectVulnerabilitiesListNotesFilterBuilder {

    private GitLabProjectVulnerabilitiesListNotesOrderBy orderBy;
    private GitLabProjectVulnerabilitiesListNotesSort sort;
    private GitLabProjectVulnerabilitiesListNotesActivityFilter activityFilter;

    private GitLabProjectVulnerabilitiesListNotesFilterBuilder() {}

    public static GitLabProjectVulnerabilitiesListNotesFilterBuilder builder() {
        return new GitLabProjectVulnerabilitiesListNotesFilterBuilder();
    }

    public static GitLabProjectVulnerabilitiesListNotesFilterBuilder builder(final GitLabProjectVulnerabilitiesListNotesFilter from) {
        return new GitLabProjectVulnerabilitiesListNotesFilterBuilder()
                .orderBy(from.orderBy())
                .sort(from.sort())
                .activityFilter(from.activityFilter());
    }

    public GitLabProjectVulnerabilitiesListNotesFilterBuilder orderBy(final GitLabProjectVulnerabilitiesListNotesOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectVulnerabilitiesListNotesFilterBuilder sort(final GitLabProjectVulnerabilitiesListNotesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectVulnerabilitiesListNotesFilterBuilder activityFilter(final GitLabProjectVulnerabilitiesListNotesActivityFilter activityFilter) {
        this.activityFilter = activityFilter;
        return this;
    }

    public GitLabProjectVulnerabilitiesListNotesFilter build() {
        return new GitLabProjectVulnerabilitiesListNotesFilter(orderBy, sort, activityFilter);
    }
}
