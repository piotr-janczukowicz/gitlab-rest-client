package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCodeSnippetsCreateFileBuilder {

    private String filePath;
    private String content;

    private GitLabCodeSnippetsCreateFileBuilder() {}

    public static GitLabCodeSnippetsCreateFileBuilder builder() {
        return new GitLabCodeSnippetsCreateFileBuilder();
    }

    public static GitLabCodeSnippetsCreateFileBuilder builder(final GitLabCodeSnippetsCreateFile from) {
        return new GitLabCodeSnippetsCreateFileBuilder()
                .filePath(from.filePath())
                .content(from.content());
    }

    public GitLabCodeSnippetsCreateFileBuilder filePath(final String filePath) {
        this.filePath = filePath;
        return this;
    }

    public GitLabCodeSnippetsCreateFileBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabCodeSnippetsCreateFile build() {
        return new GitLabCodeSnippetsCreateFile(filePath, content);
    }
}
