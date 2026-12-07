package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesHierarchyBuilder {

    private GitLabWorkItemsFeaturesHierarchyParent parent;
    private Boolean hasParent;

    private GitLabWorkItemsFeaturesHierarchyBuilder() {}

    public static GitLabWorkItemsFeaturesHierarchyBuilder builder() {
        return new GitLabWorkItemsFeaturesHierarchyBuilder();
    }

    public static GitLabWorkItemsFeaturesHierarchyBuilder builder(final GitLabWorkItemsFeaturesHierarchy from) {
        return new GitLabWorkItemsFeaturesHierarchyBuilder()
                .parent(from.parent())
                .hasParent(from.hasParent());
    }

    public GitLabWorkItemsFeaturesHierarchyBuilder parent(final GitLabWorkItemsFeaturesHierarchyParent parent) {
        this.parent = parent;
        return this;
    }

    public GitLabWorkItemsFeaturesHierarchyBuilder hasParent(final Boolean hasParent) {
        this.hasParent = hasParent;
        return this;
    }

    public GitLabWorkItemsFeaturesHierarchy build() {
        return new GitLabWorkItemsFeaturesHierarchy(parent, hasParent);
    }
}
