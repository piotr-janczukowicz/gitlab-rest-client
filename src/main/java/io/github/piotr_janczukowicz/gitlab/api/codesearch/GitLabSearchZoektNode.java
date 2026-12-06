package io.github.piotr_janczukowicz.gitlab.api.codesearch;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSearchZoektNode(
        @Nullable Long id,
        @Nullable String indexBaseUrl,
        @Nullable String searchBaseUrl) {}
