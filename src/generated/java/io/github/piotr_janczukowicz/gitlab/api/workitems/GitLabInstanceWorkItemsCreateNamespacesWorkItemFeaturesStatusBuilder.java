package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatusBuilder {

    private Long statusId;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatusBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatusBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatusBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatusBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatus from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatusBuilder()
                .statusId(from.statusId());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatusBuilder statusId(final Long statusId) {
        this.statusId = statusId;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatus build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatus(statusId);
    }
}
