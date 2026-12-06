package io.github.piotr_janczukowicz.gitlab.api.freezeperiods;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectFreezePeriodsUpdatePayload(
        @Nullable String freezeStart,
        @Nullable String freezeEnd,
        @Nullable String cronTimezone) {}
