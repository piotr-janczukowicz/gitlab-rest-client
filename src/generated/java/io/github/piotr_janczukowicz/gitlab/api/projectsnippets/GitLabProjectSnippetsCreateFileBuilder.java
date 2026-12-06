package io.github.piotr_janczukowicz.gitlab.api.projectsnippets;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSnippetsCreateFileBuilder {

    private String filePath;
    private String content;

    private GitLabProjectSnippetsCreateFileBuilder() {}

    public static GitLabProjectSnippetsCreateFileBuilder builder() {
        return new GitLabProjectSnippetsCreateFileBuilder();
    }

    public static GitLabProjectSnippetsCreateFileBuilder builder(final GitLabProjectSnippetsCreateFile from) {
        return new GitLabProjectSnippetsCreateFileBuilder()
                .filePath(from.filePath())
                .content(from.content());
    }

    public GitLabProjectSnippetsCreateFileBuilder filePath(final String filePath) {
        this.filePath = filePath;
        return this;
    }

    public GitLabProjectSnippetsCreateFileBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabProjectSnippetsCreateFile build() {
        return new GitLabProjectSnippetsCreateFile(filePath, content);
    }
}
