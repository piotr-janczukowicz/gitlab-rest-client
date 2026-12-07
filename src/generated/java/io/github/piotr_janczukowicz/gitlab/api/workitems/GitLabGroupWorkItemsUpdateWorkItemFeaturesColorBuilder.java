package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesColorBuilder {

    private String color;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesColorBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesColorBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesColorBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesColorBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesColor from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesColorBuilder()
                .color(from.color());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesColorBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesColor build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesColor(color);
    }
}
