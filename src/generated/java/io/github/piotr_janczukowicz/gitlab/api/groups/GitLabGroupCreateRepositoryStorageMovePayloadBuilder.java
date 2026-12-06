package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupCreateRepositoryStorageMovePayloadBuilder {

    private String destinationStorageName;

    private GitLabGroupCreateRepositoryStorageMovePayloadBuilder() {}

    public static GitLabGroupCreateRepositoryStorageMovePayloadBuilder builder() {
        return new GitLabGroupCreateRepositoryStorageMovePayloadBuilder();
    }

    public static GitLabGroupCreateRepositoryStorageMovePayloadBuilder builder(final GitLabGroupCreateRepositoryStorageMovePayload from) {
        return new GitLabGroupCreateRepositoryStorageMovePayloadBuilder()
                .destinationStorageName(from.destinationStorageName());
    }

    public GitLabGroupCreateRepositoryStorageMovePayloadBuilder destinationStorageName(final String destinationStorageName) {
        this.destinationStorageName = destinationStorageName;
        return this;
    }

    public GitLabGroupCreateRepositoryStorageMovePayload build() {
        return new GitLabGroupCreateRepositoryStorageMovePayload(destinationStorageName);
    }
}
