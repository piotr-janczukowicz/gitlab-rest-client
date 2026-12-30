package io.github.piotr_janczukowicz.gitlab.api.databasemigrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitLabDatabaseMigrationsApi extends GitLabResourceApi {
    private static final PathTemplate CREATE_CLICKHOUSE_MIGRATIONS_MARK =
            PathTemplate.of("/admin/clickhouse/migrations/{timestamp}/mark");
    private static final PathTemplate CREATE_ADMIN_MIGRATIONS_MARK =
            PathTemplate.of("/admin/migrations/{timestamp}/mark");

    public GitLabDatabaseMigrationsApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Create clickhouse migrations mark ({@code POST /admin/clickhouse/migrations/{timestamp}/mark}).
     *
     * @param timestamp the timestamp
     * @param payload the request body
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void createClickhouseMigrationsMark(
            final long timestamp, final GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkPayload payload)
            throws IOException {
        requireNonNull(payload, "payload");
        caller.send(caller.json(post(CREATE_CLICKHOUSE_MIGRATIONS_MARK, timestamp), payload));
    }

    /**
     * Create clickhouse migrations mark ({@code POST /admin/clickhouse/migrations/{timestamp}/mark}).
     *
     * @param timestamp the timestamp
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void createClickhouseMigrationsMark(final long timestamp) throws IOException {
        caller.send(post(CREATE_CLICKHOUSE_MIGRATIONS_MARK, timestamp));
    }

    /**
     * Create admin migrations mark ({@code POST /admin/migrations/{timestamp}/mark}).
     *
     * @param timestamp the timestamp
     * @param payload the request body
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void createAdminMigrationsMark(
            final long timestamp, final GitLabDatabaseMigrationsCreateAdminMigrationsMarkPayload payload)
            throws IOException {
        requireNonNull(payload, "payload");
        caller.send(caller.json(post(CREATE_ADMIN_MIGRATIONS_MARK, timestamp), payload));
    }

    /**
     * Create admin migrations mark ({@code POST /admin/migrations/{timestamp}/mark}).
     *
     * @param timestamp the timestamp
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void createAdminMigrationsMark(final long timestamp) throws IOException {
        caller.send(post(CREATE_ADMIN_MIGRATIONS_MARK, timestamp));
    }
}
