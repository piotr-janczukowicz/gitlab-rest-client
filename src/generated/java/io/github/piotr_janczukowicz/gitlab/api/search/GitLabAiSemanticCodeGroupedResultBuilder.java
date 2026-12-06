package io.github.piotr_janczukowicz.gitlab.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiSemanticCodeGroupedResultBuilder {

    private String path;
    private String blobId;
    private String fileUrl;
    private Double score;
    private List<GitLabAiSemanticCodeSnippetRange> snippetRanges;

    private GitLabAiSemanticCodeGroupedResultBuilder() {}

    public static GitLabAiSemanticCodeGroupedResultBuilder builder() {
        return new GitLabAiSemanticCodeGroupedResultBuilder();
    }

    public static GitLabAiSemanticCodeGroupedResultBuilder builder(final GitLabAiSemanticCodeGroupedResult from) {
        return new GitLabAiSemanticCodeGroupedResultBuilder()
                .path(from.path())
                .blobId(from.blobId())
                .fileUrl(from.fileUrl())
                .score(from.score())
                .snippetRanges(from.snippetRanges());
    }

    public GitLabAiSemanticCodeGroupedResultBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabAiSemanticCodeGroupedResultBuilder blobId(final String blobId) {
        this.blobId = blobId;
        return this;
    }

    public GitLabAiSemanticCodeGroupedResultBuilder fileUrl(final String fileUrl) {
        this.fileUrl = fileUrl;
        return this;
    }

    public GitLabAiSemanticCodeGroupedResultBuilder score(final Double score) {
        this.score = score;
        return this;
    }

    public GitLabAiSemanticCodeGroupedResultBuilder snippetRanges(final List<GitLabAiSemanticCodeSnippetRange> snippetRanges) {
        this.snippetRanges = snippetRanges;
        return this;
    }

    public GitLabAiSemanticCodeGroupedResult build() {
        return new GitLabAiSemanticCodeGroupedResult(path, blobId, fileUrl, score, snippetRanges);
    }
}
