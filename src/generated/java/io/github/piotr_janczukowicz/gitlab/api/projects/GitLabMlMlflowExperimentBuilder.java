package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMlMlflowExperimentBuilder {

    private String experimentId;
    private String name;
    private String lifecycleStage;
    private String artifactLocation;
    private List<GitLabMlMlflowKeyValue> tags;

    private GitLabMlMlflowExperimentBuilder() {}

    public static GitLabMlMlflowExperimentBuilder builder() {
        return new GitLabMlMlflowExperimentBuilder();
    }

    public static GitLabMlMlflowExperimentBuilder builder(final GitLabMlMlflowExperiment from) {
        return new GitLabMlMlflowExperimentBuilder()
                .experimentId(from.experimentId())
                .name(from.name())
                .lifecycleStage(from.lifecycleStage())
                .artifactLocation(from.artifactLocation())
                .tags(from.tags());
    }

    public GitLabMlMlflowExperimentBuilder experimentId(final String experimentId) {
        this.experimentId = experimentId;
        return this;
    }

    public GitLabMlMlflowExperimentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMlMlflowExperimentBuilder lifecycleStage(final String lifecycleStage) {
        this.lifecycleStage = lifecycleStage;
        return this;
    }

    public GitLabMlMlflowExperimentBuilder artifactLocation(final String artifactLocation) {
        this.artifactLocation = artifactLocation;
        return this;
    }

    public GitLabMlMlflowExperimentBuilder tags(final List<GitLabMlMlflowKeyValue> tags) {
        this.tags = tags;
        return this;
    }

    public GitLabMlMlflowExperiment build() {
        return new GitLabMlMlflowExperiment(experimentId, name, lifecycleStage, artifactLocation, tags);
    }
}
