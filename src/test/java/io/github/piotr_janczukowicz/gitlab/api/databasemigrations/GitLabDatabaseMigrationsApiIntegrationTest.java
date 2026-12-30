package io.github.piotr_janczukowicz.gitlab.api.databasemigrations;

import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabDatabaseMigrationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static void run(final IoConsumer<GitLabDatabaseMigrationsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabDatabaseMigrationsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void createClickhouseMigrationsMark_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/admin/clickhouse/migrations/3000000000/mark", GitLabApiStubSupport.noContent());

        run(api -> api.createClickhouseMigrationsMark(
                3_000_000_000L,
                DatabaseMigrationsCatalogFixtures.databaseMigrationsCreateClickhouseMigrationsMarkPayload()));

        HTTP.verifyRequested(POST, "/api/v4/admin/clickhouse/migrations/3000000000/mark");
        HTTP.verifyBody(
                POST,
                "/api/v4/admin/clickhouse/migrations/3000000000/mark",
                GitLabApiStubSupport.json(
                        DatabaseMigrationsCatalogFixtures.databaseMigrationsCreateClickhouseMigrationsMarkPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/admin/clickhouse/migrations/3000000000/mark", "Content-Type", "application/json");
    }

    @Test
    void createClickhouseMigrationsMark_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/admin/clickhouse/migrations/3000000000/mark", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDatabaseMigrationsApi> request = api -> api.createClickhouseMigrationsMark(
                3_000_000_000L,
                DatabaseMigrationsCatalogFixtures.databaseMigrationsCreateClickhouseMigrationsMarkPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/admin/clickhouse/migrations/3000000000/mark");
    }

    @Test
    void createClickhouseMigrationsMarkWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/admin/clickhouse/migrations/3000000000/mark", GitLabApiStubSupport.noContent());

        run(api -> api.createClickhouseMigrationsMark(3_000_000_000L));

        HTTP.verifyRequested(POST, "/api/v4/admin/clickhouse/migrations/3000000000/mark");
        HTTP.verifyAbsentBody(POST, "/api/v4/admin/clickhouse/migrations/3000000000/mark");
    }

    @Test
    void createClickhouseMigrationsMarkWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/admin/clickhouse/migrations/3000000000/mark", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDatabaseMigrationsApi> request =
                api -> api.createClickhouseMigrationsMark(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/admin/clickhouse/migrations/3000000000/mark");
    }

    @Test
    void createAdminMigrationsMark_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/admin/migrations/3000000000/mark", GitLabApiStubSupport.noContent());

        run(api -> api.createAdminMigrationsMark(
                3_000_000_000L,
                DatabaseMigrationsCatalogFixtures.databaseMigrationsCreateAdminMigrationsMarkPayload()));

        HTTP.verifyRequested(POST, "/api/v4/admin/migrations/3000000000/mark");
        HTTP.verifyBody(
                POST,
                "/api/v4/admin/migrations/3000000000/mark",
                GitLabApiStubSupport.json(
                        DatabaseMigrationsCatalogFixtures.databaseMigrationsCreateAdminMigrationsMarkPayload()));
        HTTP.verifyHeader(POST, "/api/v4/admin/migrations/3000000000/mark", "Content-Type", "application/json");
    }

    @Test
    void createAdminMigrationsMark_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/admin/migrations/3000000000/mark", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDatabaseMigrationsApi> request = api -> api.createAdminMigrationsMark(
                3_000_000_000L, DatabaseMigrationsCatalogFixtures.databaseMigrationsCreateAdminMigrationsMarkPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/admin/migrations/3000000000/mark");
    }

    @Test
    void createAdminMigrationsMarkWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/admin/migrations/3000000000/mark", GitLabApiStubSupport.noContent());

        run(api -> api.createAdminMigrationsMark(3_000_000_000L));

        HTTP.verifyRequested(POST, "/api/v4/admin/migrations/3000000000/mark");
        HTTP.verifyAbsentBody(POST, "/api/v4/admin/migrations/3000000000/mark");
    }

    @Test
    void createAdminMigrationsMarkWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/admin/migrations/3000000000/mark", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDatabaseMigrationsApi> request = api -> api.createAdminMigrationsMark(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/admin/migrations/3000000000/mark");
    }
}
