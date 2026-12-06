package io.github.piotr_janczukowicz.gitlab.api.issuesstatistics;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitLabProjectIssuesStatisticsApi extends GitLabResourceApi {
    private static final PathTemplate CALL = PathTemplate.of("/projects/{id}/issues_statistics");

    public GitLabProjectIssuesStatisticsApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Call ({@code GET /projects/{id}/issues_statistics}).
     *
     * @param id the id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void call(final String id) throws IOException {
        call(id, GitLabProjectIssuesStatisticsCallFilter.empty());
    }

    /**
     * Call ({@code GET /projects/{id}/issues_statistics}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void call(final String id, final GitLabProjectIssuesStatisticsCallFilter filter) throws IOException {
        requireNotBlank(id, "id");
        requireNonNull(filter, "filter");
        caller.send(get(CALL, id).withQueryValues(filter.toQueryValues()));
    }
}
