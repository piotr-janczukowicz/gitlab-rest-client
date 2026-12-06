package io.github.piotr_janczukowicz.gitlab.api.analytics;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.RequiresTier;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabTierException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitLabAnalyticsApi extends GitLabResourceApi {
    private static final String PARAM_FILTER = "filter";
    private static final PathTemplate GET_ISSUES_COUNT = PathTemplate.of("/analytics/group_activity/issues_count");
    private static final PathTemplate GET_MERGE_REQUESTS_COUNT =
            PathTemplate.of("/analytics/group_activity/merge_requests_count");
    private static final PathTemplate GET_NEW_MEMBERS_COUNT =
            PathTemplate.of("/analytics/group_activity/new_members_count");

    public GitLabAnalyticsApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Get issues count ({@code GET /analytics/group_activity/issues_count}).
     *
     * @param filter the query parameters
     * @return the resource
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabAnalyticsGroupActivityIssuesCount getIssuesCount(final GitLabAnalyticsGetIssuesCountFilter filter)
            throws IOException {
        requireTier(GitLabTier.PREMIUM, "getApiV4AnalyticsGroupActivityIssuesCount");
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_ISSUES_COUNT).withQuery(filter.toQueryParameters()),
                GitLabAnalyticsGroupActivityIssuesCount.class);
    }

    /**
     * Get merge requests count ({@code GET /analytics/group_activity/merge_requests_count}).
     *
     * @param filter the query parameters
     * @return the resource
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabAnalyticsGroupActivityMergeRequestsCount getMergeRequestsCount(
            final GitLabAnalyticsGetMergeRequestsCountFilter filter) throws IOException {
        requireTier(GitLabTier.PREMIUM, "getApiV4AnalyticsGroupActivityMergeRequestsCount");
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_MERGE_REQUESTS_COUNT).withQuery(filter.toQueryParameters()),
                GitLabAnalyticsGroupActivityMergeRequestsCount.class);
    }

    /**
     * Get new members count ({@code GET /analytics/group_activity/new_members_count}).
     *
     * @param filter the query parameters
     * @return the resource
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabAnalyticsGroupActivityNewMembersCount getNewMembersCount(
            final GitLabAnalyticsGetNewMembersCountFilter filter) throws IOException {
        requireTier(GitLabTier.PREMIUM, "getApiV4AnalyticsGroupActivityNewMembersCount");
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_NEW_MEMBERS_COUNT).withQuery(filter.toQueryParameters()),
                GitLabAnalyticsGroupActivityNewMembersCount.class);
    }
}
