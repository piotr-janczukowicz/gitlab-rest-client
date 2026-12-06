package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSubscription(
        @Nullable GitLabSubscriptionPlan plan,
        @Nullable GitLabSubscriptionUsage usage,
        @Nullable GitLabSubscriptionBilling billing) {}
