package io.github.piotr_janczukowicz.gitlab.api.servicedata;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabServiceDataGetMetricDefinitionsFilterBuilder {

    private Boolean includePaths;

    private GitLabServiceDataGetMetricDefinitionsFilterBuilder() {}

    public static GitLabServiceDataGetMetricDefinitionsFilterBuilder builder() {
        return new GitLabServiceDataGetMetricDefinitionsFilterBuilder();
    }

    public static GitLabServiceDataGetMetricDefinitionsFilterBuilder builder(final GitLabServiceDataGetMetricDefinitionsFilter from) {
        return new GitLabServiceDataGetMetricDefinitionsFilterBuilder()
                .includePaths(from.includePaths());
    }

    public GitLabServiceDataGetMetricDefinitionsFilterBuilder includePaths(final Boolean includePaths) {
        this.includePaths = includePaths;
        return this;
    }

    public GitLabServiceDataGetMetricDefinitionsFilter build() {
        return new GitLabServiceDataGetMetricDefinitionsFilter(includePaths);
    }
}
