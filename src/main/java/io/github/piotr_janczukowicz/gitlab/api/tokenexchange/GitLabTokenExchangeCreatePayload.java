package io.github.piotr_janczukowicz.gitlab.api.tokenexchange;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabTokenExchangeCreatePayload(
        @Nullable GitLabTokenExchangeCreateAudience audience,
        @Nullable Integer expiresIn,
        @Nullable Long organizationId,
        @Nullable String resource,
        @Nullable String scope) {
    public GitLabTokenExchangeCreatePayload {
        requireBetween(expiresIn, 1, 43_200, "expiresIn");
        requireMaxLength(resource, 255, "resource");
        requireMaxLength(scope, 255, "scope");
    }
}
