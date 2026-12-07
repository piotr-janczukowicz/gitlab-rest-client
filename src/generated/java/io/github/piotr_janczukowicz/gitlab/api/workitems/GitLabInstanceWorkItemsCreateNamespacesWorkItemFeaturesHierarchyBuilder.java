package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchyBuilder {

    private Long parentId;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchyBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchyBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchyBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchyBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchy from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchyBuilder()
                .parentId(from.parentId());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchyBuilder parentId(final Long parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchy build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchy(parentId);
    }
}
