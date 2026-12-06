package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationSettingRunnerBuilder {

    private String runnerTokenExpirationInterval;
    private String runnerJobListCompletedStatusesLimitPerUser;
    private String runnerJobListProjectFilteredLimitPerUser;
    private String runnerManagerListLimitPerUser;
    private String runnerJobsRequestApiLimit;
    private String runnerJobsPatchTraceApiLimit;
    private String runnerJobsEndpointsApiLimit;
    private String runnerManagerCreationLimit;

    private GitLabApplicationSettingRunnerBuilder() {}

    public static GitLabApplicationSettingRunnerBuilder builder() {
        return new GitLabApplicationSettingRunnerBuilder();
    }

    public static GitLabApplicationSettingRunnerBuilder builder(final GitLabApplicationSettingRunner from) {
        return new GitLabApplicationSettingRunnerBuilder()
                .runnerTokenExpirationInterval(from.runnerTokenExpirationInterval())
                .runnerJobListCompletedStatusesLimitPerUser(from.runnerJobListCompletedStatusesLimitPerUser())
                .runnerJobListProjectFilteredLimitPerUser(from.runnerJobListProjectFilteredLimitPerUser())
                .runnerManagerListLimitPerUser(from.runnerManagerListLimitPerUser())
                .runnerJobsRequestApiLimit(from.runnerJobsRequestApiLimit())
                .runnerJobsPatchTraceApiLimit(from.runnerJobsPatchTraceApiLimit())
                .runnerJobsEndpointsApiLimit(from.runnerJobsEndpointsApiLimit())
                .runnerManagerCreationLimit(from.runnerManagerCreationLimit());
    }

    public GitLabApplicationSettingRunnerBuilder runnerTokenExpirationInterval(final String runnerTokenExpirationInterval) {
        this.runnerTokenExpirationInterval = runnerTokenExpirationInterval;
        return this;
    }

    public GitLabApplicationSettingRunnerBuilder runnerJobListCompletedStatusesLimitPerUser(final String runnerJobListCompletedStatusesLimitPerUser) {
        this.runnerJobListCompletedStatusesLimitPerUser = runnerJobListCompletedStatusesLimitPerUser;
        return this;
    }

    public GitLabApplicationSettingRunnerBuilder runnerJobListProjectFilteredLimitPerUser(final String runnerJobListProjectFilteredLimitPerUser) {
        this.runnerJobListProjectFilteredLimitPerUser = runnerJobListProjectFilteredLimitPerUser;
        return this;
    }

    public GitLabApplicationSettingRunnerBuilder runnerManagerListLimitPerUser(final String runnerManagerListLimitPerUser) {
        this.runnerManagerListLimitPerUser = runnerManagerListLimitPerUser;
        return this;
    }

    public GitLabApplicationSettingRunnerBuilder runnerJobsRequestApiLimit(final String runnerJobsRequestApiLimit) {
        this.runnerJobsRequestApiLimit = runnerJobsRequestApiLimit;
        return this;
    }

    public GitLabApplicationSettingRunnerBuilder runnerJobsPatchTraceApiLimit(final String runnerJobsPatchTraceApiLimit) {
        this.runnerJobsPatchTraceApiLimit = runnerJobsPatchTraceApiLimit;
        return this;
    }

    public GitLabApplicationSettingRunnerBuilder runnerJobsEndpointsApiLimit(final String runnerJobsEndpointsApiLimit) {
        this.runnerJobsEndpointsApiLimit = runnerJobsEndpointsApiLimit;
        return this;
    }

    public GitLabApplicationSettingRunnerBuilder runnerManagerCreationLimit(final String runnerManagerCreationLimit) {
        this.runnerManagerCreationLimit = runnerManagerCreationLimit;
        return this;
    }

    public GitLabApplicationSettingRunner build() {
        return new GitLabApplicationSettingRunner(runnerTokenExpirationInterval, runnerJobListCompletedStatusesLimitPerUser, runnerJobListProjectFilteredLimitPerUser, runnerManagerListLimitPerUser, runnerJobsRequestApiLimit, runnerJobsPatchTraceApiLimit, runnerJobsEndpointsApiLimit, runnerManagerCreationLimit);
    }
}
