package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabEnvironmentBasic(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String slug,
        @Nullable String externalUrl,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt) {}
