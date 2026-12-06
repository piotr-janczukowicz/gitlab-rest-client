package io.github.piotr_janczukowicz.gitlab.api.agents;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabClusterAgentTokenBasic(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String description,
        @Nullable Long agentId,
        @Nullable String status,
        @Nullable Instant createdAt,
        @Nullable Long createdByUserId) {}
