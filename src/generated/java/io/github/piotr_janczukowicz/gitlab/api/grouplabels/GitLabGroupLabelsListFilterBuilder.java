package io.github.piotr_janczukowicz.gitlab.api.grouplabels;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupLabelsListFilterBuilder {

    private Boolean withCounts;
    private Boolean includeAncestorGroups;
    private Boolean includeDescendantGroups;
    private Boolean onlyGroupLabels;
    private String search;
    private Boolean archived;

    private GitLabGroupLabelsListFilterBuilder() {}

    public static GitLabGroupLabelsListFilterBuilder builder() {
        return new GitLabGroupLabelsListFilterBuilder();
    }

    public static GitLabGroupLabelsListFilterBuilder builder(final GitLabGroupLabelsListFilter from) {
        return new GitLabGroupLabelsListFilterBuilder()
                .withCounts(from.withCounts())
                .includeAncestorGroups(from.includeAncestorGroups())
                .includeDescendantGroups(from.includeDescendantGroups())
                .onlyGroupLabels(from.onlyGroupLabels())
                .search(from.search())
                .archived(from.archived());
    }

    public GitLabGroupLabelsListFilterBuilder withCounts(final Boolean withCounts) {
        this.withCounts = withCounts;
        return this;
    }

    public GitLabGroupLabelsListFilterBuilder includeAncestorGroups(final Boolean includeAncestorGroups) {
        this.includeAncestorGroups = includeAncestorGroups;
        return this;
    }

    public GitLabGroupLabelsListFilterBuilder includeDescendantGroups(final Boolean includeDescendantGroups) {
        this.includeDescendantGroups = includeDescendantGroups;
        return this;
    }

    public GitLabGroupLabelsListFilterBuilder onlyGroupLabels(final Boolean onlyGroupLabels) {
        this.onlyGroupLabels = onlyGroupLabels;
        return this;
    }

    public GitLabGroupLabelsListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupLabelsListFilterBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabGroupLabelsListFilter build() {
        return new GitLabGroupLabelsListFilter(withCounts, includeAncestorGroups, includeDescendantGroups, onlyGroupLabels, search, archived);
    }
}
