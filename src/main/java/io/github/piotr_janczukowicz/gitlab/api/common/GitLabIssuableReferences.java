package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabIssuableReferences(
        @JsonProperty("short") @Nullable String shortValue,
        @Nullable String relative,
        @Nullable String full) {}
