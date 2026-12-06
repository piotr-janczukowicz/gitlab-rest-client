package io.github.piotr_janczukowicz.gitlab.api.gitlabduochatcompletions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoChatCompletionsCreateCurrentFileBuilder {

    private String fileName;
    private String contentAboveCursor;
    private String contentBelowCursor;
    private String selectedText;

    private GitLabDuoChatCompletionsCreateCurrentFileBuilder() {}

    public static GitLabDuoChatCompletionsCreateCurrentFileBuilder builder() {
        return new GitLabDuoChatCompletionsCreateCurrentFileBuilder();
    }

    public static GitLabDuoChatCompletionsCreateCurrentFileBuilder builder(final GitLabDuoChatCompletionsCreateCurrentFile from) {
        return new GitLabDuoChatCompletionsCreateCurrentFileBuilder()
                .fileName(from.fileName())
                .contentAboveCursor(from.contentAboveCursor())
                .contentBelowCursor(from.contentBelowCursor())
                .selectedText(from.selectedText());
    }

    public GitLabDuoChatCompletionsCreateCurrentFileBuilder fileName(final String fileName) {
        this.fileName = fileName;
        return this;
    }

    public GitLabDuoChatCompletionsCreateCurrentFileBuilder contentAboveCursor(final String contentAboveCursor) {
        this.contentAboveCursor = contentAboveCursor;
        return this;
    }

    public GitLabDuoChatCompletionsCreateCurrentFileBuilder contentBelowCursor(final String contentBelowCursor) {
        this.contentBelowCursor = contentBelowCursor;
        return this;
    }

    public GitLabDuoChatCompletionsCreateCurrentFileBuilder selectedText(final String selectedText) {
        this.selectedText = selectedText;
        return this;
    }

    public GitLabDuoChatCompletionsCreateCurrentFile build() {
        return new GitLabDuoChatCompletionsCreateCurrentFile(fileName, contentAboveCursor, contentBelowCursor, selectedText);
    }
}
