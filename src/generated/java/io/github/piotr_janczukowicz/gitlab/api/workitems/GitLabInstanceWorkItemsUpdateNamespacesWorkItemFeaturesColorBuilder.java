package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesColorBuilder {

    private String color;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesColorBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesColorBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesColorBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesColorBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesColor from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesColorBuilder()
                .color(from.color());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesColorBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesColor build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesColor(color);
    }
}
