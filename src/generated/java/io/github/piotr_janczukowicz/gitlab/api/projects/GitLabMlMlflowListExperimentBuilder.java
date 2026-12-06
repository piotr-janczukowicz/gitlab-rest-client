package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMlMlflowListExperimentBuilder {

    private List<GitLabMlMlflowExperiment> experiments;
    private String nextPageToken;

    private GitLabMlMlflowListExperimentBuilder() {}

    public static GitLabMlMlflowListExperimentBuilder builder() {
        return new GitLabMlMlflowListExperimentBuilder();
    }

    public static GitLabMlMlflowListExperimentBuilder builder(final GitLabMlMlflowListExperiment from) {
        return new GitLabMlMlflowListExperimentBuilder()
                .experiments(from.experiments())
                .nextPageToken(from.nextPageToken());
    }

    public GitLabMlMlflowListExperimentBuilder experiments(final List<GitLabMlMlflowExperiment> experiments) {
        this.experiments = experiments;
        return this;
    }

    public GitLabMlMlflowListExperimentBuilder nextPageToken(final String nextPageToken) {
        this.nextPageToken = nextPageToken;
        return this;
    }

    public GitLabMlMlflowListExperiment build() {
        return new GitLabMlMlflowListExperiment(experiments, nextPageToken);
    }
}
