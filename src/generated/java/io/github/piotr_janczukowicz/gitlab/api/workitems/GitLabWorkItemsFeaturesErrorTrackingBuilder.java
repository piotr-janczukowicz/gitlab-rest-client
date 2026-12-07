package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesErrorTrackingBuilder {

    private Integer identifier;

    private GitLabWorkItemsFeaturesErrorTrackingBuilder() {}

    public static GitLabWorkItemsFeaturesErrorTrackingBuilder builder() {
        return new GitLabWorkItemsFeaturesErrorTrackingBuilder();
    }

    public static GitLabWorkItemsFeaturesErrorTrackingBuilder builder(final GitLabWorkItemsFeaturesErrorTracking from) {
        return new GitLabWorkItemsFeaturesErrorTrackingBuilder()
                .identifier(from.identifier());
    }

    public GitLabWorkItemsFeaturesErrorTrackingBuilder identifier(final Integer identifier) {
        this.identifier = identifier;
        return this;
    }

    public GitLabWorkItemsFeaturesErrorTracking build() {
        return new GitLabWorkItemsFeaturesErrorTracking(identifier);
    }
}
