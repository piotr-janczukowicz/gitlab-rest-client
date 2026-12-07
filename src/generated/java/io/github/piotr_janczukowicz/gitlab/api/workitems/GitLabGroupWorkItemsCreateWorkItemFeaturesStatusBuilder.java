package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsCreateWorkItemFeaturesStatusBuilder {

    private Long statusId;

    private GitLabGroupWorkItemsCreateWorkItemFeaturesStatusBuilder() {}

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesStatusBuilder builder() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesStatusBuilder();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesStatusBuilder builder(final GitLabGroupWorkItemsCreateWorkItemFeaturesStatus from) {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesStatusBuilder()
                .statusId(from.statusId());
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesStatusBuilder statusId(final Long statusId) {
        this.statusId = statusId;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesStatus build() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesStatus(statusId);
    }
}
