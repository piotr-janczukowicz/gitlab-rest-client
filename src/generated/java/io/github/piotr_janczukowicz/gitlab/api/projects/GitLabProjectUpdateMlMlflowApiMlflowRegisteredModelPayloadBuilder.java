package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectUpdateMlMlflowApiMlflowRegisteredModelPayloadBuilder {

    private String name;
    private String description;

    private GitLabProjectUpdateMlMlflowApiMlflowRegisteredModelPayloadBuilder() {}

    public static GitLabProjectUpdateMlMlflowApiMlflowRegisteredModelPayloadBuilder builder() {
        return new GitLabProjectUpdateMlMlflowApiMlflowRegisteredModelPayloadBuilder();
    }

    public static GitLabProjectUpdateMlMlflowApiMlflowRegisteredModelPayloadBuilder builder(final GitLabProjectUpdateMlMlflowApiMlflowRegisteredModelPayload from) {
        return new GitLabProjectUpdateMlMlflowApiMlflowRegisteredModelPayloadBuilder()
                .name(from.name())
                .description(from.description());
    }

    public GitLabProjectUpdateMlMlflowApiMlflowRegisteredModelPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectUpdateMlMlflowApiMlflowRegisteredModelPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectUpdateMlMlflowApiMlflowRegisteredModelPayload build() {
        return new GitLabProjectUpdateMlMlflowApiMlflowRegisteredModelPayload(name, description);
    }
}
