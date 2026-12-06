package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDeleteMlMlflowApiMlflowExperimentPayloadBuilder {

    private String experimentId;

    private GitLabProjectDeleteMlMlflowApiMlflowExperimentPayloadBuilder() {}

    public static GitLabProjectDeleteMlMlflowApiMlflowExperimentPayloadBuilder builder() {
        return new GitLabProjectDeleteMlMlflowApiMlflowExperimentPayloadBuilder();
    }

    public static GitLabProjectDeleteMlMlflowApiMlflowExperimentPayloadBuilder builder(final GitLabProjectDeleteMlMlflowApiMlflowExperimentPayload from) {
        return new GitLabProjectDeleteMlMlflowApiMlflowExperimentPayloadBuilder()
                .experimentId(from.experimentId());
    }

    public GitLabProjectDeleteMlMlflowApiMlflowExperimentPayloadBuilder experimentId(final String experimentId) {
        this.experimentId = experimentId;
        return this;
    }

    public GitLabProjectDeleteMlMlflowApiMlflowExperimentPayload build() {
        return new GitLabProjectDeleteMlMlflowApiMlflowExperimentPayload(experimentId);
    }
}
