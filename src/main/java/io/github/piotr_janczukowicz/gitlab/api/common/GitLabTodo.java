package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabTodo(
        @Nullable Long id,
        @Nullable GitLabProjectIdentity project,
        @Nullable GitLabNamespaceBasic group,
        @Nullable GitLabUserBasic author,
        @Nullable String actionName,
        @Nullable String targetType,

        @Nullable Map<String, Object> target,
        @Nullable String targetUrl,
        @Nullable String body,
        @Nullable String state,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt) {}
