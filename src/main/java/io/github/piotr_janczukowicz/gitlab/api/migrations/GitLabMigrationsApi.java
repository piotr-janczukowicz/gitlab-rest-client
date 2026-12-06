package io.github.piotr_janczukowicz.gitlab.api.migrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitLabMigrationsApi extends GitLabResourceApi {
    private static final PathTemplate CALL_PENDING = PathTemplate.of("/admin/migrations/pending");

    public GitLabMigrationsApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Call pending ({@code GET /admin/migrations/pending}).
     *
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void callPending() throws IOException {
        callPending(GitLabMigrationsCallPendingFilter.empty());
    }

    /**
     * Call pending ({@code GET /admin/migrations/pending}).
     *
     * @param filter the optional query parameters
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void callPending(final GitLabMigrationsCallPendingFilter filter) throws IOException {
        requireNonNull(filter, "filter");
        caller.send(get(CALL_PENDING).withQuery(filter.toQueryParameters()));
    }
}
