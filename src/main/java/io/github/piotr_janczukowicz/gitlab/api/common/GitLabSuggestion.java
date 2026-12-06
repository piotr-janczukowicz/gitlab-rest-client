package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSuggestion(
        @Nullable Long id,
        @Nullable Integer fromLine,
        @Nullable Integer toLine,
        @Nullable Boolean appliable,
        @Nullable Boolean applied,
        @Nullable String fromContent,
        @Nullable String toContent) {}
