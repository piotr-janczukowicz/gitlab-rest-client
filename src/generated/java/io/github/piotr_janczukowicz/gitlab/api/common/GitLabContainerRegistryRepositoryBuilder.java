package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabContainerRegistryRepositoryBuilder {

    private Long id;
    private String name;
    private String path;
    private Long projectId;
    private String location;
    private Instant createdAt;
    private Instant cleanupPolicyStartedAt;
    private Integer tagsCount;
    private List<GitLabContainerRegistryTag> tags;
    private String deleteApiPath;
    private Long size;
    private String status;

    private GitLabContainerRegistryRepositoryBuilder() {}

    public static GitLabContainerRegistryRepositoryBuilder builder() {
        return new GitLabContainerRegistryRepositoryBuilder();
    }

    public static GitLabContainerRegistryRepositoryBuilder builder(final GitLabContainerRegistryRepository from) {
        return new GitLabContainerRegistryRepositoryBuilder()
                .id(from.id())
                .name(from.name())
                .path(from.path())
                .projectId(from.projectId())
                .location(from.location())
                .createdAt(from.createdAt())
                .cleanupPolicyStartedAt(from.cleanupPolicyStartedAt())
                .tagsCount(from.tagsCount())
                .tags(from.tags())
                .deleteApiPath(from.deleteApiPath())
                .size(from.size())
                .status(from.status());
    }

    public GitLabContainerRegistryRepositoryBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabContainerRegistryRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabContainerRegistryRepositoryBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabContainerRegistryRepositoryBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabContainerRegistryRepositoryBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitLabContainerRegistryRepositoryBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabContainerRegistryRepositoryBuilder cleanupPolicyStartedAt(final Instant cleanupPolicyStartedAt) {
        this.cleanupPolicyStartedAt = cleanupPolicyStartedAt;
        return this;
    }

    public GitLabContainerRegistryRepositoryBuilder tagsCount(final Integer tagsCount) {
        this.tagsCount = tagsCount;
        return this;
    }

    public GitLabContainerRegistryRepositoryBuilder tags(final List<GitLabContainerRegistryTag> tags) {
        this.tags = tags;
        return this;
    }

    public GitLabContainerRegistryRepositoryBuilder deleteApiPath(final String deleteApiPath) {
        this.deleteApiPath = deleteApiPath;
        return this;
    }

    public GitLabContainerRegistryRepositoryBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitLabContainerRegistryRepositoryBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabContainerRegistryRepository build() {
        return new GitLabContainerRegistryRepository(id, name, path, projectId, location, createdAt, cleanupPolicyStartedAt, tagsCount, tags, deleteApiPath, size, status);
    }
}
