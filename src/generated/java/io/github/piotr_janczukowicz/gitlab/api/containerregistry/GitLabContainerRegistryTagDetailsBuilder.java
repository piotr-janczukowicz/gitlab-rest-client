package io.github.piotr_janczukowicz.gitlab.api.containerregistry;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabContainerRegistryTagDetailsBuilder {

    private String name;
    private String path;
    private String location;
    private String revision;
    private String shortRevision;
    private String digest;
    private Instant createdAt;
    private Long totalSize;

    private GitLabContainerRegistryTagDetailsBuilder() {}

    public static GitLabContainerRegistryTagDetailsBuilder builder() {
        return new GitLabContainerRegistryTagDetailsBuilder();
    }

    public static GitLabContainerRegistryTagDetailsBuilder builder(final GitLabContainerRegistryTagDetails from) {
        return new GitLabContainerRegistryTagDetailsBuilder()
                .name(from.name())
                .path(from.path())
                .location(from.location())
                .revision(from.revision())
                .shortRevision(from.shortRevision())
                .digest(from.digest())
                .createdAt(from.createdAt())
                .totalSize(from.totalSize());
    }

    public GitLabContainerRegistryTagDetailsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabContainerRegistryTagDetailsBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabContainerRegistryTagDetailsBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitLabContainerRegistryTagDetailsBuilder revision(final String revision) {
        this.revision = revision;
        return this;
    }

    public GitLabContainerRegistryTagDetailsBuilder shortRevision(final String shortRevision) {
        this.shortRevision = shortRevision;
        return this;
    }

    public GitLabContainerRegistryTagDetailsBuilder digest(final String digest) {
        this.digest = digest;
        return this;
    }

    public GitLabContainerRegistryTagDetailsBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabContainerRegistryTagDetailsBuilder totalSize(final Long totalSize) {
        this.totalSize = totalSize;
        return this;
    }

    public GitLabContainerRegistryTagDetails build() {
        return new GitLabContainerRegistryTagDetails(name, path, location, revision, shortRevision, digest, createdAt, totalSize);
    }
}
