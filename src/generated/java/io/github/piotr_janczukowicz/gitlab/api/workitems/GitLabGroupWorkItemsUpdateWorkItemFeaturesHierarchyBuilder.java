package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesHierarchyBuilder {

    private Long parentId;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesHierarchyBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesHierarchyBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesHierarchyBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesHierarchyBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesHierarchy from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesHierarchyBuilder()
                .parentId(from.parentId());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesHierarchyBuilder parentId(final Long parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesHierarchy build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesHierarchy(parentId);
    }
}
