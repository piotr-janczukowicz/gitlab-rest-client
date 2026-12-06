package io.github.piotr_janczukowicz.gitlab.api.broadcastmessages;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSystemBroadcastMessage(
        @Nullable Long id,
        @Nullable String message,
        @Nullable Instant startsAt,
        @Nullable Instant endsAt,
        @Nullable String color,
        @Nullable String font,
        @Nullable List<Integer> targetAccessLevels,
        @Nullable String targetPath,
        @Nullable String broadcastType,
        @Nullable String theme,
        @Nullable Boolean dismissable,
        @Nullable Boolean active) {}
