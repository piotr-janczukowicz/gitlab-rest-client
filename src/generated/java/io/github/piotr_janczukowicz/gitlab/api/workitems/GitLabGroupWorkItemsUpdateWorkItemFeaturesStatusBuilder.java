package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesStatusBuilder {

    private Long statusId;
    private String name;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesStatusBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesStatusBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesStatusBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesStatusBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesStatus from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesStatusBuilder()
                .statusId(from.statusId())
                .name(from.name());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesStatusBuilder statusId(final Long statusId) {
        this.statusId = statusId;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesStatusBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesStatus build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesStatus(statusId, name);
    }
}
