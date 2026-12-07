package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingBuilder {

    private String timeEstimate;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog timelog;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTracking from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingBuilder()
                .timeEstimate(from.timeEstimate())
                .timelog(from.timelog());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingBuilder timeEstimate(final String timeEstimate) {
        this.timeEstimate = timeEstimate;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingBuilder timelog(final GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog timelog) {
        this.timelog = timelog;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTracking build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTracking(timeEstimate, timelog);
    }
}
