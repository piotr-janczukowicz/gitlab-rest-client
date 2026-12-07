package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesDescriptionBuilder {

    private String description;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesDescriptionBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesDescriptionBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesDescriptionBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesDescriptionBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesDescription from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesDescriptionBuilder()
                .description(from.description());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesDescriptionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesDescription build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesDescription(description);
    }
}
