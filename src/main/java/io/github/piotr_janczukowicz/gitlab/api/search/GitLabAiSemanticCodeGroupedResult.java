package io.github.piotr_janczukowicz.gitlab.api.search;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAiSemanticCodeGroupedResult(
        @Nullable String path,
        @Nullable String blobId,
        @Nullable String fileUrl,
        @Nullable Double score,
        @Nullable List<GitLabAiSemanticCodeSnippetRange> snippetRanges) {}
