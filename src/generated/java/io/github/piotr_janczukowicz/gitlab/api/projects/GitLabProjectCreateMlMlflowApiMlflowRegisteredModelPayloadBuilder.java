package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayloadBuilder {

    private String name;
    private String description;
    private List<GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTag> tags;

    private GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayloadBuilder() {}

    public static GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayloadBuilder builder() {
        return new GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayloadBuilder();
    }

    public static GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayloadBuilder builder(final GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayload from) {
        return new GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .tags(from.tags());
    }

    public GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayloadBuilder tags(final List<GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTag> tags) {
        this.tags = tags;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayload build() {
        return new GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayload(name, description, tags);
    }
}
