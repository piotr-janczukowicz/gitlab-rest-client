package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositoryFilesUpdatePayloadBuilder {

    private String branch;
    private String commitMessage;
    private String content;
    private String authorEmail;
    private String authorName;
    private GitLabProjectRepositoryFilesUpdateEncoding encoding;
    private Boolean executeFilemode;
    private String startBranch;
    private String lastCommitId;

    private GitLabProjectRepositoryFilesUpdatePayloadBuilder() {}

    public static GitLabProjectRepositoryFilesUpdatePayloadBuilder builder() {
        return new GitLabProjectRepositoryFilesUpdatePayloadBuilder();
    }

    public static GitLabProjectRepositoryFilesUpdatePayloadBuilder builder(final GitLabProjectRepositoryFilesUpdatePayload from) {
        return new GitLabProjectRepositoryFilesUpdatePayloadBuilder()
                .branch(from.branch())
                .commitMessage(from.commitMessage())
                .content(from.content())
                .authorEmail(from.authorEmail())
                .authorName(from.authorName())
                .encoding(from.encoding())
                .executeFilemode(from.executeFilemode())
                .startBranch(from.startBranch())
                .lastCommitId(from.lastCommitId());
    }

    public GitLabProjectRepositoryFilesUpdatePayloadBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitLabProjectRepositoryFilesUpdatePayloadBuilder commitMessage(final String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }

    public GitLabProjectRepositoryFilesUpdatePayloadBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabProjectRepositoryFilesUpdatePayloadBuilder authorEmail(final String authorEmail) {
        this.authorEmail = authorEmail;
        return this;
    }

    public GitLabProjectRepositoryFilesUpdatePayloadBuilder authorName(final String authorName) {
        this.authorName = authorName;
        return this;
    }

    public GitLabProjectRepositoryFilesUpdatePayloadBuilder encoding(final GitLabProjectRepositoryFilesUpdateEncoding encoding) {
        this.encoding = encoding;
        return this;
    }

    public GitLabProjectRepositoryFilesUpdatePayloadBuilder executeFilemode(final Boolean executeFilemode) {
        this.executeFilemode = executeFilemode;
        return this;
    }

    public GitLabProjectRepositoryFilesUpdatePayloadBuilder startBranch(final String startBranch) {
        this.startBranch = startBranch;
        return this;
    }

    public GitLabProjectRepositoryFilesUpdatePayloadBuilder lastCommitId(final String lastCommitId) {
        this.lastCommitId = lastCommitId;
        return this;
    }

    public GitLabProjectRepositoryFilesUpdatePayload build() {
        return new GitLabProjectRepositoryFilesUpdatePayload(branch, commitMessage, content, authorEmail, authorName, encoding, executeFilemode, startBranch, lastCommitId);
    }
}
