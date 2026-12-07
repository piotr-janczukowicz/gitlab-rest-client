package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsCreateWorkItemFeaturesHierarchyBuilder {

    private Long parentId;

    private GitLabProjectWorkItemsCreateWorkItemFeaturesHierarchyBuilder() {}

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesHierarchyBuilder builder() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesHierarchyBuilder();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesHierarchyBuilder builder(final GitLabProjectWorkItemsCreateWorkItemFeaturesHierarchy from) {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesHierarchyBuilder()
                .parentId(from.parentId());
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesHierarchyBuilder parentId(final Long parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesHierarchy build() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesHierarchy(parentId);
    }
}
