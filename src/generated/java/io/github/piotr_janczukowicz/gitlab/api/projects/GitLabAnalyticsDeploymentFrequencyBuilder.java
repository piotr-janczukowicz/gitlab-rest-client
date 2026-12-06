package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabAnalyticsDeploymentFrequencyBuilder {

    private Integer value;
    private LocalDate from;
    private LocalDate to;

    private GitLabAnalyticsDeploymentFrequencyBuilder() {}

    public static GitLabAnalyticsDeploymentFrequencyBuilder builder() {
        return new GitLabAnalyticsDeploymentFrequencyBuilder();
    }

    public static GitLabAnalyticsDeploymentFrequencyBuilder builder(final GitLabAnalyticsDeploymentFrequency source) {
        return new GitLabAnalyticsDeploymentFrequencyBuilder()
                .value(source.value())
                .from(source.from())
                .to(source.to());
    }

    public GitLabAnalyticsDeploymentFrequencyBuilder value(final Integer value) {
        this.value = value;
        return this;
    }

    public GitLabAnalyticsDeploymentFrequencyBuilder from(final LocalDate from) {
        this.from = from;
        return this;
    }

    public GitLabAnalyticsDeploymentFrequencyBuilder to(final LocalDate to) {
        this.to = to;
        return this;
    }

    public GitLabAnalyticsDeploymentFrequency build() {
        return new GitLabAnalyticsDeploymentFrequency(value, from, to);
    }
}
