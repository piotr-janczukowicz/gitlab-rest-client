package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsCreateWorkItemFeaturesDescriptionBuilder {

    private String description;

    private GitLabGroupWorkItemsCreateWorkItemFeaturesDescriptionBuilder() {}

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesDescriptionBuilder builder() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesDescriptionBuilder();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesDescriptionBuilder builder(final GitLabGroupWorkItemsCreateWorkItemFeaturesDescription from) {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesDescriptionBuilder()
                .description(from.description());
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesDescriptionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesDescription build() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesDescription(description);
    }
}
