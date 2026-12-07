package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsListWorkItemsFeatureFlagsFilterBuilder {

    private String cursor;

    private GitLabProjectWorkItemsListWorkItemsFeatureFlagsFilterBuilder() {}

    public static GitLabProjectWorkItemsListWorkItemsFeatureFlagsFilterBuilder builder() {
        return new GitLabProjectWorkItemsListWorkItemsFeatureFlagsFilterBuilder();
    }

    public static GitLabProjectWorkItemsListWorkItemsFeatureFlagsFilterBuilder builder(final GitLabProjectWorkItemsListWorkItemsFeatureFlagsFilter from) {
        return new GitLabProjectWorkItemsListWorkItemsFeatureFlagsFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabProjectWorkItemsListWorkItemsFeatureFlagsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFeatureFlagsFilter build() {
        return new GitLabProjectWorkItemsListWorkItemsFeatureFlagsFilter(cursor);
    }
}
