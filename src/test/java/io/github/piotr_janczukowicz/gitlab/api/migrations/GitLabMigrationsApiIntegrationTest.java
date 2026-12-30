package io.github.piotr_janczukowicz.gitlab.api.migrations;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabMigrationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabMigrationsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabMigrationsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabMigrationsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabMigrationsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void getAdminClickhouseMigrationsPending_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/admin/clickhouse/migrations/pending",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabClickHouseMigrationSupportApiEntitiesPendingMigrations.class,
                        "click-house-migration-support-api-entities-pending-migrations.json")));

        final GitLabClickHouseMigrationSupportApiEntitiesPendingMigrations result =
                call(GitLabMigrationsApi::getAdminClickhouseMigrationsPending);

        assertThat(result)
                .isEqualTo(MigrationsCatalogFixtures.clickHouseMigrationSupportApiEntitiesPendingMigrations());
        HTTP.verifyRequested(GET, "/api/v4/admin/clickhouse/migrations/pending");
        HTTP.verifyNoQueryParam(GET, "/api/v4/admin/clickhouse/migrations/pending", "database");
        HTTP.verifyAbsentBody(GET, "/api/v4/admin/clickhouse/migrations/pending");
    }

    @Test
    void getAdminClickhouseMigrationsPending_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/admin/clickhouse/migrations/pending", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabMigrationsApi, Object> request =
                GitLabMigrationsApi::getAdminClickhouseMigrationsPending;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/admin/clickhouse/migrations/pending");
    }

    @Test
    void callPending_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/admin/migrations/pending", GitLabApiStubSupport.noContent());

        run(GitLabMigrationsApi::callPending);

        HTTP.verifyRequested(GET, "/api/v4/admin/migrations/pending");
        HTTP.verifyNoQueryParam(GET, "/api/v4/admin/migrations/pending", "database");
        HTTP.verifyAbsentBody(GET, "/api/v4/admin/migrations/pending");
    }

    @Test
    void callPending_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/admin/migrations/pending", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabMigrationsApi> request = GitLabMigrationsApi::callPending;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/admin/migrations/pending");
    }
}
