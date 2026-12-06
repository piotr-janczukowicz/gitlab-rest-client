package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSubscriptionUsage(
        @Nullable Integer seatsInSubscription,
        @Nullable Integer seatsInUse,
        @Nullable Integer maxSeatsUsed,
        @Nullable Integer seatsOwed) {}
