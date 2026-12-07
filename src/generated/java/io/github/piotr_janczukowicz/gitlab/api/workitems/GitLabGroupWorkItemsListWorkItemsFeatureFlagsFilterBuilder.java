package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsListWorkItemsFeatureFlagsFilterBuilder {

    private String cursor;

    private GitLabGroupWorkItemsListWorkItemsFeatureFlagsFilterBuilder() {}

    public static GitLabGroupWorkItemsListWorkItemsFeatureFlagsFilterBuilder builder() {
        return new GitLabGroupWorkItemsListWorkItemsFeatureFlagsFilterBuilder();
    }

    public static GitLabGroupWorkItemsListWorkItemsFeatureFlagsFilterBuilder builder(final GitLabGroupWorkItemsListWorkItemsFeatureFlagsFilter from) {
        return new GitLabGroupWorkItemsListWorkItemsFeatureFlagsFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabGroupWorkItemsListWorkItemsFeatureFlagsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFeatureFlagsFilter build() {
        return new GitLabGroupWorkItemsListWorkItemsFeatureFlagsFilter(cursor);
    }
}
