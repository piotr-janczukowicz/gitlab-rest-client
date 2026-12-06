package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectCreateMlMlflowApiMlflowExperimentPayloadBuilder {

    private String name;
    private List<GitLabProjectCreateMlMlflowApiMlflowExperimentTag> tags;
    private String artifactLocation;

    private GitLabProjectCreateMlMlflowApiMlflowExperimentPayloadBuilder() {}

    public static GitLabProjectCreateMlMlflowApiMlflowExperimentPayloadBuilder builder() {
        return new GitLabProjectCreateMlMlflowApiMlflowExperimentPayloadBuilder();
    }

    public static GitLabProjectCreateMlMlflowApiMlflowExperimentPayloadBuilder builder(final GitLabProjectCreateMlMlflowApiMlflowExperimentPayload from) {
        return new GitLabProjectCreateMlMlflowApiMlflowExperimentPayloadBuilder()
                .name(from.name())
                .tags(from.tags())
                .artifactLocation(from.artifactLocation());
    }

    public GitLabProjectCreateMlMlflowApiMlflowExperimentPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowExperimentPayloadBuilder tags(final List<GitLabProjectCreateMlMlflowApiMlflowExperimentTag> tags) {
        this.tags = tags;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowExperimentPayloadBuilder artifactLocation(final String artifactLocation) {
        this.artifactLocation = artifactLocation;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowExperimentPayload build() {
        return new GitLabProjectCreateMlMlflowApiMlflowExperimentPayload(name, tags, artifactLocation);
    }
}
