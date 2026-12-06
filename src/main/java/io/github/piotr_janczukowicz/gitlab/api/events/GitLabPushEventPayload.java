package io.github.piotr_janczukowicz.gitlab.api.events;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPushEventPayload(
        @Nullable Integer commitCount,
        @Nullable String action,
        @Nullable String refType,
        @Nullable String commitFrom,
        @Nullable String commitTo,
        @Nullable String ref,
        @Nullable String commitTitle,
        @Nullable Integer refCount) {}
