package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupRepositoryStorageMoveBuilder {

    private Long id;
    private Instant createdAt;
    private String state;
    private String sourceStorageName;
    private String destinationStorageName;
    private String errorMessage;
    private GitLabBasicGroupDetails group;

    private GitLabGroupRepositoryStorageMoveBuilder() {}

    public static GitLabGroupRepositoryStorageMoveBuilder builder() {
        return new GitLabGroupRepositoryStorageMoveBuilder();
    }

    public static GitLabGroupRepositoryStorageMoveBuilder builder(final GitLabGroupRepositoryStorageMove from) {
        return new GitLabGroupRepositoryStorageMoveBuilder()
                .id(from.id())
                .createdAt(from.createdAt())
                .state(from.state())
                .sourceStorageName(from.sourceStorageName())
                .destinationStorageName(from.destinationStorageName())
                .errorMessage(from.errorMessage())
                .group(from.group());
    }

    public GitLabGroupRepositoryStorageMoveBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabGroupRepositoryStorageMoveBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabGroupRepositoryStorageMoveBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabGroupRepositoryStorageMoveBuilder sourceStorageName(final String sourceStorageName) {
        this.sourceStorageName = sourceStorageName;
        return this;
    }

    public GitLabGroupRepositoryStorageMoveBuilder destinationStorageName(final String destinationStorageName) {
        this.destinationStorageName = destinationStorageName;
        return this;
    }

    public GitLabGroupRepositoryStorageMoveBuilder errorMessage(final String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }

    public GitLabGroupRepositoryStorageMoveBuilder group(final GitLabBasicGroupDetails group) {
        this.group = group;
        return this;
    }

    public GitLabGroupRepositoryStorageMove build() {
        return new GitLabGroupRepositoryStorageMove(id, createdAt, state, sourceStorageName, destinationStorageName, errorMessage, group);
    }
}
