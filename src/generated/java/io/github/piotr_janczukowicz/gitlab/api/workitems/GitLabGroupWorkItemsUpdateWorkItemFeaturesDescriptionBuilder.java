package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesDescriptionBuilder {

    private String description;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesDescriptionBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesDescriptionBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesDescriptionBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesDescriptionBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesDescription from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesDescriptionBuilder()
                .description(from.description());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesDescriptionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesDescription build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesDescription(description);
    }
}
