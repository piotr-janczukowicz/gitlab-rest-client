package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMlMlflowSearchExperimentsBuilder {

    private List<GitLabMlMlflowExperiment> experiments;
    private String nextPageToken;

    private GitLabMlMlflowSearchExperimentsBuilder() {}

    public static GitLabMlMlflowSearchExperimentsBuilder builder() {
        return new GitLabMlMlflowSearchExperimentsBuilder();
    }

    public static GitLabMlMlflowSearchExperimentsBuilder builder(final GitLabMlMlflowSearchExperiments from) {
        return new GitLabMlMlflowSearchExperimentsBuilder()
                .experiments(from.experiments())
                .nextPageToken(from.nextPageToken());
    }

    public GitLabMlMlflowSearchExperimentsBuilder experiments(final List<GitLabMlMlflowExperiment> experiments) {
        this.experiments = experiments;
        return this;
    }

    public GitLabMlMlflowSearchExperimentsBuilder nextPageToken(final String nextPageToken) {
        this.nextPageToken = nextPageToken;
        return this;
    }

    public GitLabMlMlflowSearchExperiments build() {
        return new GitLabMlMlflowSearchExperiments(experiments, nextPageToken);
    }
}
