package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsCreateWorkItemFeaturesColorBuilder {

    private String color;

    private GitLabGroupWorkItemsCreateWorkItemFeaturesColorBuilder() {}

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesColorBuilder builder() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesColorBuilder();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesColorBuilder builder(final GitLabGroupWorkItemsCreateWorkItemFeaturesColor from) {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesColorBuilder()
                .color(from.color());
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesColorBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesColor build() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesColor(color);
    }
}
