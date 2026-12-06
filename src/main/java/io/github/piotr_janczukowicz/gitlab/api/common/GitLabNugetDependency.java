package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabNugetDependency(
        @JsonProperty("@id") @Nullable String atId,
        @JsonProperty("@type") @Nullable String atType,
        @Nullable String id,
        @Nullable String range) {}
