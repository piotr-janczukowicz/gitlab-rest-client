package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsListWorkItemsChildrenFilterBuilder {

    private String fields;
    private String features;
    private GitLabGroupWorkItemsListWorkItemsChildrenState state;
    private String cursor;

    private GitLabGroupWorkItemsListWorkItemsChildrenFilterBuilder() {}

    public static GitLabGroupWorkItemsListWorkItemsChildrenFilterBuilder builder() {
        return new GitLabGroupWorkItemsListWorkItemsChildrenFilterBuilder();
    }

    public static GitLabGroupWorkItemsListWorkItemsChildrenFilterBuilder builder(final GitLabGroupWorkItemsListWorkItemsChildrenFilter from) {
        return new GitLabGroupWorkItemsListWorkItemsChildrenFilterBuilder()
                .fields(from.fields())
                .features(from.features())
                .state(from.state())
                .cursor(from.cursor());
    }

    public GitLabGroupWorkItemsListWorkItemsChildrenFilterBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsChildrenFilterBuilder features(final String features) {
        this.features = features;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsChildrenFilterBuilder state(final GitLabGroupWorkItemsListWorkItemsChildrenState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsChildrenFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsChildrenFilter build() {
        return new GitLabGroupWorkItemsListWorkItemsChildrenFilter(fields, features, state, cursor);
    }
}
