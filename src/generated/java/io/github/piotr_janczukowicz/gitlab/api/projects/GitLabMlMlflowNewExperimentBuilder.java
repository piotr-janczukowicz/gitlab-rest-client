package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlMlflowNewExperimentBuilder {

    private String experimentId;

    private GitLabMlMlflowNewExperimentBuilder() {}

    public static GitLabMlMlflowNewExperimentBuilder builder() {
        return new GitLabMlMlflowNewExperimentBuilder();
    }

    public static GitLabMlMlflowNewExperimentBuilder builder(final GitLabMlMlflowNewExperiment from) {
        return new GitLabMlMlflowNewExperimentBuilder()
                .experimentId(from.experimentId());
    }

    public GitLabMlMlflowNewExperimentBuilder experimentId(final String experimentId) {
        this.experimentId = experimentId;
        return this;
    }

    public GitLabMlMlflowNewExperiment build() {
        return new GitLabMlMlflowNewExperiment(experimentId);
    }
}
