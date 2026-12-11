package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectUpdateMlMlflowApiMlflowModelVersionPayloadBuilder {

    private String name;
    private String version;
    private String description;

    private GitLabProjectUpdateMlMlflowApiMlflowModelVersionPayloadBuilder() {}

    public static GitLabProjectUpdateMlMlflowApiMlflowModelVersionPayloadBuilder builder() {
        return new GitLabProjectUpdateMlMlflowApiMlflowModelVersionPayloadBuilder();
    }

    public static GitLabProjectUpdateMlMlflowApiMlflowModelVersionPayloadBuilder builder(final GitLabProjectUpdateMlMlflowApiMlflowModelVersionPayload from) {
        return new GitLabProjectUpdateMlMlflowApiMlflowModelVersionPayloadBuilder()
                .name(from.name())
                .version(from.version())
                .description(from.description());
    }

    public GitLabProjectUpdateMlMlflowApiMlflowModelVersionPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectUpdateMlMlflowApiMlflowModelVersionPayloadBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabProjectUpdateMlMlflowApiMlflowModelVersionPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectUpdateMlMlflowApiMlflowModelVersionPayload build() {
        return new GitLabProjectUpdateMlMlflowApiMlflowModelVersionPayload(name, version, description);
    }
}
