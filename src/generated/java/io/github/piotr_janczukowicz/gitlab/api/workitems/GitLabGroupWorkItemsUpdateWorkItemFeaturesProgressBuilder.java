package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesProgressBuilder {

    private int currentValue;
    private Integer startValue;
    private Integer endValue;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesProgressBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesProgressBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesProgressBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesProgressBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesProgress from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesProgressBuilder()
                .currentValue(from.currentValue())
                .startValue(from.startValue())
                .endValue(from.endValue());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesProgressBuilder currentValue(final int currentValue) {
        this.currentValue = currentValue;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesProgressBuilder startValue(final Integer startValue) {
        this.startValue = startValue;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesProgressBuilder endValue(final Integer endValue) {
        this.endValue = endValue;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesProgress build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesProgress(currentValue, startValue, endValue);
    }
}
