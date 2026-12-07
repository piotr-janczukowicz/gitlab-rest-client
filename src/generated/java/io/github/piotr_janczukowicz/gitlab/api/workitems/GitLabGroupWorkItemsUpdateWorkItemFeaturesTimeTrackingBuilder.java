package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingBuilder {

    private String timeEstimate;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog timelog;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTracking from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingBuilder()
                .timeEstimate(from.timeEstimate())
                .timelog(from.timelog());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingBuilder timeEstimate(final String timeEstimate) {
        this.timeEstimate = timeEstimate;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingBuilder timelog(final GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog timelog) {
        this.timelog = timelog;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTracking build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTracking(timeEstimate, timelog);
    }
}
