package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespaceBasicBuilder {

    private Long id;
    private String name;
    private String path;
    private String kind;
    private String fullPath;
    private Long parentId;
    private String avatarUrl;
    private String webUrl;

    private GitLabNamespaceBasicBuilder() {}

    public static GitLabNamespaceBasicBuilder builder() {
        return new GitLabNamespaceBasicBuilder();
    }

    public static GitLabNamespaceBasicBuilder builder(final GitLabNamespaceBasic from) {
        return new GitLabNamespaceBasicBuilder()
                .id(from.id())
                .name(from.name())
                .path(from.path())
                .kind(from.kind())
                .fullPath(from.fullPath())
                .parentId(from.parentId())
                .avatarUrl(from.avatarUrl())
                .webUrl(from.webUrl());
    }

    public GitLabNamespaceBasicBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabNamespaceBasicBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabNamespaceBasicBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabNamespaceBasicBuilder kind(final String kind) {
        this.kind = kind;
        return this;
    }

    public GitLabNamespaceBasicBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabNamespaceBasicBuilder parentId(final Long parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabNamespaceBasicBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabNamespaceBasicBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabNamespaceBasic build() {
        return new GitLabNamespaceBasic(id, name, path, kind, fullPath, parentId, avatarUrl, webUrl);
    }
}
