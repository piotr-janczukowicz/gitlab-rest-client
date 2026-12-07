package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilterBuilder {

    private String fields;
    private String features;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsState state;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsLinkType linkType;
    private String cursor;

    private GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilterBuilder() {}

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilterBuilder builder() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilterBuilder();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilterBuilder builder(final GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilter from) {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilterBuilder()
                .fields(from.fields())
                .features(from.features())
                .state(from.state())
                .linkType(from.linkType())
                .cursor(from.cursor());
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilterBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilterBuilder features(final String features) {
        this.features = features;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilterBuilder state(final GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsState state) {
        this.state = state;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilterBuilder linkType(final GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilter build() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilter(fields, features, state, linkType, cursor);
    }
}
