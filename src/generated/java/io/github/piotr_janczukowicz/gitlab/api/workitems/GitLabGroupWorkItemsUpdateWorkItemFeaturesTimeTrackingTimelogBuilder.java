package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder {

    private String timeSpent;
    private Instant spentAt;
    private String summary;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder()
                .timeSpent(from.timeSpent())
                .spentAt(from.spentAt())
                .summary(from.summary());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder timeSpent(final String timeSpent) {
        this.timeSpent = timeSpent;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder spentAt(final Instant spentAt) {
        this.spentAt = spentAt;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog(timeSpent, spentAt, summary);
    }
}
