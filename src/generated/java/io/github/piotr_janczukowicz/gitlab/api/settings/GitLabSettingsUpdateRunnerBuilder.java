package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateRunnerBuilder {

    private Integer runnerTokenExpirationInterval;
    private Integer runnerJobListCompletedStatusesLimitPerUser;
    private Integer runnerJobListProjectFilteredLimitPerUser;
    private Integer runnerManagerListLimitPerUser;
    private Integer runnerJobsEndpointsApiLimit;
    private Integer runnerJobsPatchTraceApiLimit;
    private Integer runnerJobsRequestApiLimit;
    private Integer runnerManagerCreationLimit;

    private GitLabSettingsUpdateRunnerBuilder() {}

    public static GitLabSettingsUpdateRunnerBuilder builder() {
        return new GitLabSettingsUpdateRunnerBuilder();
    }

    public static GitLabSettingsUpdateRunnerBuilder builder(final GitLabSettingsUpdateRunner from) {
        return new GitLabSettingsUpdateRunnerBuilder()
                .runnerTokenExpirationInterval(from.runnerTokenExpirationInterval())
                .runnerJobListCompletedStatusesLimitPerUser(from.runnerJobListCompletedStatusesLimitPerUser())
                .runnerJobListProjectFilteredLimitPerUser(from.runnerJobListProjectFilteredLimitPerUser())
                .runnerManagerListLimitPerUser(from.runnerManagerListLimitPerUser())
                .runnerJobsEndpointsApiLimit(from.runnerJobsEndpointsApiLimit())
                .runnerJobsPatchTraceApiLimit(from.runnerJobsPatchTraceApiLimit())
                .runnerJobsRequestApiLimit(from.runnerJobsRequestApiLimit())
                .runnerManagerCreationLimit(from.runnerManagerCreationLimit());
    }

    public GitLabSettingsUpdateRunnerBuilder runnerTokenExpirationInterval(final Integer runnerTokenExpirationInterval) {
        this.runnerTokenExpirationInterval = runnerTokenExpirationInterval;
        return this;
    }

    public GitLabSettingsUpdateRunnerBuilder runnerJobListCompletedStatusesLimitPerUser(final Integer runnerJobListCompletedStatusesLimitPerUser) {
        this.runnerJobListCompletedStatusesLimitPerUser = runnerJobListCompletedStatusesLimitPerUser;
        return this;
    }

    public GitLabSettingsUpdateRunnerBuilder runnerJobListProjectFilteredLimitPerUser(final Integer runnerJobListProjectFilteredLimitPerUser) {
        this.runnerJobListProjectFilteredLimitPerUser = runnerJobListProjectFilteredLimitPerUser;
        return this;
    }

    public GitLabSettingsUpdateRunnerBuilder runnerManagerListLimitPerUser(final Integer runnerManagerListLimitPerUser) {
        this.runnerManagerListLimitPerUser = runnerManagerListLimitPerUser;
        return this;
    }

    public GitLabSettingsUpdateRunnerBuilder runnerJobsEndpointsApiLimit(final Integer runnerJobsEndpointsApiLimit) {
        this.runnerJobsEndpointsApiLimit = runnerJobsEndpointsApiLimit;
        return this;
    }

    public GitLabSettingsUpdateRunnerBuilder runnerJobsPatchTraceApiLimit(final Integer runnerJobsPatchTraceApiLimit) {
        this.runnerJobsPatchTraceApiLimit = runnerJobsPatchTraceApiLimit;
        return this;
    }

    public GitLabSettingsUpdateRunnerBuilder runnerJobsRequestApiLimit(final Integer runnerJobsRequestApiLimit) {
        this.runnerJobsRequestApiLimit = runnerJobsRequestApiLimit;
        return this;
    }

    public GitLabSettingsUpdateRunnerBuilder runnerManagerCreationLimit(final Integer runnerManagerCreationLimit) {
        this.runnerManagerCreationLimit = runnerManagerCreationLimit;
        return this;
    }

    public GitLabSettingsUpdateRunner build() {
        return new GitLabSettingsUpdateRunner(runnerTokenExpirationInterval, runnerJobListCompletedStatusesLimitPerUser, runnerJobListProjectFilteredLimitPerUser, runnerManagerListLimitPerUser, runnerJobsEndpointsApiLimit, runnerJobsPatchTraceApiLimit, runnerJobsRequestApiLimit, runnerManagerCreationLimit);
    }
}
