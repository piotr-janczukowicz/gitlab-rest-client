package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCodeSnippetsCreateRepositoryStorageMovePayloadBuilder {

    private String destinationStorageName;

    private GitLabCodeSnippetsCreateRepositoryStorageMovePayloadBuilder() {}

    public static GitLabCodeSnippetsCreateRepositoryStorageMovePayloadBuilder builder() {
        return new GitLabCodeSnippetsCreateRepositoryStorageMovePayloadBuilder();
    }

    public static GitLabCodeSnippetsCreateRepositoryStorageMovePayloadBuilder builder(final GitLabCodeSnippetsCreateRepositoryStorageMovePayload from) {
        return new GitLabCodeSnippetsCreateRepositoryStorageMovePayloadBuilder()
                .destinationStorageName(from.destinationStorageName());
    }

    public GitLabCodeSnippetsCreateRepositoryStorageMovePayloadBuilder destinationStorageName(final String destinationStorageName) {
        this.destinationStorageName = destinationStorageName;
        return this;
    }

    public GitLabCodeSnippetsCreateRepositoryStorageMovePayload build() {
        return new GitLabCodeSnippetsCreateRepositoryStorageMovePayload(destinationStorageName);
    }
}
