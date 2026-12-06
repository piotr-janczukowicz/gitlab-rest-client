package io.github.piotr_janczukowicz.gitlab.api.experiments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabExperimentAssignmentBuilder {

    private String experiment;
    private String variant;
    private String contextKey;
    private Boolean cached;

    private GitLabExperimentAssignmentBuilder() {}

    public static GitLabExperimentAssignmentBuilder builder() {
        return new GitLabExperimentAssignmentBuilder();
    }

    public static GitLabExperimentAssignmentBuilder builder(final GitLabExperimentAssignment from) {
        return new GitLabExperimentAssignmentBuilder()
                .experiment(from.experiment())
                .variant(from.variant())
                .contextKey(from.contextKey())
                .cached(from.cached());
    }

    public GitLabExperimentAssignmentBuilder experiment(final String experiment) {
        this.experiment = experiment;
        return this;
    }

    public GitLabExperimentAssignmentBuilder variant(final String variant) {
        this.variant = variant;
        return this;
    }

    public GitLabExperimentAssignmentBuilder contextKey(final String contextKey) {
        this.contextKey = contextKey;
        return this;
    }

    public GitLabExperimentAssignmentBuilder cached(final Boolean cached) {
        this.cached = cached;
        return this;
    }

    public GitLabExperimentAssignment build() {
        return new GitLabExperimentAssignment(experiment, variant, contextKey, cached);
    }
}
