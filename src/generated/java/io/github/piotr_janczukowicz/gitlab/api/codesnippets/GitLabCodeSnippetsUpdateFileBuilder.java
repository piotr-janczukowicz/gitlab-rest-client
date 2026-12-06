package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCodeSnippetsUpdateFileBuilder {

    private GitLabCodeSnippetsUpdateFileAction action;
    private String content;
    private String filePath;
    private String previousPath;

    private GitLabCodeSnippetsUpdateFileBuilder() {}

    public static GitLabCodeSnippetsUpdateFileBuilder builder() {
        return new GitLabCodeSnippetsUpdateFileBuilder();
    }

    public static GitLabCodeSnippetsUpdateFileBuilder builder(final GitLabCodeSnippetsUpdateFile from) {
        return new GitLabCodeSnippetsUpdateFileBuilder()
                .action(from.action())
                .content(from.content())
                .filePath(from.filePath())
                .previousPath(from.previousPath());
    }

    public GitLabCodeSnippetsUpdateFileBuilder action(final GitLabCodeSnippetsUpdateFileAction action) {
        this.action = action;
        return this;
    }

    public GitLabCodeSnippetsUpdateFileBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabCodeSnippetsUpdateFileBuilder filePath(final String filePath) {
        this.filePath = filePath;
        return this;
    }

    public GitLabCodeSnippetsUpdateFileBuilder previousPath(final String previousPath) {
        this.previousPath = previousPath;
        return this;
    }

    public GitLabCodeSnippetsUpdateFile build() {
        return new GitLabCodeSnippetsUpdateFile(action, content, filePath, previousPath);
    }
}
