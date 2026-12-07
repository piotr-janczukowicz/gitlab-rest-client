package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder {

    private String fields;
    private String features;
    private GitLabGroupWorkItemsListWorkItemsLinkedItemsState state;
    private GitLabGroupWorkItemsListWorkItemsLinkedItemsLinkType linkType;
    private String cursor;

    private GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder() {}

    public static GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder builder() {
        return new GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder();
    }

    public static GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder builder(final GitLabGroupWorkItemsListWorkItemsLinkedItemsFilter from) {
        return new GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder()
                .fields(from.fields())
                .features(from.features())
                .state(from.state())
                .linkType(from.linkType())
                .cursor(from.cursor());
    }

    public GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder features(final String features) {
        this.features = features;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder state(final GitLabGroupWorkItemsListWorkItemsLinkedItemsState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder linkType(final GitLabGroupWorkItemsListWorkItemsLinkedItemsLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsLinkedItemsFilter build() {
        return new GitLabGroupWorkItemsListWorkItemsLinkedItemsFilter(fields, features, state, linkType, cursor);
    }
}
