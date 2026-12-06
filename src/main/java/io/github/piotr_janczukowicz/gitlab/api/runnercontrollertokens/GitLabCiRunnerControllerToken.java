package io.github.piotr_janczukowicz.gitlab.api.runnercontrollertokens;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiRunnerControllerToken(
        @Nullable Long id,
        @Nullable Long runnerControllerId,
        @Nullable String description,
        @Nullable Instant lastUsedAt,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt) {}
