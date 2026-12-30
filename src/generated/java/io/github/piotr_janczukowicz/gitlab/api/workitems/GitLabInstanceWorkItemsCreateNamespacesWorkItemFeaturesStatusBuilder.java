package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatusBuilder {

    private Long statusId;
    private String name;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatusBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatusBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatusBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatusBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatus from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatusBuilder()
                .statusId(from.statusId())
                .name(from.name());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatusBuilder statusId(final Long statusId) {
        this.statusId = statusId;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatusBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatus build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatus(statusId, name);
    }
}
