package io.github.piotr_janczukowicz.gitlab.api.projectaliases;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectAliasBuilder {

    private Long id;
    private Long projectId;
    private String name;

    private GitLabProjectAliasBuilder() {}

    public static GitLabProjectAliasBuilder builder() {
        return new GitLabProjectAliasBuilder();
    }

    public static GitLabProjectAliasBuilder builder(final GitLabProjectAlias from) {
        return new GitLabProjectAliasBuilder()
                .id(from.id())
                .projectId(from.projectId())
                .name(from.name());
    }

    public GitLabProjectAliasBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectAliasBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabProjectAliasBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectAlias build() {
        return new GitLabProjectAlias(id, projectId, name);
    }
}
