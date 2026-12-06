package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAiDuoWorkflowsSessionCapsule(
        @Nullable Long id,
        @Nullable Long workflowId,
        @Nullable String threadTs,
        @Nullable Long size,
        @Nullable Instant createdAt,
        @Nullable Instant expireAt,
        @Nullable String downloadUrl) {}
