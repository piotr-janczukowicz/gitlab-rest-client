package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAiExternalAgentsSession(
        @Nullable Long id,
        @Nullable String agentType,
        @Nullable Long userId,
        @Nullable String status,
        @Nullable String flowType,
        @Nullable String glabVersion,
        @Nullable String agentVersion,
        @Nullable String syncType,
        @Nullable String externalXid,
        @Nullable String parentExternalXid,

        @Nullable Instant sessionStartedAt,
        @Nullable Instant sessionFinishedAt,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt) {}
