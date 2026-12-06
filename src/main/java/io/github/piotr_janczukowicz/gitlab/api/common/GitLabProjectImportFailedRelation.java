package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectImportFailedRelation(
        @Nullable Long id,
        @Nullable Instant createdAt,
        @Nullable String exceptionClass,
        @Nullable String source,
        @Nullable String exceptionMessage,
        @Nullable String relationName,
        @Nullable Integer lineNumber) {}
