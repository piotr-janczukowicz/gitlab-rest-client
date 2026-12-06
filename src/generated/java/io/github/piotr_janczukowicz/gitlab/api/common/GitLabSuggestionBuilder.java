package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSuggestionBuilder {

    private Long id;
    private Integer fromLine;
    private Integer toLine;
    private Boolean appliable;
    private Boolean applied;
    private String fromContent;
    private String toContent;

    private GitLabSuggestionBuilder() {}

    public static GitLabSuggestionBuilder builder() {
        return new GitLabSuggestionBuilder();
    }

    public static GitLabSuggestionBuilder builder(final GitLabSuggestion from) {
        return new GitLabSuggestionBuilder()
                .id(from.id())
                .fromLine(from.fromLine())
                .toLine(from.toLine())
                .appliable(from.appliable())
                .applied(from.applied())
                .fromContent(from.fromContent())
                .toContent(from.toContent());
    }

    public GitLabSuggestionBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabSuggestionBuilder fromLine(final Integer fromLine) {
        this.fromLine = fromLine;
        return this;
    }

    public GitLabSuggestionBuilder toLine(final Integer toLine) {
        this.toLine = toLine;
        return this;
    }

    public GitLabSuggestionBuilder appliable(final Boolean appliable) {
        this.appliable = appliable;
        return this;
    }

    public GitLabSuggestionBuilder applied(final Boolean applied) {
        this.applied = applied;
        return this;
    }

    public GitLabSuggestionBuilder fromContent(final String fromContent) {
        this.fromContent = fromContent;
        return this;
    }

    public GitLabSuggestionBuilder toContent(final String toContent) {
        this.toContent = toContent;
        return this;
    }

    public GitLabSuggestion build() {
        return new GitLabSuggestion(id, fromLine, toLine, appliable, applied, fromContent, toContent);
    }
}
