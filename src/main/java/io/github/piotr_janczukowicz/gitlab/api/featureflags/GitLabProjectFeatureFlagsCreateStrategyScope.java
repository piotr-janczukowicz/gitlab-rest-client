package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectFeatureFlagsCreateStrategyScope(String environmentScope) {
    public GitLabProjectFeatureFlagsCreateStrategyScope {
        requireNonNull(environmentScope, "environmentScope");
    }
}
