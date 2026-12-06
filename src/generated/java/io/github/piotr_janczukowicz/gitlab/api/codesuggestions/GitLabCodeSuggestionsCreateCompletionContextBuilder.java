package io.github.piotr_janczukowicz.gitlab.api.codesuggestions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCodeSuggestionsCreateCompletionContextBuilder {

    private GitLabCodeSuggestionsCreateCompletionContextType type;
    private String name;
    private String content;

    private GitLabCodeSuggestionsCreateCompletionContextBuilder() {}

    public static GitLabCodeSuggestionsCreateCompletionContextBuilder builder() {
        return new GitLabCodeSuggestionsCreateCompletionContextBuilder();
    }

    public static GitLabCodeSuggestionsCreateCompletionContextBuilder builder(final GitLabCodeSuggestionsCreateCompletionContext from) {
        return new GitLabCodeSuggestionsCreateCompletionContextBuilder()
                .type(from.type())
                .name(from.name())
                .content(from.content());
    }

    public GitLabCodeSuggestionsCreateCompletionContextBuilder type(final GitLabCodeSuggestionsCreateCompletionContextType type) {
        this.type = type;
        return this;
    }

    public GitLabCodeSuggestionsCreateCompletionContextBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCodeSuggestionsCreateCompletionContextBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabCodeSuggestionsCreateCompletionContext build() {
        return new GitLabCodeSuggestionsCreateCompletionContext(type, name, content);
    }
}
