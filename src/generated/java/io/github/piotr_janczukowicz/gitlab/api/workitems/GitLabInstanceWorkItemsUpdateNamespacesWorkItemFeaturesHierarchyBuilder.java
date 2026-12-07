package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchyBuilder {

    private Long parentId;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchyBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchyBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchyBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchyBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchy from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchyBuilder()
                .parentId(from.parentId());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchyBuilder parentId(final Long parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchy build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchy(parentId);
    }
}
