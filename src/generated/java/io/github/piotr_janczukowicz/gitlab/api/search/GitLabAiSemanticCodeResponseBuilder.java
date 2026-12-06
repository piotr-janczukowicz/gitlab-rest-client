package io.github.piotr_janczukowicz.gitlab.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiSemanticCodeResponseBuilder {

    private String confidence;
    private List<GitLabAiSemanticCodeGroupedResult> results;

    private GitLabAiSemanticCodeResponseBuilder() {}

    public static GitLabAiSemanticCodeResponseBuilder builder() {
        return new GitLabAiSemanticCodeResponseBuilder();
    }

    public static GitLabAiSemanticCodeResponseBuilder builder(final GitLabAiSemanticCodeResponse from) {
        return new GitLabAiSemanticCodeResponseBuilder()
                .confidence(from.confidence())
                .results(from.results());
    }

    public GitLabAiSemanticCodeResponseBuilder confidence(final String confidence) {
        this.confidence = confidence;
        return this;
    }

    public GitLabAiSemanticCodeResponseBuilder results(final List<GitLabAiSemanticCodeGroupedResult> results) {
        this.results = results;
        return this;
    }

    public GitLabAiSemanticCodeResponse build() {
        return new GitLabAiSemanticCodeResponse(confidence, results);
    }
}
