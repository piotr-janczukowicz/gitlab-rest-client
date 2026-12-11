package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesStatusBuilder {

    private Long statusId;
    private String name;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesStatusBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesStatusBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesStatusBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesStatusBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesStatus from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesStatusBuilder()
                .statusId(from.statusId())
                .name(from.name());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesStatusBuilder statusId(final Long statusId) {
        this.statusId = statusId;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesStatusBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesStatus build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesStatus(statusId, name);
    }
}
