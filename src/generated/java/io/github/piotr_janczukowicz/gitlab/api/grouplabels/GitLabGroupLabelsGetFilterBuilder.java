package io.github.piotr_janczukowicz.gitlab.api.grouplabels;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupLabelsGetFilterBuilder {

    private Boolean includeAncestorGroups;
    private Boolean includeDescendantGroups;
    private Boolean onlyGroupLabels;

    private GitLabGroupLabelsGetFilterBuilder() {}

    public static GitLabGroupLabelsGetFilterBuilder builder() {
        return new GitLabGroupLabelsGetFilterBuilder();
    }

    public static GitLabGroupLabelsGetFilterBuilder builder(final GitLabGroupLabelsGetFilter from) {
        return new GitLabGroupLabelsGetFilterBuilder()
                .includeAncestorGroups(from.includeAncestorGroups())
                .includeDescendantGroups(from.includeDescendantGroups())
                .onlyGroupLabels(from.onlyGroupLabels());
    }

    public GitLabGroupLabelsGetFilterBuilder includeAncestorGroups(final Boolean includeAncestorGroups) {
        this.includeAncestorGroups = includeAncestorGroups;
        return this;
    }

    public GitLabGroupLabelsGetFilterBuilder includeDescendantGroups(final Boolean includeDescendantGroups) {
        this.includeDescendantGroups = includeDescendantGroups;
        return this;
    }

    public GitLabGroupLabelsGetFilterBuilder onlyGroupLabels(final Boolean onlyGroupLabels) {
        this.onlyGroupLabels = onlyGroupLabels;
        return this;
    }

    public GitLabGroupLabelsGetFilter build() {
        return new GitLabGroupLabelsGetFilter(includeAncestorGroups, includeDescendantGroups, onlyGroupLabels);
    }
}
