package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositoryFilesUpdateResponseBuilder {

    private String filePath;
    private String branch;

    private GitLabProjectRepositoryFilesUpdateResponseBuilder() {}

    public static GitLabProjectRepositoryFilesUpdateResponseBuilder builder() {
        return new GitLabProjectRepositoryFilesUpdateResponseBuilder();
    }

    public static GitLabProjectRepositoryFilesUpdateResponseBuilder builder(final GitLabProjectRepositoryFilesUpdateResponse from) {
        return new GitLabProjectRepositoryFilesUpdateResponseBuilder()
                .filePath(from.filePath())
                .branch(from.branch());
    }

    public GitLabProjectRepositoryFilesUpdateResponseBuilder filePath(final String filePath) {
        this.filePath = filePath;
        return this;
    }

    public GitLabProjectRepositoryFilesUpdateResponseBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitLabProjectRepositoryFilesUpdateResponse build() {
        return new GitLabProjectRepositoryFilesUpdateResponse(filePath, branch);
    }
}
