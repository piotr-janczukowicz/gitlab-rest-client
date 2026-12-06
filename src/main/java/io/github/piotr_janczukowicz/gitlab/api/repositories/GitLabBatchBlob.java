package io.github.piotr_janczukowicz.gitlab.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabBatchBlob(
        @Nullable String path,
        @Nullable String ref,
        @Nullable Long size,
        @Nullable Boolean truncated,
        @Nullable String encoding,
        @Nullable String content) {}
