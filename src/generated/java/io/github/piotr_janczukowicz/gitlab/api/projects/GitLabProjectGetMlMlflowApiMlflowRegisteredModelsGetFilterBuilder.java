package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectGetMlMlflowApiMlflowRegisteredModelsGetFilterBuilder {

    private String name;

    private GitLabProjectGetMlMlflowApiMlflowRegisteredModelsGetFilterBuilder() {}

    public static GitLabProjectGetMlMlflowApiMlflowRegisteredModelsGetFilterBuilder builder() {
        return new GitLabProjectGetMlMlflowApiMlflowRegisteredModelsGetFilterBuilder();
    }

    public static GitLabProjectGetMlMlflowApiMlflowRegisteredModelsGetFilterBuilder builder(final GitLabProjectGetMlMlflowApiMlflowRegisteredModelsGetFilter from) {
        return new GitLabProjectGetMlMlflowApiMlflowRegisteredModelsGetFilterBuilder()
                .name(from.name());
    }

    public GitLabProjectGetMlMlflowApiMlflowRegisteredModelsGetFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowRegisteredModelsGetFilter build() {
        return new GitLabProjectGetMlMlflowApiMlflowRegisteredModelsGetFilter(name);
    }
}
