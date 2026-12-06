package io.github.piotr_janczukowicz.gitlab.api.labels;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectLabelsListFilterBuilder {

    private Boolean withCounts;
    private Boolean includeAncestorGroups;
    private String search;
    private Boolean archived;

    private GitLabProjectLabelsListFilterBuilder() {}

    public static GitLabProjectLabelsListFilterBuilder builder() {
        return new GitLabProjectLabelsListFilterBuilder();
    }

    public static GitLabProjectLabelsListFilterBuilder builder(final GitLabProjectLabelsListFilter from) {
        return new GitLabProjectLabelsListFilterBuilder()
                .withCounts(from.withCounts())
                .includeAncestorGroups(from.includeAncestorGroups())
                .search(from.search())
                .archived(from.archived());
    }

    public GitLabProjectLabelsListFilterBuilder withCounts(final Boolean withCounts) {
        this.withCounts = withCounts;
        return this;
    }

    public GitLabProjectLabelsListFilterBuilder includeAncestorGroups(final Boolean includeAncestorGroups) {
        this.includeAncestorGroups = includeAncestorGroups;
        return this;
    }

    public GitLabProjectLabelsListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectLabelsListFilterBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabProjectLabelsListFilter build() {
        return new GitLabProjectLabelsListFilter(withCounts, includeAncestorGroups, search, archived);
    }
}
