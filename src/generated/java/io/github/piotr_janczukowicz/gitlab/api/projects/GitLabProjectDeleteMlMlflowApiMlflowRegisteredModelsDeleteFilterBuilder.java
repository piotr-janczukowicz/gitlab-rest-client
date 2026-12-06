package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilterBuilder {

    private String name;

    private GitLabProjectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilterBuilder() {}

    public static GitLabProjectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilterBuilder builder() {
        return new GitLabProjectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilterBuilder();
    }

    public static GitLabProjectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilterBuilder builder(final GitLabProjectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilter from) {
        return new GitLabProjectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilterBuilder()
                .name(from.name());
    }

    public GitLabProjectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilter build() {
        return new GitLabProjectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilter(name);
    }
}
