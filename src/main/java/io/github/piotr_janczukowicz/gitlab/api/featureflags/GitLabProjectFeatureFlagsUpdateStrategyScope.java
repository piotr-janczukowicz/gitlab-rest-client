package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectFeatureFlagsUpdateStrategyScope(
        @Nullable Long id,
        @Nullable String environmentScope,
        @JsonProperty("_destroy") @Nullable Boolean destroy) {}
