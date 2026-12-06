package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabNamespacesUpdateGitlabSubscriptionAttributes(
        @Nullable LocalDate startDate,
        @Nullable Integer seats,
        @Nullable Integer maxSeatsUsed,
        @Nullable String planCode,
        @Nullable LocalDate endDate,
        @Nullable Boolean autoRenew,
        @Nullable Boolean trial,
        @Nullable LocalDate trialEndsOn,
        @Nullable LocalDate trialStartsOn,
        @Nullable Integer trialExtensionType) {}
