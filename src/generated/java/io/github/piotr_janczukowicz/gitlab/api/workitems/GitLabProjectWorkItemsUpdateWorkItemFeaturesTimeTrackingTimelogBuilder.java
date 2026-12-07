package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder {

    private String timeSpent;
    private Instant spentAt;
    private String summary;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder()
                .timeSpent(from.timeSpent())
                .spentAt(from.spentAt())
                .summary(from.summary());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder timeSpent(final String timeSpent) {
        this.timeSpent = timeSpent;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder spentAt(final Instant spentAt) {
        this.spentAt = spentAt;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog(timeSpent, spentAt, summary);
    }
}
