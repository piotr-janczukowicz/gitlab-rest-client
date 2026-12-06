package io.github.piotr_janczukowicz.gitlab.api.statistics;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitLabStatisticsApi extends GitLabResourceApi {
    private static final PathTemplate GET = PathTemplate.of("/application/statistics");

    public GitLabStatisticsApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Get ({@code GET /application/statistics}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabApplicationStatistics get() throws IOException {
        return caller.fetch(get(GET), GitLabApplicationStatistics.class);
    }
}
