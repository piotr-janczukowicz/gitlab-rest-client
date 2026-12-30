package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder {

    private long id;
    private String name;
    private String fullPath;

    private GitLabGroupUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder() {}

    public static GitLabGroupUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder builder() {
        return new GitLabGroupUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder();
    }

    public static GitLabGroupUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder builder(final GitLabGroupUpdateDuoNamespaceAccessRuleThroughNamespace from) {
        return new GitLabGroupUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder()
                .id(from.id())
                .name(from.name())
                .fullPath(from.fullPath());
    }

    public GitLabGroupUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitLabGroupUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabGroupUpdateDuoNamespaceAccessRuleThroughNamespace build() {
        return new GitLabGroupUpdateDuoNamespaceAccessRuleThroughNamespace(id, name, fullPath);
    }
}
