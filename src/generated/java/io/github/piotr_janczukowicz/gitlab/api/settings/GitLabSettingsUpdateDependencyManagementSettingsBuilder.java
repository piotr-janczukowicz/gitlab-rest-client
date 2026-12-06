package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateDependencyManagementSettingsBuilder {

    private Integer securityUpdateSchedulerMaxConcurrency;
    private Integer securityUpdateSchedulerProjectPeriodInSeconds;

    private GitLabSettingsUpdateDependencyManagementSettingsBuilder() {}

    public static GitLabSettingsUpdateDependencyManagementSettingsBuilder builder() {
        return new GitLabSettingsUpdateDependencyManagementSettingsBuilder();
    }

    public static GitLabSettingsUpdateDependencyManagementSettingsBuilder builder(final GitLabSettingsUpdateDependencyManagementSettings from) {
        return new GitLabSettingsUpdateDependencyManagementSettingsBuilder()
                .securityUpdateSchedulerMaxConcurrency(from.securityUpdateSchedulerMaxConcurrency())
                .securityUpdateSchedulerProjectPeriodInSeconds(from.securityUpdateSchedulerProjectPeriodInSeconds());
    }

    public GitLabSettingsUpdateDependencyManagementSettingsBuilder securityUpdateSchedulerMaxConcurrency(final Integer securityUpdateSchedulerMaxConcurrency) {
        this.securityUpdateSchedulerMaxConcurrency = securityUpdateSchedulerMaxConcurrency;
        return this;
    }

    public GitLabSettingsUpdateDependencyManagementSettingsBuilder securityUpdateSchedulerProjectPeriodInSeconds(final Integer securityUpdateSchedulerProjectPeriodInSeconds) {
        this.securityUpdateSchedulerProjectPeriodInSeconds = securityUpdateSchedulerProjectPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateDependencyManagementSettings build() {
        return new GitLabSettingsUpdateDependencyManagementSettings(securityUpdateSchedulerMaxConcurrency, securityUpdateSchedulerProjectPeriodInSeconds);
    }
}
