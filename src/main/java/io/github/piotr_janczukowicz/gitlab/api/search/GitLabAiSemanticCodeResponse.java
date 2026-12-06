package io.github.piotr_janczukowicz.gitlab.api.search;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAiSemanticCodeResponse(
        @Nullable String confidence, @Nullable List<GitLabAiSemanticCodeGroupedResult> results) {}
