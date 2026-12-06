package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCreateRepositoryStorageMovePayloadBuilder {

    private String destinationStorageName;

    private GitLabProjectCreateRepositoryStorageMovePayloadBuilder() {}

    public static GitLabProjectCreateRepositoryStorageMovePayloadBuilder builder() {
        return new GitLabProjectCreateRepositoryStorageMovePayloadBuilder();
    }

    public static GitLabProjectCreateRepositoryStorageMovePayloadBuilder builder(final GitLabProjectCreateRepositoryStorageMovePayload from) {
        return new GitLabProjectCreateRepositoryStorageMovePayloadBuilder()
                .destinationStorageName(from.destinationStorageName());
    }

    public GitLabProjectCreateRepositoryStorageMovePayloadBuilder destinationStorageName(final String destinationStorageName) {
        this.destinationStorageName = destinationStorageName;
        return this;
    }

    public GitLabProjectCreateRepositoryStorageMovePayload build() {
        return new GitLabProjectCreateRepositoryStorageMovePayload(destinationStorageName);
    }
}
