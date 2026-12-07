package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsCreateWorkItemFeaturesHierarchyBuilder {

    private Long parentId;

    private GitLabGroupWorkItemsCreateWorkItemFeaturesHierarchyBuilder() {}

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesHierarchyBuilder builder() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesHierarchyBuilder();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesHierarchyBuilder builder(final GitLabGroupWorkItemsCreateWorkItemFeaturesHierarchy from) {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesHierarchyBuilder()
                .parentId(from.parentId());
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesHierarchyBuilder parentId(final Long parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesHierarchy build() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesHierarchy(parentId);
    }
}
