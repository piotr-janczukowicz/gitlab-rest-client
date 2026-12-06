package io.github.piotr_janczukowicz.gitlab.api.projectsnippets;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSnippetsUpdateFileBuilder {

    private GitLabProjectSnippetsUpdateFileAction action;
    private String content;
    private String filePath;
    private String previousPath;

    private GitLabProjectSnippetsUpdateFileBuilder() {}

    public static GitLabProjectSnippetsUpdateFileBuilder builder() {
        return new GitLabProjectSnippetsUpdateFileBuilder();
    }

    public static GitLabProjectSnippetsUpdateFileBuilder builder(final GitLabProjectSnippetsUpdateFile from) {
        return new GitLabProjectSnippetsUpdateFileBuilder()
                .action(from.action())
                .content(from.content())
                .filePath(from.filePath())
                .previousPath(from.previousPath());
    }

    public GitLabProjectSnippetsUpdateFileBuilder action(final GitLabProjectSnippetsUpdateFileAction action) {
        this.action = action;
        return this;
    }

    public GitLabProjectSnippetsUpdateFileBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabProjectSnippetsUpdateFileBuilder filePath(final String filePath) {
        this.filePath = filePath;
        return this;
    }

    public GitLabProjectSnippetsUpdateFileBuilder previousPath(final String previousPath) {
        this.previousPath = previousPath;
        return this;
    }

    public GitLabProjectSnippetsUpdateFile build() {
        return new GitLabProjectSnippetsUpdateFile(action, content, filePath, previousPath);
    }
}
