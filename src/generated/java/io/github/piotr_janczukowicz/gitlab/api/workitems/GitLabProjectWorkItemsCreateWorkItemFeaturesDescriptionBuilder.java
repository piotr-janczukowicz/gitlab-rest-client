package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsCreateWorkItemFeaturesDescriptionBuilder {

    private String description;

    private GitLabProjectWorkItemsCreateWorkItemFeaturesDescriptionBuilder() {}

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesDescriptionBuilder builder() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesDescriptionBuilder();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesDescriptionBuilder builder(final GitLabProjectWorkItemsCreateWorkItemFeaturesDescription from) {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesDescriptionBuilder()
                .description(from.description());
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesDescriptionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesDescription build() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesDescription(description);
    }
}
