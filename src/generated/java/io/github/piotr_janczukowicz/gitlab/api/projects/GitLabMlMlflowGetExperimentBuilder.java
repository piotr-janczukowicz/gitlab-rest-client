package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlMlflowGetExperimentBuilder {

    private GitLabMlMlflowExperiment experiment;

    private GitLabMlMlflowGetExperimentBuilder() {}

    public static GitLabMlMlflowGetExperimentBuilder builder() {
        return new GitLabMlMlflowGetExperimentBuilder();
    }

    public static GitLabMlMlflowGetExperimentBuilder builder(final GitLabMlMlflowGetExperiment from) {
        return new GitLabMlMlflowGetExperimentBuilder()
                .experiment(from.experiment());
    }

    public GitLabMlMlflowGetExperimentBuilder experiment(final GitLabMlMlflowExperiment experiment) {
        this.experiment = experiment;
        return this;
    }

    public GitLabMlMlflowGetExperiment build() {
        return new GitLabMlMlflowGetExperiment(experiment);
    }
}
