package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectRepositoryStorageBuilder {

    private String diskPath;
    private Long projectId;
    private String repositoryStorage;
    private Instant createdAt;

    private GitLabProjectRepositoryStorageBuilder() {}

    public static GitLabProjectRepositoryStorageBuilder builder() {
        return new GitLabProjectRepositoryStorageBuilder();
    }

    public static GitLabProjectRepositoryStorageBuilder builder(final GitLabProjectRepositoryStorage from) {
        return new GitLabProjectRepositoryStorageBuilder()
                .diskPath(from.diskPath())
                .projectId(from.projectId())
                .repositoryStorage(from.repositoryStorage())
                .createdAt(from.createdAt());
    }

    public GitLabProjectRepositoryStorageBuilder diskPath(final String diskPath) {
        this.diskPath = diskPath;
        return this;
    }

    public GitLabProjectRepositoryStorageBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabProjectRepositoryStorageBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabProjectRepositoryStorageBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectRepositoryStorage build() {
        return new GitLabProjectRepositoryStorage(diskPath, projectId, repositoryStorage, createdAt);
    }
}
