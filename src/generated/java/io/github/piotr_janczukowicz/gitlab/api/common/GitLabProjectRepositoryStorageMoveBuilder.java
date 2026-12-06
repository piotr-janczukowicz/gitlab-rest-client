package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectRepositoryStorageMoveBuilder {

    private Long id;
    private Instant createdAt;
    private String state;
    private String sourceStorageName;
    private String destinationStorageName;
    private String errorMessage;
    private GitLabProjectIdentity project;

    private GitLabProjectRepositoryStorageMoveBuilder() {}

    public static GitLabProjectRepositoryStorageMoveBuilder builder() {
        return new GitLabProjectRepositoryStorageMoveBuilder();
    }

    public static GitLabProjectRepositoryStorageMoveBuilder builder(final GitLabProjectRepositoryStorageMove from) {
        return new GitLabProjectRepositoryStorageMoveBuilder()
                .id(from.id())
                .createdAt(from.createdAt())
                .state(from.state())
                .sourceStorageName(from.sourceStorageName())
                .destinationStorageName(from.destinationStorageName())
                .errorMessage(from.errorMessage())
                .project(from.project());
    }

    public GitLabProjectRepositoryStorageMoveBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectRepositoryStorageMoveBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectRepositoryStorageMoveBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabProjectRepositoryStorageMoveBuilder sourceStorageName(final String sourceStorageName) {
        this.sourceStorageName = sourceStorageName;
        return this;
    }

    public GitLabProjectRepositoryStorageMoveBuilder destinationStorageName(final String destinationStorageName) {
        this.destinationStorageName = destinationStorageName;
        return this;
    }

    public GitLabProjectRepositoryStorageMoveBuilder errorMessage(final String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }

    public GitLabProjectRepositoryStorageMoveBuilder project(final GitLabProjectIdentity project) {
        this.project = project;
        return this;
    }

    public GitLabProjectRepositoryStorageMove build() {
        return new GitLabProjectRepositoryStorageMove(id, createdAt, state, sourceStorageName, destinationStorageName, errorMessage, project);
    }
}
