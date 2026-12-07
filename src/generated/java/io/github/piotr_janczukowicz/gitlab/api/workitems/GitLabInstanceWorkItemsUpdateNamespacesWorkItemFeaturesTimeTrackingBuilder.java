package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingBuilder {

    private String timeEstimate;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelog timelog;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTracking from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingBuilder()
                .timeEstimate(from.timeEstimate())
                .timelog(from.timelog());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingBuilder timeEstimate(final String timeEstimate) {
        this.timeEstimate = timeEstimate;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingBuilder timelog(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelog timelog) {
        this.timelog = timelog;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTracking build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTracking(timeEstimate, timelog);
    }
}
