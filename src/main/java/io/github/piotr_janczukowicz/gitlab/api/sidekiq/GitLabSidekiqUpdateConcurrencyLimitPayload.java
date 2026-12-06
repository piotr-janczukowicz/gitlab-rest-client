package io.github.piotr_janczukowicz.gitlab.api.sidekiq;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSidekiqUpdateConcurrencyLimitPayload(
        int limit, @Nullable Integer ttl) {
    public GitLabSidekiqUpdateConcurrencyLimitPayload {
        requireBetween(ttl, 1, 86_400, "ttl");
    }
}
