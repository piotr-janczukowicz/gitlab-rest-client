package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsCreateWorkItemFeaturesColorBuilder {

    private String color;

    private GitLabProjectWorkItemsCreateWorkItemFeaturesColorBuilder() {}

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesColorBuilder builder() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesColorBuilder();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesColorBuilder builder(final GitLabProjectWorkItemsCreateWorkItemFeaturesColor from) {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesColorBuilder()
                .color(from.color());
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesColorBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesColor build() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesColor(color);
    }
}
