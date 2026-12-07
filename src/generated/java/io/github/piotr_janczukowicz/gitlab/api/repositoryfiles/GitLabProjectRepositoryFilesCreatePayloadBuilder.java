package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositoryFilesCreatePayloadBuilder {

    private String branch;
    private String commitMessage;
    private String content;
    private String authorEmail;
    private String authorName;
    private GitLabProjectRepositoryFilesCreateEncoding encoding;
    private Boolean executeFilemode;
    private String startBranch;

    private GitLabProjectRepositoryFilesCreatePayloadBuilder() {}

    public static GitLabProjectRepositoryFilesCreatePayloadBuilder builder() {
        return new GitLabProjectRepositoryFilesCreatePayloadBuilder();
    }

    public static GitLabProjectRepositoryFilesCreatePayloadBuilder builder(final GitLabProjectRepositoryFilesCreatePayload from) {
        return new GitLabProjectRepositoryFilesCreatePayloadBuilder()
                .branch(from.branch())
                .commitMessage(from.commitMessage())
                .content(from.content())
                .authorEmail(from.authorEmail())
                .authorName(from.authorName())
                .encoding(from.encoding())
                .executeFilemode(from.executeFilemode())
                .startBranch(from.startBranch());
    }

    public GitLabProjectRepositoryFilesCreatePayloadBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitLabProjectRepositoryFilesCreatePayloadBuilder commitMessage(final String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }

    public GitLabProjectRepositoryFilesCreatePayloadBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabProjectRepositoryFilesCreatePayloadBuilder authorEmail(final String authorEmail) {
        this.authorEmail = authorEmail;
        return this;
    }

    public GitLabProjectRepositoryFilesCreatePayloadBuilder authorName(final String authorName) {
        this.authorName = authorName;
        return this;
    }

    public GitLabProjectRepositoryFilesCreatePayloadBuilder encoding(final GitLabProjectRepositoryFilesCreateEncoding encoding) {
        this.encoding = encoding;
        return this;
    }

    public GitLabProjectRepositoryFilesCreatePayloadBuilder executeFilemode(final Boolean executeFilemode) {
        this.executeFilemode = executeFilemode;
        return this;
    }

    public GitLabProjectRepositoryFilesCreatePayloadBuilder startBranch(final String startBranch) {
        this.startBranch = startBranch;
        return this;
    }

    public GitLabProjectRepositoryFilesCreatePayload build() {
        return new GitLabProjectRepositoryFilesCreatePayload(branch, commitMessage, content, authorEmail, authorName, encoding, executeFilemode, startBranch);
    }
}
