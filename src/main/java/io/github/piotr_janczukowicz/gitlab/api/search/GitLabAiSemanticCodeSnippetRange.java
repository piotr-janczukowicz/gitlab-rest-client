package io.github.piotr_janczukowicz.gitlab.api.search;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAiSemanticCodeSnippetRange(
        @Nullable Integer startLine,
        @Nullable Integer endLine,
        @Nullable String content,
        @Nullable Double score) {}
