package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayloadBuilder {

    private String experimentId;
    private String key;
    private String value;

    private GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayloadBuilder() {}

    public static GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayloadBuilder builder() {
        return new GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayloadBuilder();
    }

    public static GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayloadBuilder builder(final GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayload from) {
        return new GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayloadBuilder()
                .experimentId(from.experimentId())
                .key(from.key())
                .value(from.value());
    }

    public GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayloadBuilder experimentId(final String experimentId) {
        this.experimentId = experimentId;
        return this;
    }

    public GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayload build() {
        return new GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayload(experimentId, key, value);
    }
}
