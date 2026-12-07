package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesProgressBuilder {

    private int currentValue;
    private Integer startValue;
    private Integer endValue;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesProgressBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesProgressBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesProgressBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesProgressBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesProgress from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesProgressBuilder()
                .currentValue(from.currentValue())
                .startValue(from.startValue())
                .endValue(from.endValue());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesProgressBuilder currentValue(final int currentValue) {
        this.currentValue = currentValue;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesProgressBuilder startValue(final Integer startValue) {
        this.startValue = startValue;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesProgressBuilder endValue(final Integer endValue) {
        this.endValue = endValue;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesProgress build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesProgress(currentValue, startValue, endValue);
    }
}
