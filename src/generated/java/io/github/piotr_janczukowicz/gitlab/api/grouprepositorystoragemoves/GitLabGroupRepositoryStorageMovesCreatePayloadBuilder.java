package io.github.piotr_janczukowicz.gitlab.api.grouprepositorystoragemoves;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupRepositoryStorageMovesCreatePayloadBuilder {

    private String sourceStorageName;
    private String destinationStorageName;

    private GitLabGroupRepositoryStorageMovesCreatePayloadBuilder() {}

    public static GitLabGroupRepositoryStorageMovesCreatePayloadBuilder builder() {
        return new GitLabGroupRepositoryStorageMovesCreatePayloadBuilder();
    }

    public static GitLabGroupRepositoryStorageMovesCreatePayloadBuilder builder(final GitLabGroupRepositoryStorageMovesCreatePayload from) {
        return new GitLabGroupRepositoryStorageMovesCreatePayloadBuilder()
                .sourceStorageName(from.sourceStorageName())
                .destinationStorageName(from.destinationStorageName());
    }

    public GitLabGroupRepositoryStorageMovesCreatePayloadBuilder sourceStorageName(final String sourceStorageName) {
        this.sourceStorageName = sourceStorageName;
        return this;
    }

    public GitLabGroupRepositoryStorageMovesCreatePayloadBuilder destinationStorageName(final String destinationStorageName) {
        this.destinationStorageName = destinationStorageName;
        return this;
    }

    public GitLabGroupRepositoryStorageMovesCreatePayload build() {
        return new GitLabGroupRepositoryStorageMovesCreatePayload(sourceStorageName, destinationStorageName);
    }
}
