package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingRunner(
        @Nullable String runnerTokenExpirationInterval,
        @Nullable String runnerJobListCompletedStatusesLimitPerUser,
        @Nullable String runnerJobListProjectFilteredLimitPerUser,
        @Nullable String runnerManagerListLimitPerUser,
        @Nullable String runnerJobsRequestApiLimit,
        @Nullable String runnerJobsPatchTraceApiLimit,
        @Nullable String runnerJobsEndpointsApiLimit,
        @Nullable String runnerManagerCreationLimit) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code runnerTokenExpirationInterval} redacted
     */
    @Override
    public String toString() {
        return "GitLabApplicationSettingRunner[runnerTokenExpirationInterval=<redacted>, runnerJobListCompletedStatusesLimitPerUser="
                + runnerJobListCompletedStatusesLimitPerUser + ", runnerJobListProjectFilteredLimitPerUser="
                + runnerJobListProjectFilteredLimitPerUser + ", runnerManagerListLimitPerUser="
                + runnerManagerListLimitPerUser + ", runnerJobsRequestApiLimit=" + runnerJobsRequestApiLimit
                + ", runnerJobsPatchTraceApiLimit=" + runnerJobsPatchTraceApiLimit + ", runnerJobsEndpointsApiLimit="
                + runnerJobsEndpointsApiLimit + ", runnerManagerCreationLimit=" + runnerManagerCreationLimit + "]";
    }
}
