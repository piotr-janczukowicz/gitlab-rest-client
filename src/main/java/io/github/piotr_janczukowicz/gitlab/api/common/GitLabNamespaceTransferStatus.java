package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabNamespaceTransferStatus(
        @Nullable GitLabNamespaceTransferStatusStatus status,
        @Nullable Instant scheduledAt,
        @Nullable String error) {}
