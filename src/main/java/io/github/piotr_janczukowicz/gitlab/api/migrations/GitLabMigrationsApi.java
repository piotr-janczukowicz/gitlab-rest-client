package io.github.piotr_janczukowicz.gitlab.api.migrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitLabMigrationsApi extends GitLabResourceApi {
    private static final PathTemplate GET_ADMIN_CLICKHOUSE_MIGRATIONS_PENDING =
            PathTemplate.of("/admin/clickhouse/migrations/pending");
    private static final PathTemplate CALL_PENDING = PathTemplate.of("/admin/migrations/pending");

    public GitLabMigrationsApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Get admin clickhouse migrations pending ({@code GET /admin/clickhouse/migrations/pending}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabClickHouseMigrationSupportApiEntitiesPendingMigrations getAdminClickhouseMigrationsPending()
            throws IOException {
        return getAdminClickhouseMigrationsPending(GitLabMigrationsGetAdminClickhouseMigrationsPendingFilter.empty());
    }

    /**
     * Get admin clickhouse migrations pending ({@code GET /admin/clickhouse/migrations/pending}).
     *
     * @param filter the optional query parameters
     * @return the resource
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabClickHouseMigrationSupportApiEntitiesPendingMigrations getAdminClickhouseMigrationsPending(
            final GitLabMigrationsGetAdminClickhouseMigrationsPendingFilter filter) throws IOException {
        requireNonNull(filter, "filter");
        return caller.fetch(
                get(GET_ADMIN_CLICKHOUSE_MIGRATIONS_PENDING).withQuery(filter.toQueryParameters()),
                GitLabClickHouseMigrationSupportApiEntitiesPendingMigrations.class);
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
