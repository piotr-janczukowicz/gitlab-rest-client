package io.github.piotr_janczukowicz.gitlab.api.codesuggestions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder {

    private String fileName;
    private String contentAboveCursor;
    private String contentBelowCursor;

    private GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder() {}

    public static GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder builder() {
        return new GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder();
    }

    public static GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder builder(final GitLabCodeSuggestionsCreateCompletionCurrentFile from) {
        return new GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder()
                .fileName(from.fileName())
                .contentAboveCursor(from.contentAboveCursor())
                .contentBelowCursor(from.contentBelowCursor());
    }

    public GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder fileName(final String fileName) {
        this.fileName = fileName;
        return this;
    }

    public GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder contentAboveCursor(final String contentAboveCursor) {
        this.contentAboveCursor = contentAboveCursor;
        return this;
    }

    public GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder contentBelowCursor(final String contentBelowCursor) {
        this.contentBelowCursor = contentBelowCursor;
        return this;
    }

    public GitLabCodeSuggestionsCreateCompletionCurrentFile build() {
        return new GitLabCodeSuggestionsCreateCompletionCurrentFile(fileName, contentAboveCursor, contentBelowCursor);
    }
}
