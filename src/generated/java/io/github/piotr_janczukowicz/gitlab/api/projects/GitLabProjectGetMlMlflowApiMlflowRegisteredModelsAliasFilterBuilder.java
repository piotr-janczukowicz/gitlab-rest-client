package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilterBuilder {

    private String name;
    private String alias;

    private GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilterBuilder() {}

    public static GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilterBuilder builder() {
        return new GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilterBuilder();
    }

    public static GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilterBuilder builder(final GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilter from) {
        return new GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilterBuilder()
                .name(from.name())
                .alias(from.alias());
    }

    public GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilterBuilder alias(final String alias) {
        this.alias = alias;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilter build() {
        return new GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilter(name, alias);
    }
}
