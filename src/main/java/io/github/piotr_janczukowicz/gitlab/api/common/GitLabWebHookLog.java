package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebHookLog(
        @Nullable Long id,
        @Nullable String url,
        @Nullable String trigger,

        @Nullable Map<String, Object> requestHeaders,
        @Nullable Map<String, Object> requestData,
        @Nullable Map<String, Object> responseHeaders,
        @Nullable String responseBody,
        @Nullable Double executionDuration,
        @Nullable String responseStatus,
        @Nullable Instant createdAt) {}
