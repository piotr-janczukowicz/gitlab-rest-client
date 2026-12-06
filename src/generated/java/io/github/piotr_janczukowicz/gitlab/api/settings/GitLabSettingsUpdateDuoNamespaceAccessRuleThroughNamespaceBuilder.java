package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder {

    private long id;
    private String name;
    private String fullPath;

    private GitLabSettingsUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder() {}

    public static GitLabSettingsUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder builder() {
        return new GitLabSettingsUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder();
    }

    public static GitLabSettingsUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder builder(final GitLabSettingsUpdateDuoNamespaceAccessRuleThroughNamespace from) {
        return new GitLabSettingsUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder()
                .id(from.id())
                .name(from.name())
                .fullPath(from.fullPath());
    }

    public GitLabSettingsUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitLabSettingsUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabSettingsUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabSettingsUpdateDuoNamespaceAccessRuleThroughNamespace build() {
        return new GitLabSettingsUpdateDuoNamespaceAccessRuleThroughNamespace(id, name, fullPath);
    }
}
