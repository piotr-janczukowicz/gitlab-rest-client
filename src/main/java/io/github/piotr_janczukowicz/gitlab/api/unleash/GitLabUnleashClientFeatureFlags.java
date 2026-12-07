package io.github.piotr_janczukowicz.gitlab.api.unleash;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUnleashClientFeatureFlags(
        @Nullable Integer version, @Nullable List<GitLabUnleashFeature> features) {}
