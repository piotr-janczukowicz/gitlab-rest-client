package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStatusBuilder {

    private Long statusId;
    private String name;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStatusBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStatusBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStatusBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStatusBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStatus from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStatusBuilder()
                .statusId(from.statusId())
                .name(from.name());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStatusBuilder statusId(final Long statusId) {
        this.statusId = statusId;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStatusBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStatus build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStatus(statusId, name);
    }
}
