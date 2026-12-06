package io.github.piotr_janczukowicz.gitlab.api.experiments;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabExperimentAssignment(
        @Nullable String experiment,
        @Nullable String variant,
        @Nullable String contextKey,
        @Nullable Boolean cached) {}
