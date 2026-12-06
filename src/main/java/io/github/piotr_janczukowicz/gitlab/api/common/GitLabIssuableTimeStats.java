package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabIssuableTimeStats(
        @Nullable Integer timeEstimate,
        @Nullable Integer totalTimeSpent,
        @Nullable String humanTimeEstimate,
        @Nullable String humanTotalTimeSpent) {}
