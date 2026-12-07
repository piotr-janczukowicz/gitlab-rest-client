package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCommitsCreateCommitsActionBuilder {

    private GitLabProjectCommitsCreateCommitsActionAction action;
    private String filePath;
    private String content;
    private GitLabProjectCommitsCreateCommitsActionEncoding encoding;
    private Boolean executeFilemode;
    private String lastCommitId;
    private String previousPath;

    private GitLabProjectCommitsCreateCommitsActionBuilder() {}

    public static GitLabProjectCommitsCreateCommitsActionBuilder builder() {
        return new GitLabProjectCommitsCreateCommitsActionBuilder();
    }

    public static GitLabProjectCommitsCreateCommitsActionBuilder builder(final GitLabProjectCommitsCreateCommitsAction from) {
        return new GitLabProjectCommitsCreateCommitsActionBuilder()
                .action(from.action())
                .filePath(from.filePath())
                .content(from.content())
                .encoding(from.encoding())
                .executeFilemode(from.executeFilemode())
                .lastCommitId(from.lastCommitId())
                .previousPath(from.previousPath());
    }

    public GitLabProjectCommitsCreateCommitsActionBuilder action(final GitLabProjectCommitsCreateCommitsActionAction action) {
        this.action = action;
        return this;
    }

    public GitLabProjectCommitsCreateCommitsActionBuilder filePath(final String filePath) {
        this.filePath = filePath;
        return this;
    }

    public GitLabProjectCommitsCreateCommitsActionBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabProjectCommitsCreateCommitsActionBuilder encoding(final GitLabProjectCommitsCreateCommitsActionEncoding encoding) {
        this.encoding = encoding;
        return this;
    }

    public GitLabProjectCommitsCreateCommitsActionBuilder executeFilemode(final Boolean executeFilemode) {
        this.executeFilemode = executeFilemode;
        return this;
    }

    public GitLabProjectCommitsCreateCommitsActionBuilder lastCommitId(final String lastCommitId) {
        this.lastCommitId = lastCommitId;
        return this;
    }

    public GitLabProjectCommitsCreateCommitsActionBuilder previousPath(final String previousPath) {
        this.previousPath = previousPath;
        return this;
    }

    public GitLabProjectCommitsCreateCommitsAction build() {
        return new GitLabProjectCommitsCreateCommitsAction(action, filePath, content, encoding, executeFilemode, lastCommitId, previousPath);
    }
}
