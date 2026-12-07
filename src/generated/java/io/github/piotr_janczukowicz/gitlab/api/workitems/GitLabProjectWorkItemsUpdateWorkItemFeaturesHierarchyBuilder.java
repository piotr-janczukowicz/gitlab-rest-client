package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesHierarchyBuilder {

    private Long parentId;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesHierarchyBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesHierarchyBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesHierarchyBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesHierarchyBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesHierarchy from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesHierarchyBuilder()
                .parentId(from.parentId());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesHierarchyBuilder parentId(final Long parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesHierarchy build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesHierarchy(parentId);
    }
}
