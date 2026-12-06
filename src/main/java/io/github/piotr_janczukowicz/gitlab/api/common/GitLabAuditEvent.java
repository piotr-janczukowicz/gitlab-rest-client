package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAuditEvent(
        @Nullable Long id,
        @Nullable Long authorId,
        @Nullable Long entityId,
        @Nullable String entityType,
        @Nullable String eventName,

        @Nullable Map<String, Object> details,
        @Nullable Instant createdAt) {}
