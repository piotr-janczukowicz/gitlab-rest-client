package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMlflowRegisteredModelLatestVersionsPayloadBuilder {

    private String name;

    private GitLabProjectMlflowRegisteredModelLatestVersionsPayloadBuilder() {}

    public static GitLabProjectMlflowRegisteredModelLatestVersionsPayloadBuilder builder() {
        return new GitLabProjectMlflowRegisteredModelLatestVersionsPayloadBuilder();
    }

    public static GitLabProjectMlflowRegisteredModelLatestVersionsPayloadBuilder builder(final GitLabProjectMlflowRegisteredModelLatestVersionsPayload from) {
        return new GitLabProjectMlflowRegisteredModelLatestVersionsPayloadBuilder()
                .name(from.name());
    }

    public GitLabProjectMlflowRegisteredModelLatestVersionsPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectMlflowRegisteredModelLatestVersionsPayload build() {
        return new GitLabProjectMlflowRegisteredModelLatestVersionsPayload(name);
    }
}
