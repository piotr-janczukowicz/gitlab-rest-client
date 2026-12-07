package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilterBuilder {

    private String fields;
    private String features;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenState state;
    private String cursor;

    private GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilterBuilder() {}

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilterBuilder builder() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilterBuilder();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilterBuilder builder(final GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilter from) {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilterBuilder()
                .fields(from.fields())
                .features(from.features())
                .state(from.state())
                .cursor(from.cursor());
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilterBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilterBuilder features(final String features) {
        this.features = features;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilterBuilder state(final GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenState state) {
        this.state = state;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilter build() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilter(fields, features, state, cursor);
    }
}
