package io.github.piotr_janczukowicz.gitlab.api.analytics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAnalyticsGetIssuesCountFilterBuilder {

    private String groupPath;

    private GitLabAnalyticsGetIssuesCountFilterBuilder() {}

    public static GitLabAnalyticsGetIssuesCountFilterBuilder builder() {
        return new GitLabAnalyticsGetIssuesCountFilterBuilder();
    }

    public static GitLabAnalyticsGetIssuesCountFilterBuilder builder(final GitLabAnalyticsGetIssuesCountFilter from) {
        return new GitLabAnalyticsGetIssuesCountFilterBuilder()
                .groupPath(from.groupPath());
    }

    public GitLabAnalyticsGetIssuesCountFilterBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabAnalyticsGetIssuesCountFilter build() {
        return new GitLabAnalyticsGetIssuesCountFilter(groupPath);
    }
}
