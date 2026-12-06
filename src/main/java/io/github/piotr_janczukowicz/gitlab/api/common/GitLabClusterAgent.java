package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabClusterAgent(
        @Nullable Long id,
        @Nullable String name,
        @Nullable GitLabProjectIdentity configProject,
        @Nullable Instant createdAt,
        @Nullable Long createdByUserId,
        @Nullable Boolean isReceptive) {}
