package io.github.piotr_janczukowicz.gitlab.api.snippetrepositorystoragemoves;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSnippetRepositoryStorageMovesCreatePayloadBuilder {

    private String sourceStorageName;
    private String destinationStorageName;

    private GitLabSnippetRepositoryStorageMovesCreatePayloadBuilder() {}

    public static GitLabSnippetRepositoryStorageMovesCreatePayloadBuilder builder() {
        return new GitLabSnippetRepositoryStorageMovesCreatePayloadBuilder();
    }

    public static GitLabSnippetRepositoryStorageMovesCreatePayloadBuilder builder(final GitLabSnippetRepositoryStorageMovesCreatePayload from) {
        return new GitLabSnippetRepositoryStorageMovesCreatePayloadBuilder()
                .sourceStorageName(from.sourceStorageName())
                .destinationStorageName(from.destinationStorageName());
    }

    public GitLabSnippetRepositoryStorageMovesCreatePayloadBuilder sourceStorageName(final String sourceStorageName) {
        this.sourceStorageName = sourceStorageName;
        return this;
    }

    public GitLabSnippetRepositoryStorageMovesCreatePayloadBuilder destinationStorageName(final String destinationStorageName) {
        this.destinationStorageName = destinationStorageName;
        return this;
    }

    public GitLabSnippetRepositoryStorageMovesCreatePayload build() {
        return new GitLabSnippetRepositoryStorageMovesCreatePayload(sourceStorageName, destinationStorageName);
    }
}
