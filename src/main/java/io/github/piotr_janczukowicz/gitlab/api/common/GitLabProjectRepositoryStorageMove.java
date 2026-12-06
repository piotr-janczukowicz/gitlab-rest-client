package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoryStorageMove(
        @Nullable Long id,
        @Nullable Instant createdAt,
        @Nullable String state,
        @Nullable String sourceStorageName,
        @Nullable String destinationStorageName,
        @Nullable String errorMessage,
        @Nullable GitLabProjectIdentity project) {}
