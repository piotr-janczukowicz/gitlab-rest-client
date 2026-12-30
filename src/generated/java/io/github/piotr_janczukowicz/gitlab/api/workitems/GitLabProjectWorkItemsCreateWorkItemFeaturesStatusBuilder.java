package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsCreateWorkItemFeaturesStatusBuilder {

    private Long statusId;
    private String name;

    private GitLabProjectWorkItemsCreateWorkItemFeaturesStatusBuilder() {}

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesStatusBuilder builder() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesStatusBuilder();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesStatusBuilder builder(final GitLabProjectWorkItemsCreateWorkItemFeaturesStatus from) {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesStatusBuilder()
                .statusId(from.statusId())
                .name(from.name());
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesStatusBuilder statusId(final Long statusId) {
        this.statusId = statusId;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesStatusBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesStatus build() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesStatus(statusId, name);
    }
}
