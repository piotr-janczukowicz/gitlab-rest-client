package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder {

    private String name;
    private String version;

    private GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder() {}

    public static GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder builder() {
        return new GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder();
    }

    public static GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder builder(final GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilter from) {
        return new GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder()
                .name(from.name())
                .version(from.version());
    }

    public GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilter build() {
        return new GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilter(name, version);
    }
}
