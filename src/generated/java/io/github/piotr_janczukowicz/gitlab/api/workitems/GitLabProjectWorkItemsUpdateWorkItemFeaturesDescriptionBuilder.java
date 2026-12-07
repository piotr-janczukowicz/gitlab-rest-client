package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesDescriptionBuilder {

    private String description;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesDescriptionBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesDescriptionBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesDescriptionBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesDescriptionBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesDescription from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesDescriptionBuilder()
                .description(from.description());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesDescriptionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesDescription build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesDescription(description);
    }
}
