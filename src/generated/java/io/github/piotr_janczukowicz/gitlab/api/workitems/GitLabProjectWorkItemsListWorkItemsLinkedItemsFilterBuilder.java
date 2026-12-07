package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsListWorkItemsLinkedItemsFilterBuilder {

    private String fields;
    private String features;
    private GitLabProjectWorkItemsListWorkItemsLinkedItemsState state;
    private GitLabProjectWorkItemsListWorkItemsLinkedItemsLinkType linkType;
    private String cursor;

    private GitLabProjectWorkItemsListWorkItemsLinkedItemsFilterBuilder() {}

    public static GitLabProjectWorkItemsListWorkItemsLinkedItemsFilterBuilder builder() {
        return new GitLabProjectWorkItemsListWorkItemsLinkedItemsFilterBuilder();
    }

    public static GitLabProjectWorkItemsListWorkItemsLinkedItemsFilterBuilder builder(final GitLabProjectWorkItemsListWorkItemsLinkedItemsFilter from) {
        return new GitLabProjectWorkItemsListWorkItemsLinkedItemsFilterBuilder()
                .fields(from.fields())
                .features(from.features())
                .state(from.state())
                .linkType(from.linkType())
                .cursor(from.cursor());
    }

    public GitLabProjectWorkItemsListWorkItemsLinkedItemsFilterBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsLinkedItemsFilterBuilder features(final String features) {
        this.features = features;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsLinkedItemsFilterBuilder state(final GitLabProjectWorkItemsListWorkItemsLinkedItemsState state) {
        this.state = state;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsLinkedItemsFilterBuilder linkType(final GitLabProjectWorkItemsListWorkItemsLinkedItemsLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsLinkedItemsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsLinkedItemsFilter build() {
        return new GitLabProjectWorkItemsListWorkItemsLinkedItemsFilter(fields, features, state, linkType, cursor);
    }
}
