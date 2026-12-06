package io.github.piotr_janczukowicz.gitlab.api.projectrepositorystoragemoves;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositoryStorageMovesCreatePayloadBuilder {

    private String sourceStorageName;
    private String destinationStorageName;

    private GitLabProjectRepositoryStorageMovesCreatePayloadBuilder() {}

    public static GitLabProjectRepositoryStorageMovesCreatePayloadBuilder builder() {
        return new GitLabProjectRepositoryStorageMovesCreatePayloadBuilder();
    }

    public static GitLabProjectRepositoryStorageMovesCreatePayloadBuilder builder(final GitLabProjectRepositoryStorageMovesCreatePayload from) {
        return new GitLabProjectRepositoryStorageMovesCreatePayloadBuilder()
                .sourceStorageName(from.sourceStorageName())
                .destinationStorageName(from.destinationStorageName());
    }

    public GitLabProjectRepositoryStorageMovesCreatePayloadBuilder sourceStorageName(final String sourceStorageName) {
        this.sourceStorageName = sourceStorageName;
        return this;
    }

    public GitLabProjectRepositoryStorageMovesCreatePayloadBuilder destinationStorageName(final String destinationStorageName) {
        this.destinationStorageName = destinationStorageName;
        return this;
    }

    public GitLabProjectRepositoryStorageMovesCreatePayload build() {
        return new GitLabProjectRepositoryStorageMovesCreatePayload(sourceStorageName, destinationStorageName);
    }
}
