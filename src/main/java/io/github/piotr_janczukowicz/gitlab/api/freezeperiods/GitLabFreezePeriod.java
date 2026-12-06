package io.github.piotr_janczukowicz.gitlab.api.freezeperiods;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabFreezePeriod(
        @Nullable Long id,
        @Nullable String freezeStart,
        @Nullable String freezeEnd,
        @Nullable String cronTimezone,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt) {}
