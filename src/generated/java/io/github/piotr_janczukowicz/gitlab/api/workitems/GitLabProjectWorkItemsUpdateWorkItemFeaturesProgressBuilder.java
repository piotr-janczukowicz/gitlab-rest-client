package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesProgressBuilder {

    private int currentValue;
    private Integer startValue;
    private Integer endValue;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesProgressBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesProgressBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesProgressBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesProgressBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesProgress from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesProgressBuilder()
                .currentValue(from.currentValue())
                .startValue(from.startValue())
                .endValue(from.endValue());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesProgressBuilder currentValue(final int currentValue) {
        this.currentValue = currentValue;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesProgressBuilder startValue(final Integer startValue) {
        this.startValue = startValue;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesProgressBuilder endValue(final Integer endValue) {
        this.endValue = endValue;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesProgress build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesProgress(currentValue, startValue, endValue);
    }
}
