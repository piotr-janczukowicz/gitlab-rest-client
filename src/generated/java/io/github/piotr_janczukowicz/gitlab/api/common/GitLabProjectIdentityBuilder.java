package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectIdentityBuilder {

    private Long id;
    private String description;
    private String name;
    private String nameWithNamespace;
    private String path;
    private String pathWithNamespace;
    private Instant createdAt;

    private GitLabProjectIdentityBuilder() {}

    public static GitLabProjectIdentityBuilder builder() {
        return new GitLabProjectIdentityBuilder();
    }

    public static GitLabProjectIdentityBuilder builder(final GitLabProjectIdentity from) {
        return new GitLabProjectIdentityBuilder()
                .id(from.id())
                .description(from.description())
                .name(from.name())
                .nameWithNamespace(from.nameWithNamespace())
                .path(from.path())
                .pathWithNamespace(from.pathWithNamespace())
                .createdAt(from.createdAt());
    }

    public GitLabProjectIdentityBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectIdentityBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectIdentityBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectIdentityBuilder nameWithNamespace(final String nameWithNamespace) {
        this.nameWithNamespace = nameWithNamespace;
        return this;
    }

    public GitLabProjectIdentityBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabProjectIdentityBuilder pathWithNamespace(final String pathWithNamespace) {
        this.pathWithNamespace = pathWithNamespace;
        return this;
    }

    public GitLabProjectIdentityBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectIdentity build() {
        return new GitLabProjectIdentity(id, description, name, nameWithNamespace, path, pathWithNamespace, createdAt);
    }
}
