package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectCreateMlMlflowApiMlflowModelVersionPayloadBuilder {

    private String name;
    private String description;
    private List<GitLabProjectCreateMlMlflowApiMlflowModelVersionTag> tags;
    private String runId;

    private GitLabProjectCreateMlMlflowApiMlflowModelVersionPayloadBuilder() {}

    public static GitLabProjectCreateMlMlflowApiMlflowModelVersionPayloadBuilder builder() {
        return new GitLabProjectCreateMlMlflowApiMlflowModelVersionPayloadBuilder();
    }

    public static GitLabProjectCreateMlMlflowApiMlflowModelVersionPayloadBuilder builder(final GitLabProjectCreateMlMlflowApiMlflowModelVersionPayload from) {
        return new GitLabProjectCreateMlMlflowApiMlflowModelVersionPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .tags(from.tags())
                .runId(from.runId());
    }

    public GitLabProjectCreateMlMlflowApiMlflowModelVersionPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowModelVersionPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowModelVersionPayloadBuilder tags(final List<GitLabProjectCreateMlMlflowApiMlflowModelVersionTag> tags) {
        this.tags = tags;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowModelVersionPayloadBuilder runId(final String runId) {
        this.runId = runId;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowModelVersionPayload build() {
        return new GitLabProjectCreateMlMlflowApiMlflowModelVersionPayload(name, description, tags, runId);
    }
}
