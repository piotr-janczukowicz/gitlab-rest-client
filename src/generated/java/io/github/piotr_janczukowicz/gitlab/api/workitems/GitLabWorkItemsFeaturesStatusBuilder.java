package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesStatusBuilder {

    private GitLabWorkItemsFeaturesStatusStatusObject status;

    private GitLabWorkItemsFeaturesStatusBuilder() {}

    public static GitLabWorkItemsFeaturesStatusBuilder builder() {
        return new GitLabWorkItemsFeaturesStatusBuilder();
    }

    public static GitLabWorkItemsFeaturesStatusBuilder builder(final GitLabWorkItemsFeaturesStatus from) {
        return new GitLabWorkItemsFeaturesStatusBuilder()
                .status(from.status());
    }

    public GitLabWorkItemsFeaturesStatusBuilder status(final GitLabWorkItemsFeaturesStatusStatusObject status) {
        this.status = status;
        return this;
    }

    public GitLabWorkItemsFeaturesStatus build() {
        return new GitLabWorkItemsFeaturesStatus(status);
    }
}
