package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSubscriptionBilling(
        @Nullable LocalDate subscriptionStartDate,
        @Nullable LocalDate subscriptionEndDate,
        @Nullable LocalDate trialEndsOn) {}
