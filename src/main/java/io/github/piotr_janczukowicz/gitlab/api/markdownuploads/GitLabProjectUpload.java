package io.github.piotr_janczukowicz.gitlab.api.markdownuploads;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectUpload(
        @Nullable Long id,
        @Nullable String alt,
        @Nullable String url,
        @Nullable String fullPath,
        @Nullable String markdown) {}
