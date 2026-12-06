package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositoryFilesDeleteFilterBuilder {

    private String branch;
    private String commitMessage;
    private String startBranch;
    private String authorEmail;
    private String authorName;
    private String lastCommitId;

    private GitLabProjectRepositoryFilesDeleteFilterBuilder() {}

    public static GitLabProjectRepositoryFilesDeleteFilterBuilder builder() {
        return new GitLabProjectRepositoryFilesDeleteFilterBuilder();
    }

    public static GitLabProjectRepositoryFilesDeleteFilterBuilder builder(final GitLabProjectRepositoryFilesDeleteFilter from) {
        return new GitLabProjectRepositoryFilesDeleteFilterBuilder()
                .branch(from.branch())
                .commitMessage(from.commitMessage())
                .startBranch(from.startBranch())
                .authorEmail(from.authorEmail())
                .authorName(from.authorName())
                .lastCommitId(from.lastCommitId());
    }

    public GitLabProjectRepositoryFilesDeleteFilterBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitLabProjectRepositoryFilesDeleteFilterBuilder commitMessage(final String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }

    public GitLabProjectRepositoryFilesDeleteFilterBuilder startBranch(final String startBranch) {
        this.startBranch = startBranch;
        return this;
    }

    public GitLabProjectRepositoryFilesDeleteFilterBuilder authorEmail(final String authorEmail) {
        this.authorEmail = authorEmail;
        return this;
    }

    public GitLabProjectRepositoryFilesDeleteFilterBuilder authorName(final String authorName) {
        this.authorName = authorName;
        return this;
    }

    public GitLabProjectRepositoryFilesDeleteFilterBuilder lastCommitId(final String lastCommitId) {
        this.lastCommitId = lastCommitId;
        return this;
    }

    public GitLabProjectRepositoryFilesDeleteFilter build() {
        return new GitLabProjectRepositoryFilesDeleteFilter(branch, commitMessage, startBranch, authorEmail, authorName, lastCommitId);
    }
}
