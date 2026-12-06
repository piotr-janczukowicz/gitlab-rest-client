package io.github.piotr_janczukowicz.gitlab.api.analytics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAnalyticsGetNewMembersCountFilterBuilder {

    private String groupPath;

    private GitLabAnalyticsGetNewMembersCountFilterBuilder() {}

    public static GitLabAnalyticsGetNewMembersCountFilterBuilder builder() {
        return new GitLabAnalyticsGetNewMembersCountFilterBuilder();
    }

    public static GitLabAnalyticsGetNewMembersCountFilterBuilder builder(final GitLabAnalyticsGetNewMembersCountFilter from) {
        return new GitLabAnalyticsGetNewMembersCountFilterBuilder()
                .groupPath(from.groupPath());
    }

    public GitLabAnalyticsGetNewMembersCountFilterBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabAnalyticsGetNewMembersCountFilter build() {
        return new GitLabAnalyticsGetNewMembersCountFilter(groupPath);
    }
}
