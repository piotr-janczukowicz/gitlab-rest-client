package io.github.piotr_janczukowicz.gitlab.api.importrepositoryfromgithub;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabImportRepositoryFromGitHubCancelPayloadBuilder {

    private long projectId;

    private GitLabImportRepositoryFromGitHubCancelPayloadBuilder() {}

    public static GitLabImportRepositoryFromGitHubCancelPayloadBuilder builder() {
        return new GitLabImportRepositoryFromGitHubCancelPayloadBuilder();
    }

    public static GitLabImportRepositoryFromGitHubCancelPayloadBuilder builder(final GitLabImportRepositoryFromGitHubCancelPayload from) {
        return new GitLabImportRepositoryFromGitHubCancelPayloadBuilder()
                .projectId(from.projectId());
    }

    public GitLabImportRepositoryFromGitHubCancelPayloadBuilder projectId(final long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabImportRepositoryFromGitHubCancelPayload build() {
        return new GitLabImportRepositoryFromGitHubCancelPayload(projectId);
    }
}
