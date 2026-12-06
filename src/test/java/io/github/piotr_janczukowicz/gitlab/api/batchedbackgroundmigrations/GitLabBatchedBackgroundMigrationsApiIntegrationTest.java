package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabBatchedBackgroundMigrationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabBatchedBackgroundMigrationsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabBatchedBackgroundMigrationsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listAdminBatchedBackgroundOperations_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/admin/batched_background_operations",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabBatchedBackgroundOperation.class, "batched-background-operation.json")
                        + "]"));

        final List<GitLabBatchedBackgroundOperation> result =
                call(GitLabBatchedBackgroundMigrationsApi::listAdminBatchedBackgroundOperations);

        assertThat(result).containsExactly(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundOperation());
        HTTP.verifyRequested(GET, "/api/v4/admin/batched_background_operations");
        HTTP.verifyNoQueryParam(GET, "/api/v4/admin/batched_background_operations", "database");
        HTTP.verifyNoQueryParam(GET, "/api/v4/admin/batched_background_operations", "job_class_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/admin/batched_background_operations");
    }

    @Test
    void getAdminBatchedBackgroundOperation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/admin/batched_background_operations/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabBatchedBackgroundOperation.class, "batched-background-operation.json")));

        final Optional<GitLabBatchedBackgroundOperation> result =
                call(api -> api.getAdminBatchedBackgroundOperation(3_000_000_000L));

        assertThat(result).contains(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundOperation());
        HTTP.verifyRequested(GET, "/api/v4/admin/batched_background_operations/3000000000");
        HTTP.verifyNoQueryParam(GET, "/api/v4/admin/batched_background_operations/3000000000", "database");
        HTTP.verifyAbsentBody(GET, "/api/v4/admin/batched_background_operations/3000000000");
    }

    @Test
    void getAdminBatchedBackgroundOperation_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/admin/batched_background_operations/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabBatchedBackgroundOperation> result =
                call(api -> api.getAdminBatchedBackgroundOperation(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/admin/batched_background_operations/3000000000");
    }

    @Test
    void stopAdminBatchedBackgroundOperation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/batched_background_operations/3000000000/stop",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabBatchedBackgroundOperation.class, "batched-background-operation.json")));

        final GitLabBatchedBackgroundOperation result = call(api -> api.stopAdminBatchedBackgroundOperation(
                3_000_000_000L, BatchedBackgroundMigrationsCatalogFixtures.batchedMigrationStopPayload()));

        assertThat(result).isEqualTo(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundOperation());
        HTTP.verifyRequested(PUT, "/api/v4/admin/batched_background_operations/3000000000/stop");
        HTTP.verifyBody(
                PUT,
                "/api/v4/admin/batched_background_operations/3000000000/stop",
                GitLabApiStubSupport.json(BatchedBackgroundMigrationsCatalogFixtures.batchedMigrationStopPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/admin/batched_background_operations/3000000000/stop", "Content-Type", "application/json");
    }

    @Test
    void stopAdminBatchedBackgroundOperation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/admin/batched_background_operations/3000000000/stop", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabBatchedBackgroundMigrationsApi, Object> request =
                api -> api.stopAdminBatchedBackgroundOperation(
                        3_000_000_000L, BatchedBackgroundMigrationsCatalogFixtures.batchedMigrationStopPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/batched_background_operations/3000000000/stop");
    }

    @Test
    void stopAdminBatchedBackgroundOperationWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/batched_background_operations/3000000000/stop",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabBatchedBackgroundOperation.class, "batched-background-operation.json")));

        final GitLabBatchedBackgroundOperation result =
                call(api -> api.stopAdminBatchedBackgroundOperation(3_000_000_000L));

        assertThat(result).isEqualTo(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundOperation());
        HTTP.verifyRequested(PUT, "/api/v4/admin/batched_background_operations/3000000000/stop");
        HTTP.verifyAbsentBody(PUT, "/api/v4/admin/batched_background_operations/3000000000/stop");
    }

    @Test
    void stopAdminBatchedBackgroundOperationWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/admin/batched_background_operations/3000000000/stop", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabBatchedBackgroundMigrationsApi, Object> request =
                api -> api.stopAdminBatchedBackgroundOperation(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/batched_background_operations/3000000000/stop");
    }

    @Test
    void restartAdminBatchedBackgroundOperation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/batched_background_operations/3000000000/restart",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabBatchedBackgroundOperation.class, "batched-background-operation.json")));

        final GitLabBatchedBackgroundOperation result = call(api -> api.restartAdminBatchedBackgroundOperation(
                3_000_000_000L, BatchedBackgroundMigrationsCatalogFixtures.batchedMigrationRestartPayload()));

        assertThat(result).isEqualTo(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundOperation());
        HTTP.verifyRequested(PUT, "/api/v4/admin/batched_background_operations/3000000000/restart");
        HTTP.verifyBody(
                PUT,
                "/api/v4/admin/batched_background_operations/3000000000/restart",
                GitLabApiStubSupport.json(BatchedBackgroundMigrationsCatalogFixtures.batchedMigrationRestartPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/admin/batched_background_operations/3000000000/restart",
                "Content-Type",
                "application/json");
    }

    @Test
    void restartAdminBatchedBackgroundOperation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/admin/batched_background_operations/3000000000/restart", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabBatchedBackgroundMigrationsApi, Object> request =
                api -> api.restartAdminBatchedBackgroundOperation(
                        3_000_000_000L, BatchedBackgroundMigrationsCatalogFixtures.batchedMigrationRestartPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/batched_background_operations/3000000000/restart");
    }

    @Test
    void restartAdminBatchedBackgroundOperationWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/batched_background_operations/3000000000/restart",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabBatchedBackgroundOperation.class, "batched-background-operation.json")));

        final GitLabBatchedBackgroundOperation result =
                call(api -> api.restartAdminBatchedBackgroundOperation(3_000_000_000L));

        assertThat(result).isEqualTo(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundOperation());
        HTTP.verifyRequested(PUT, "/api/v4/admin/batched_background_operations/3000000000/restart");
        HTTP.verifyAbsentBody(PUT, "/api/v4/admin/batched_background_operations/3000000000/restart");
    }

    @Test
    void restartAdminBatchedBackgroundOperationWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/admin/batched_background_operations/3000000000/restart", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabBatchedBackgroundMigrationsApi, Object> request =
                api -> api.restartAdminBatchedBackgroundOperation(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/batched_background_operations/3000000000/restart");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/admin/batched_background_migrations/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabBatchedBackgroundMigration.class, "batched-background-migration.json")));

        final Optional<GitLabBatchedBackgroundMigration> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).contains(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigration());
        HTTP.verifyRequested(GET, "/api/v4/admin/batched_background_migrations/3000000000");
        HTTP.verifyNoQueryParam(GET, "/api/v4/admin/batched_background_migrations/3000000000", "database");
        HTTP.verifyAbsentBody(GET, "/api/v4/admin/batched_background_migrations/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/admin/batched_background_migrations/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabBatchedBackgroundMigration> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/admin/batched_background_migrations/3000000000");
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/admin/batched_background_migrations",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabBatchedBackgroundMigration.class, "batched-background-migration.json")
                        + "]"));

        final List<GitLabBatchedBackgroundMigration> result = call(GitLabBatchedBackgroundMigrationsApi::list);

        assertThat(result).containsExactly(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigration());
        HTTP.verifyRequested(GET, "/api/v4/admin/batched_background_migrations");
        HTTP.verifyNoQueryParam(GET, "/api/v4/admin/batched_background_migrations", "database");
        HTTP.verifyNoQueryParam(GET, "/api/v4/admin/batched_background_migrations", "job_class_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/admin/batched_background_migrations");
    }

    @Test
    void resume_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/batched_background_migrations/3000000000/resume",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabBatchedBackgroundMigration.class, "batched-background-migration.json")));

        final GitLabBatchedBackgroundMigration result = call(api -> api.resume(
                3_000_000_000L, BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigrationsResumePayload()));

        assertThat(result).isEqualTo(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigration());
        HTTP.verifyRequested(PUT, "/api/v4/admin/batched_background_migrations/3000000000/resume");
        HTTP.verifyBody(
                PUT,
                "/api/v4/admin/batched_background_migrations/3000000000/resume",
                GitLabApiStubSupport.json(
                        BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigrationsResumePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/admin/batched_background_migrations/3000000000/resume",
                "Content-Type",
                "application/json");
    }

    @Test
    void resume_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/admin/batched_background_migrations/3000000000/resume", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabBatchedBackgroundMigrationsApi, Object> request = api -> api.resume(
                3_000_000_000L, BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigrationsResumePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/batched_background_migrations/3000000000/resume");
    }

    @Test
    void resumeWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/batched_background_migrations/3000000000/resume",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabBatchedBackgroundMigration.class, "batched-background-migration.json")));

        final GitLabBatchedBackgroundMigration result = call(api -> api.resume(3_000_000_000L));

        assertThat(result).isEqualTo(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigration());
        HTTP.verifyRequested(PUT, "/api/v4/admin/batched_background_migrations/3000000000/resume");
        HTTP.verifyAbsentBody(PUT, "/api/v4/admin/batched_background_migrations/3000000000/resume");
    }

    @Test
    void resumeWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/admin/batched_background_migrations/3000000000/resume", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabBatchedBackgroundMigrationsApi, Object> request = api -> api.resume(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/batched_background_migrations/3000000000/resume");
    }

    @Test
    void pause_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/batched_background_migrations/3000000000/pause",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabBatchedBackgroundMigration.class, "batched-background-migration.json")));

        final GitLabBatchedBackgroundMigration result = call(api -> api.pause(
                3_000_000_000L, BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigrationsPausePayload()));

        assertThat(result).isEqualTo(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigration());
        HTTP.verifyRequested(PUT, "/api/v4/admin/batched_background_migrations/3000000000/pause");
        HTTP.verifyBody(
                PUT,
                "/api/v4/admin/batched_background_migrations/3000000000/pause",
                GitLabApiStubSupport.json(
                        BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigrationsPausePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/admin/batched_background_migrations/3000000000/pause",
                "Content-Type",
                "application/json");
    }

    @Test
    void pause_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/admin/batched_background_migrations/3000000000/pause", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabBatchedBackgroundMigrationsApi, Object> request = api -> api.pause(
                3_000_000_000L, BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigrationsPausePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/batched_background_migrations/3000000000/pause");
    }

    @Test
    void pauseWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/batched_background_migrations/3000000000/pause",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabBatchedBackgroundMigration.class, "batched-background-migration.json")));

        final GitLabBatchedBackgroundMigration result = call(api -> api.pause(3_000_000_000L));

        assertThat(result).isEqualTo(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigration());
        HTTP.verifyRequested(PUT, "/api/v4/admin/batched_background_migrations/3000000000/pause");
        HTTP.verifyAbsentBody(PUT, "/api/v4/admin/batched_background_migrations/3000000000/pause");
    }

    @Test
    void pauseWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/admin/batched_background_migrations/3000000000/pause", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabBatchedBackgroundMigrationsApi, Object> request = api -> api.pause(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/batched_background_migrations/3000000000/pause");
    }
}
