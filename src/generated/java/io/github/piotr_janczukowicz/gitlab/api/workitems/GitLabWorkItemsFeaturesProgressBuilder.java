package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabWorkItemsFeaturesProgressBuilder {

    private Integer progress;
    private Instant updatedAt;
    private Integer currentValue;
    private Integer startValue;
    private Integer endValue;

    private GitLabWorkItemsFeaturesProgressBuilder() {}

    public static GitLabWorkItemsFeaturesProgressBuilder builder() {
        return new GitLabWorkItemsFeaturesProgressBuilder();
    }

    public static GitLabWorkItemsFeaturesProgressBuilder builder(final GitLabWorkItemsFeaturesProgress from) {
        return new GitLabWorkItemsFeaturesProgressBuilder()
                .progress(from.progress())
                .updatedAt(from.updatedAt())
                .currentValue(from.currentValue())
                .startValue(from.startValue())
                .endValue(from.endValue());
    }

    public GitLabWorkItemsFeaturesProgressBuilder progress(final Integer progress) {
        this.progress = progress;
        return this;
    }

    public GitLabWorkItemsFeaturesProgressBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWorkItemsFeaturesProgressBuilder currentValue(final Integer currentValue) {
        this.currentValue = currentValue;
        return this;
    }

    public GitLabWorkItemsFeaturesProgressBuilder startValue(final Integer startValue) {
        this.startValue = startValue;
        return this;
    }

    public GitLabWorkItemsFeaturesProgressBuilder endValue(final Integer endValue) {
        this.endValue = endValue;
        return this;
    }

    public GitLabWorkItemsFeaturesProgress build() {
        return new GitLabWorkItemsFeaturesProgress(progress, updatedAt, currentValue, startValue, endValue);
    }
}
