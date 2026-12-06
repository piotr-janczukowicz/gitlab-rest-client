package io.github.piotr_janczukowicz.gitlab.api.analytics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAnalyticsGetMergeRequestsCountFilterBuilder {

    private String groupPath;

    private GitLabAnalyticsGetMergeRequestsCountFilterBuilder() {}

    public static GitLabAnalyticsGetMergeRequestsCountFilterBuilder builder() {
        return new GitLabAnalyticsGetMergeRequestsCountFilterBuilder();
    }

    public static GitLabAnalyticsGetMergeRequestsCountFilterBuilder builder(final GitLabAnalyticsGetMergeRequestsCountFilter from) {
        return new GitLabAnalyticsGetMergeRequestsCountFilterBuilder()
                .groupPath(from.groupPath());
    }

    public GitLabAnalyticsGetMergeRequestsCountFilterBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabAnalyticsGetMergeRequestsCountFilter build() {
        return new GitLabAnalyticsGetMergeRequestsCountFilter(groupPath);
    }
}
