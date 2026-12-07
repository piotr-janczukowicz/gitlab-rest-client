package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesDescriptionBuilder {

    private String description;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesDescriptionBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesDescriptionBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesDescriptionBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesDescriptionBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesDescription from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesDescriptionBuilder()
                .description(from.description());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesDescriptionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesDescription build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesDescription(description);
    }
}
