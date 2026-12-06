package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabSnippetRepositoryStorageMoveBuilder {

    private Long id;
    private Instant createdAt;
    private String state;
    private String sourceStorageName;
    private String destinationStorageName;
    private String errorMessage;
    private GitLabBasicSnippet snippet;

    private GitLabSnippetRepositoryStorageMoveBuilder() {}

    public static GitLabSnippetRepositoryStorageMoveBuilder builder() {
        return new GitLabSnippetRepositoryStorageMoveBuilder();
    }

    public static GitLabSnippetRepositoryStorageMoveBuilder builder(final GitLabSnippetRepositoryStorageMove from) {
        return new GitLabSnippetRepositoryStorageMoveBuilder()
                .id(from.id())
                .createdAt(from.createdAt())
                .state(from.state())
                .sourceStorageName(from.sourceStorageName())
                .destinationStorageName(from.destinationStorageName())
                .errorMessage(from.errorMessage())
                .snippet(from.snippet());
    }

    public GitLabSnippetRepositoryStorageMoveBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabSnippetRepositoryStorageMoveBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabSnippetRepositoryStorageMoveBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabSnippetRepositoryStorageMoveBuilder sourceStorageName(final String sourceStorageName) {
        this.sourceStorageName = sourceStorageName;
        return this;
    }

    public GitLabSnippetRepositoryStorageMoveBuilder destinationStorageName(final String destinationStorageName) {
        this.destinationStorageName = destinationStorageName;
        return this;
    }

    public GitLabSnippetRepositoryStorageMoveBuilder errorMessage(final String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }

    public GitLabSnippetRepositoryStorageMoveBuilder snippet(final GitLabBasicSnippet snippet) {
        this.snippet = snippet;
        return this;
    }

    public GitLabSnippetRepositoryStorageMove build() {
        return new GitLabSnippetRepositoryStorageMove(id, createdAt, state, sourceStorageName, destinationStorageName, errorMessage, snippet);
    }
}
