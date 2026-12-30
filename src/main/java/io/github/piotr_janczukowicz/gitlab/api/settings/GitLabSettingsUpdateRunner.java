package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateRunner(
        @Nullable Integer runnerTokenExpirationInterval,
        @Nullable Integer runnerJobListCompletedStatusesLimitPerUser,
        @Nullable Integer runnerJobListProjectFilteredLimitPerUser,
        @Nullable Integer runnerManagerListLimitPerUser,
        @Nullable Integer runnerJobsEndpointsApiLimit,
        @Nullable Integer runnerJobsPatchTraceApiLimit,
        @Nullable Integer runnerJobsRequestApiLimit,
        @Nullable Integer runnerManagerCreationLimit) {}
