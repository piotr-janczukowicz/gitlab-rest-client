package io.github.piotr_janczukowicz.gitlab.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiSemanticCodeSnippetRangeBuilder {

    private Integer startLine;
    private Integer endLine;
    private String content;
    private Double score;

    private GitLabAiSemanticCodeSnippetRangeBuilder() {}

    public static GitLabAiSemanticCodeSnippetRangeBuilder builder() {
        return new GitLabAiSemanticCodeSnippetRangeBuilder();
    }

    public static GitLabAiSemanticCodeSnippetRangeBuilder builder(final GitLabAiSemanticCodeSnippetRange from) {
        return new GitLabAiSemanticCodeSnippetRangeBuilder()
                .startLine(from.startLine())
                .endLine(from.endLine())
                .content(from.content())
                .score(from.score());
    }

    public GitLabAiSemanticCodeSnippetRangeBuilder startLine(final Integer startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitLabAiSemanticCodeSnippetRangeBuilder endLine(final Integer endLine) {
        this.endLine = endLine;
        return this;
    }

    public GitLabAiSemanticCodeSnippetRangeBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabAiSemanticCodeSnippetRangeBuilder score(final Double score) {
        this.score = score;
        return this;
    }

    public GitLabAiSemanticCodeSnippetRange build() {
        return new GitLabAiSemanticCodeSnippetRange(startLine, endLine, content, score);
    }
}
