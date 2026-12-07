package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesColorBuilder {

    private String color;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesColorBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesColorBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesColorBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesColorBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesColor from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesColorBuilder()
                .color(from.color());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesColorBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesColor build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesColor(color);
    }
}
