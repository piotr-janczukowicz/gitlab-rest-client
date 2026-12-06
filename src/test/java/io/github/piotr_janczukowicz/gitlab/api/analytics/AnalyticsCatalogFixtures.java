package io.github.piotr_janczukowicz.gitlab.api.analytics;

public final class AnalyticsCatalogFixtures {

    private AnalyticsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabAnalyticsGetIssuesCountFilter analyticsGetIssuesCountFilter() {
        return GitLabAnalyticsGetIssuesCountFilterBuilder.builder()
                .groupPath("group_path")
                .build();
    }

    public static GitLabAnalyticsGetMergeRequestsCountFilter analyticsGetMergeRequestsCountFilter() {
        return GitLabAnalyticsGetMergeRequestsCountFilterBuilder.builder()
                .groupPath("group_path")
                .build();
    }

    public static GitLabAnalyticsGetNewMembersCountFilter analyticsGetNewMembersCountFilter() {
        return GitLabAnalyticsGetNewMembersCountFilterBuilder.builder()
                .groupPath("group_path")
                .build();
    }

    public static GitLabAnalyticsGroupActivityIssuesCount analyticsGroupActivityIssuesCount() {
        return GitLabAnalyticsGroupActivityIssuesCountBuilder.builder()
                .issuesCount(1)
                .tooLarge(true)
                .build();
    }

    public static GitLabAnalyticsGroupActivityMergeRequestsCount analyticsGroupActivityMergeRequestsCount() {
        return GitLabAnalyticsGroupActivityMergeRequestsCountBuilder.builder()
                .mergeRequestsCount(1)
                .tooLarge(true)
                .build();
    }

    public static GitLabAnalyticsGroupActivityNewMembersCount analyticsGroupActivityNewMembersCount() {
        return GitLabAnalyticsGroupActivityNewMembersCountBuilder.builder()
                .newMembersCount(1)
                .tooLarge(true)
                .build();
    }
}
