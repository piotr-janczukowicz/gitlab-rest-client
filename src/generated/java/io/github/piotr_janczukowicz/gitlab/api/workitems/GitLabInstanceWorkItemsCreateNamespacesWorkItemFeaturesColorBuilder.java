package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesColorBuilder {

    private String color;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesColorBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesColorBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesColorBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesColorBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesColor from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesColorBuilder()
                .color(from.color());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesColorBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesColor build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesColor(color);
    }
}
