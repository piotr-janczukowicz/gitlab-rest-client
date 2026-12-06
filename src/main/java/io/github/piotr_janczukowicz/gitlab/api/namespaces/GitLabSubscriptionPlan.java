package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSubscriptionPlan(
        @Nullable String code,
        @Nullable String name,
        @Nullable Boolean trial,
        @Nullable Boolean autoRenew,
        @Nullable Boolean upgradable,
        @Nullable Boolean excludeGuests) {}
