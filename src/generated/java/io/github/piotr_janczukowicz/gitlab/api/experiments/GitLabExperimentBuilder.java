package io.github.piotr_janczukowicz.gitlab.api.experiments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabFeatureDefinition;
import java.util.List;

@Generated
public final class GitLabExperimentBuilder {

    private String key;
    private List<String> context;
    private GitLabFeatureDefinition definition;
    private GitLabExperimentCurrentStatus currentStatus;

    private GitLabExperimentBuilder() {}

    public static GitLabExperimentBuilder builder() {
        return new GitLabExperimentBuilder();
    }

    public static GitLabExperimentBuilder builder(final GitLabExperiment from) {
        return new GitLabExperimentBuilder()
                .key(from.key())
                .context(from.context())
                .definition(from.definition())
                .currentStatus(from.currentStatus());
    }

    public GitLabExperimentBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabExperimentBuilder context(final List<String> context) {
        this.context = context;
        return this;
    }

    public GitLabExperimentBuilder definition(final GitLabFeatureDefinition definition) {
        this.definition = definition;
        return this;
    }

    public GitLabExperimentBuilder currentStatus(final GitLabExperimentCurrentStatus currentStatus) {
        this.currentStatus = currentStatus;
        return this;
    }

    public GitLabExperiment build() {
        return new GitLabExperiment(key, context, definition, currentStatus);
    }
}
