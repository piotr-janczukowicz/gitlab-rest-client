package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesTimeTrackingHumanReadableAttributesBuilder {

    private String timeEstimate;
    private String totalTimeSpent;

    private GitLabWorkItemsFeaturesTimeTrackingHumanReadableAttributesBuilder() {}

    public static GitLabWorkItemsFeaturesTimeTrackingHumanReadableAttributesBuilder builder() {
        return new GitLabWorkItemsFeaturesTimeTrackingHumanReadableAttributesBuilder();
    }

    public static GitLabWorkItemsFeaturesTimeTrackingHumanReadableAttributesBuilder builder(final GitLabWorkItemsFeaturesTimeTrackingHumanReadableAttributes from) {
        return new GitLabWorkItemsFeaturesTimeTrackingHumanReadableAttributesBuilder()
                .timeEstimate(from.timeEstimate())
                .totalTimeSpent(from.totalTimeSpent());
    }

    public GitLabWorkItemsFeaturesTimeTrackingHumanReadableAttributesBuilder timeEstimate(final String timeEstimate) {
        this.timeEstimate = timeEstimate;
        return this;
    }

    public GitLabWorkItemsFeaturesTimeTrackingHumanReadableAttributesBuilder totalTimeSpent(final String totalTimeSpent) {
        this.totalTimeSpent = totalTimeSpent;
        return this;
    }

    public GitLabWorkItemsFeaturesTimeTrackingHumanReadableAttributes build() {
        return new GitLabWorkItemsFeaturesTimeTrackingHumanReadableAttributes(timeEstimate, totalTimeSpent);
    }
}
