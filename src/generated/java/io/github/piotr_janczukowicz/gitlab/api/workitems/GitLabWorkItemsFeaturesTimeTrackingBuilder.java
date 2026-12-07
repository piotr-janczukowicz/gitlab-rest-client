package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemsFeaturesTimeTrackingBuilder {

    private Integer timeEstimate;
    private Integer totalTimeSpent;
    private GitLabWorkItemsFeaturesTimeTrackingHumanReadableAttributes humanReadableAttributes;
    private List<GitLabWorkItemsFeaturesTimeTrackingTimelog> timelogs;

    private GitLabWorkItemsFeaturesTimeTrackingBuilder() {}

    public static GitLabWorkItemsFeaturesTimeTrackingBuilder builder() {
        return new GitLabWorkItemsFeaturesTimeTrackingBuilder();
    }

    public static GitLabWorkItemsFeaturesTimeTrackingBuilder builder(final GitLabWorkItemsFeaturesTimeTracking from) {
        return new GitLabWorkItemsFeaturesTimeTrackingBuilder()
                .timeEstimate(from.timeEstimate())
                .totalTimeSpent(from.totalTimeSpent())
                .humanReadableAttributes(from.humanReadableAttributes())
                .timelogs(from.timelogs());
    }

    public GitLabWorkItemsFeaturesTimeTrackingBuilder timeEstimate(final Integer timeEstimate) {
        this.timeEstimate = timeEstimate;
        return this;
    }

    public GitLabWorkItemsFeaturesTimeTrackingBuilder totalTimeSpent(final Integer totalTimeSpent) {
        this.totalTimeSpent = totalTimeSpent;
        return this;
    }

    public GitLabWorkItemsFeaturesTimeTrackingBuilder humanReadableAttributes(final GitLabWorkItemsFeaturesTimeTrackingHumanReadableAttributes humanReadableAttributes) {
        this.humanReadableAttributes = humanReadableAttributes;
        return this;
    }

    public GitLabWorkItemsFeaturesTimeTrackingBuilder timelogs(final List<GitLabWorkItemsFeaturesTimeTrackingTimelog> timelogs) {
        this.timelogs = timelogs;
        return this;
    }

    public GitLabWorkItemsFeaturesTimeTracking build() {
        return new GitLabWorkItemsFeaturesTimeTracking(timeEstimate, totalTimeSpent, humanReadableAttributes, timelogs);
    }
}
