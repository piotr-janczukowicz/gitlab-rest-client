package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAiExternalAgentsIdentity(
        @Nullable Long id,
        @Nullable String agentType,
        @Nullable String revokedAt,

        @Nullable Instant createdAt) {}
