package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsListWorkItemsChildrenFilterBuilder {

    private String fields;
    private String features;
    private GitLabProjectWorkItemsListWorkItemsChildrenState state;
    private String cursor;

    private GitLabProjectWorkItemsListWorkItemsChildrenFilterBuilder() {}

    public static GitLabProjectWorkItemsListWorkItemsChildrenFilterBuilder builder() {
        return new GitLabProjectWorkItemsListWorkItemsChildrenFilterBuilder();
    }

    public static GitLabProjectWorkItemsListWorkItemsChildrenFilterBuilder builder(final GitLabProjectWorkItemsListWorkItemsChildrenFilter from) {
        return new GitLabProjectWorkItemsListWorkItemsChildrenFilterBuilder()
                .fields(from.fields())
                .features(from.features())
                .state(from.state())
                .cursor(from.cursor());
    }

    public GitLabProjectWorkItemsListWorkItemsChildrenFilterBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsChildrenFilterBuilder features(final String features) {
        this.features = features;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsChildrenFilterBuilder state(final GitLabProjectWorkItemsListWorkItemsChildrenState state) {
        this.state = state;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsChildrenFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsChildrenFilter build() {
        return new GitLabProjectWorkItemsListWorkItemsChildrenFilter(fields, features, state, cursor);
    }
}
