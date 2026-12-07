package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelogBuilder {

    private String timeSpent;
    private Instant spentAt;
    private String summary;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelogBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelogBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelogBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelogBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelog from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelogBuilder()
                .timeSpent(from.timeSpent())
                .spentAt(from.spentAt())
                .summary(from.summary());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelogBuilder timeSpent(final String timeSpent) {
        this.timeSpent = timeSpent;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelogBuilder spentAt(final Instant spentAt) {
        this.spentAt = spentAt;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelogBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelog build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelog(timeSpent, spentAt, summary);
    }
}
