package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilterBuilder {

    private String cursor;

    private GitLabInstanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilterBuilder() {}

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilterBuilder builder() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilterBuilder();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilterBuilder builder(final GitLabInstanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilter from) {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilter build() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilter(cursor);
    }
}
