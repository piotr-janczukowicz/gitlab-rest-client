package io.github.piotr_janczukowicz.gitlab.api.unleash;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUnleashFeature(
        @Nullable String name,
        @Nullable String description,
        @Nullable Boolean enabled) {}
