package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositoryFilesCreateResponseBuilder {

    private String filePath;
    private String branch;

    private GitLabProjectRepositoryFilesCreateResponseBuilder() {}

    public static GitLabProjectRepositoryFilesCreateResponseBuilder builder() {
        return new GitLabProjectRepositoryFilesCreateResponseBuilder();
    }

    public static GitLabProjectRepositoryFilesCreateResponseBuilder builder(final GitLabProjectRepositoryFilesCreateResponse from) {
        return new GitLabProjectRepositoryFilesCreateResponseBuilder()
                .filePath(from.filePath())
                .branch(from.branch());
    }

    public GitLabProjectRepositoryFilesCreateResponseBuilder filePath(final String filePath) {
        this.filePath = filePath;
        return this;
    }

    public GitLabProjectRepositoryFilesCreateResponseBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitLabProjectRepositoryFilesCreateResponse build() {
        return new GitLabProjectRepositoryFilesCreateResponse(filePath, branch);
    }
}
