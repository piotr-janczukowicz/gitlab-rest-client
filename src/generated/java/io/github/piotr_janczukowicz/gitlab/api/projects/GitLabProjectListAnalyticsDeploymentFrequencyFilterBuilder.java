package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder {

    private String environment;
    private Instant from;
    private Instant to;
    private GitLabProjectListAnalyticsDeploymentFrequencyInterval interval;

    private GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder() {}

    public static GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder builder() {
        return new GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder();
    }

    public static GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder builder(final GitLabProjectListAnalyticsDeploymentFrequencyFilter source) {
        return new GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder()
                .environment(source.environment())
                .from(source.from())
                .to(source.to())
                .interval(source.interval());
    }

    public GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder from(final Instant from) {
        this.from = from;
        return this;
    }

    public GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder to(final Instant to) {
        this.to = to;
        return this;
    }

    public GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder interval(final GitLabProjectListAnalyticsDeploymentFrequencyInterval interval) {
        this.interval = interval;
        return this;
    }

    public GitLabProjectListAnalyticsDeploymentFrequencyFilter build() {
        return new GitLabProjectListAnalyticsDeploymentFrequencyFilter(environment, from, to, interval);
    }
}
